package com.avanade.carteiradigital.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.avanade.carteiradigital.R
import com.avanade.carteiradigital.Screen
import com.avanade.carteiradigital.presentation.component.CardTransacao
import com.avanade.carteiradigital.presentation.intent.ExtratoEffect
import com.avanade.carteiradigital.presentation.intent.ExtratoIntent
import com.avanade.carteiradigital.presentation.uistate.ExtratoTransacaoUiState
import com.avanade.carteiradigital.presentation.uistate.ExtratoUiState
import com.avanade.carteiradigital.presentation.uistate.FiltroExtrato
import com.avanade.carteiradigital.presentation.viewmodel.ExtratoViewModel
import com.avanade.carteiradigital.ui.theme.Azul
import com.avanade.carteiradigital.ui.theme.Branco
import com.avanade.carteiradigital.ui.theme.CinzaAzulado
import com.avanade.carteiradigital.ui.theme.Preto
import org.koin.androidx.compose.koinViewModel

@Composable
fun ExtratoScreen(
    navController: NavController
) {

    val extratoViewModel: ExtratoViewModel = koinViewModel()
    val uiState by extratoViewModel.uiState.collectAsStateWithLifecycle()

    val transacoesFiltradas by extratoViewModel
        .transacoesFiltradas
        .collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {

        extratoViewModel.onIntent(
            ExtratoIntent.CarregarExtrato
        )

        extratoViewModel.effect.collect { effect ->

            when (effect) {

                ExtratoEffect.NavigateToConfiguracoes -> {
                    navController.navigate(Screen.PerfilConfiguracao)
                }
            }
        }
    }

    ExtratoConteudo(
        uiState = uiState,
        transacoesFiltradas = transacoesFiltradas,
        onIntent = extratoViewModel::onIntent
    )
}

@Composable
fun ExtratoConteudo(
    uiState: ExtratoUiState,
    transacoesFiltradas: List<ExtratoTransacaoUiState>,
    onIntent: (ExtratoIntent) -> Unit
) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Branco)
            .padding(
                dimensionResource(id = R.dimen.spacing_medium)
            )
    ) {

        item {

            Spacer(
                modifier = Modifier.height(
                    dimensionResource(id = R.dimen.spacing_large)
                )
            )

            Text(
                text = stringResource(id = R.string.extrato),
                fontSize = dimensionResource(
                    id = R.dimen.text_size_2x_large
                ).value.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item {

            Spacer(
                modifier = Modifier.height(
                    dimensionResource(id = R.dimen.spacing_large)
                )
            )

            BoxDeBusca(
                pesquisa = uiState.pesquisa,
                onPesquisaChange = {
                    onIntent(
                        ExtratoIntent.PesquisarTransacoes(it)
                    )
                },
                onFiltroClick = {
                    onIntent(
                        ExtratoIntent.AbrirConfiguracoes
                    )
                }
            )

            Spacer(
                modifier = Modifier.height(
                    dimensionResource(id = R.dimen.spacing_large)
                )
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    dimensionResource(id = R.dimen.spacing_small)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {

                FiltroItem(
                    texto = stringResource(R.string.todos),
                    selecionado = uiState.filtroSelecionado == FiltroExtrato.TODOS,
                    onClick = {
                        onIntent(
                            ExtratoIntent.SelecionarFiltro(
                                FiltroExtrato.TODOS
                            )
                        )
                    }
                )

                FiltroItem(
                    texto = stringResource(R.string.entradas),
                    selecionado = uiState.filtroSelecionado == FiltroExtrato.ENTRADAS,
                    onClick = {
                        onIntent(
                            ExtratoIntent.SelecionarFiltro(
                                FiltroExtrato.ENTRADAS
                            )
                        )
                    }
                )

                FiltroItem(
                    texto = stringResource(R.string.saidas),
                    selecionado = uiState.filtroSelecionado == FiltroExtrato.SAIDAS,
                    onClick = {
                        onIntent(
                            ExtratoIntent.SelecionarFiltro(
                                FiltroExtrato.SAIDAS
                            )
                        )
                    }
                )
            }
        }

        item {

            Spacer(
                modifier = Modifier.height(
                    dimensionResource(id = R.dimen.spacing_large)
                )
            )

            when {

                uiState.isLoading -> {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                dimensionResource(id = R.dimen.spacing_extra_large)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                uiState.erro != null -> {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                    ) {

                        Text(text = uiState.erro)

                        Button(
                            onClick = {
                                onIntent(
                                    ExtratoIntent.CarregarExtrato
                                )
                            }
                        ) {
                            Text("Tentar novamente")
                        }
                    }
                }

                transacoesFiltradas.isEmpty() -> {

                    Text(
                        text = "Nenhuma transação encontrada.",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        textAlign = TextAlign.Center
                    )
                }

                else -> {

                    transacoesFiltradas
                        .groupBy { it.data }
                        .forEach { (data, transacoes) ->

                            Text(
                                text = data,
                                fontSize = dimensionResource(
                                    id = R.dimen.text_size_large
                                ).value.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(
                                    top = dimensionResource(
                                        id = R.dimen.spacing_large
                                    )
                                )
                            )

                            Column {

                                transacoes.forEach { card ->

                                    CardTransacao(
                                        idImage = card.imagem,
                                        descricao = card.descricao,
                                        nomeServico = card.nome,
                                        data = card.data,
                                        hora = card.hora,
                                        valor = card.valor,
                                        tipoTransacao = card.tipo
                                    )
                                }
                            }
                        }
                }
            }
        }
    }
}

@Composable
fun BoxDeBusca(
    pesquisa: String,
    onPesquisaChange: (String) -> Unit,
    onFiltroClick: () -> Unit
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(
            dimensionResource(id = R.dimen.spacing_small)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {

        TextField(
            value = pesquisa,
            onValueChange = onPesquisaChange,
            placeholder = {

                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.lupa),
                        contentDescription = "Buscar",
                        modifier = Modifier.size(
                            dimensionResource(
                                id = R.dimen.icon_size_medium
                            )
                        )
                    )

                    Spacer(
                        modifier = Modifier.width(
                            dimensionResource(id = R.dimen.spacing_small)
                        )
                    )

                    Text(
                        text = stringResource(
                            id = R.string.buscar_transacoes
                        )
                    )
                }
            },
            modifier = Modifier
                .border(
                    width = dimensionResource(
                        id = R.dimen.spacing_tiny
                    ),
                    color = CinzaAzulado,
                    shape = RoundedCornerShape(
                        dimensionResource(
                            id = R.dimen.spacing_medium
                        )
                    )
                )
                .background(
                    CinzaAzulado,
                    shape = RoundedCornerShape(
                        dimensionResource(
                            id = R.dimen.spacing_medium
                        )
                    )
                )
                .weight(1f),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )

        BotaoDetalhe(
            onClick = onFiltroClick
        )
    }
}

