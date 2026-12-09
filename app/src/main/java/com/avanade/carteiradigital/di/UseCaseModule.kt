package com.avanade.carteiradigital.di

import com.avanade.carteiradigital.domain.usecase.CadastroUseCase
import com.avanade.carteiradigital.domain.usecase.CarregarHomeUseCase
import com.avanade.carteiradigital.domain.usecase.ContaUseCase
import com.avanade.carteiradigital.domain.usecase.LoginUseCase
import org.koin.dsl.module

val useCaseModule = module {

    factory {
        LoginUseCase(
            repository = get()
        )
    }

    factory {
        CadastroUseCase(
            repository = get()
        )
    }

    factory {
        CarregarHomeUseCase(
            usuarioRepository = get(),
            contaRepository = get(),
            transacaoRepository = get()
        )
    }

    factory {
        ContaUseCase(
            contaRepository = get()
        )
    }
}