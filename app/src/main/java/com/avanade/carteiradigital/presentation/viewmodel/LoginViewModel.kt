package com.avanade.carteiradigital.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.avanade.carteiradigital.data.local.UserSession
import com.avanade.carteiradigital.domain.usecase.LoginUseCase
import com.avanade.carteiradigital.presentation.effect.LoginEffect
import com.avanade.carteiradigital.presentation.intent.LoginIntent
import com.avanade.carteiradigital.presentation.uistate.LoginUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val loginUseCase: LoginUseCase,
    private val userSession: UserSession
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    private val _effect = Channel<LoginEffect>()
    val effect = _effect.receiveAsFlow()

    fun onIntent(intent: LoginIntent) {

        when (intent) {

            is LoginIntent.EmailChanged -> {
                _uiState.update {
                    it.copy(email = intent.email, erro = null)
                }
            }

            is LoginIntent.SenhaChanged -> {
                _uiState.update {
                    it.copy(senha = intent.senha, erro = null)
                }
            }

            is LoginIntent.LoginClicked -> {
                login()
            }

            is LoginIntent.EsqueceuSenhaClicked -> {
                sendEffect(LoginEffect.NavigateToRecuperarSenha)
            }

            is LoginIntent.CadastroClicked -> {
                sendEffect(LoginEffect.NavigateToCadastro)
            }

            is LoginIntent.SplashClicked -> {
                sendEffect(LoginEffect.NavigateToSplash)
            }

            is LoginIntent.ErrorShown -> {
                _uiState.update {
                    it.copy(erro = null)
                }
            }

            is LoginIntent.LoginSuccessHandled -> {
                _uiState.update {
                    it.copy(loginSucesso = false)
                }
            }
        }
    }

    private fun sendEffect(effect: LoginEffect) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }

    private fun login() {

        val state = _uiState.value

        if(state.email.isBlank() || state.senha.isBlank()) {
            _uiState.update {
                it.copy(
                    erro = "Preencha todos os campos"
                )
            }
            return
        }

        viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isLoading = true,
                    erro = null
                )
            }

            try {

                val usuario = loginUseCase(
                    email = state.email,
                    senha = state.senha
                )

                if (usuario != null) {

                    userSession.salvarUsuarioId(usuario.id)
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            loginSucesso = true
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            erro = "Usuário ou senha inválidos"
                        )
                    }
                }

            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        erro = "Ocorreu um erro ao realizar o login"
                    )
                }
            }
        }
    }

}