@Composable
fun BotaoDetalhe(
    onClick: () -> Unit
) {

    Button(
        onClick = onClick,
        contentPadding = PaddingValues(0.dp),
        modifier = Modifier
            .width(
                dimensionResource(id = R.dimen.logo_medium)
            )
            .height(
                dimensionResource(id = R.dimen.logo_medium)
            ),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = Branco
        )
    ) {

        Image(
            painter = painterResource(id = R.drawable.setting),
            contentDescription = "Filtro",
            modifier = Modifier
                .align(Alignment.CenterVertically)
                .size(
                    dimensionResource(
                        id = R.dimen.icon_size_semi_large
                    )
                )
        )
    }
}

@Composable
fun FiltroItem(
    texto: String,
    selecionado: Boolean,
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .border(
                width = dimensionResource(
                    id = R.dimen.spacing_tiny
                ),
                color = CinzaAzulado,
                shape = RoundedCornerShape(
                    dimensionResource(
                        id = R.dimen.spacing_large
                    )
                )
            )
            .background(
                if (selecionado) Preto else CinzaAzulado,
                shape = RoundedCornerShape(
                    dimensionResource(
                        id = R.dimen.spacing_large
                    )
                )
            )
            .clickable(onClick = onClick)
            .padding(
                horizontal = dimensionResource(
                    id = R.dimen.spacing_large
                ),
                vertical = dimensionResource(
                    id = R.dimen.spacing_medium
                )
            )
    ) {

        Text(
            text = texto,
            textAlign = TextAlign.Center,
            fontSize = dimensionResource(
                id = R.dimen.text_size_medium
            ).value.sp,
            color = if (selecionado) Branco else Preto
        )
    }
}

@Preview
@Composable
fun ExtratoScreenPreview() {
    ExtratoScreen(navController = rememberNavController())
}