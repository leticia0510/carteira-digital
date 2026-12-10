package com.avanade.carteiradigital.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.avanade.carteiradigital.R
import com.avanade.carteiradigital.Screen
import com.avanade.carteiradigital.presentation.component.CardTransacao
import com.avanade.carteiradigital.presentation.intent.HomeEffect
import com.avanade.carteiradigital.presentation.intent.HomeIntent
import com.avanade.carteiradigital.presentation.uistate.HomeUiState
import com.avanade.carteiradigital.presentation.viewmodel.HomeViewModel
import com.avanade.carteiradigital.ui.theme.Azul
import com.avanade.carteiradigital.ui.theme.Branco
import com.avanade.carteiradigital.ui.theme.CinzaAzulado
import org.koin.androidx.compose.koinViewModel
import java.text.NumberFormat
import java.util.Locale

@Composable
fun HomeScreen(
    navController: NavController
) {

    val homeViewModel: HomeViewModel = koinViewModel()

    val uiState by homeViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {

        homeViewModel.onIntent(HomeIntent.CarregarHome)

        homeViewModel.effect.collect { effect ->

            when (effect) {

                HomeEffect.NavigateToPix -> {
                    navController.navigate(Screen.PagamentoQrCode)
                }

                HomeEffect.NavigateToTransferir -> {
                    navController.navigate(Screen.PagamentoQrCode)
                }

                HomeEffect.NavigateToPagar -> {
                    navController.navigate(Screen.PagamentoQrCode)
                }

                HomeEffect.NavigateToQrCode -> {
                    navController.navigate(Screen.PagamentoQrCode)
                }

                HomeEffect.NavigateToTransacoes -> {
                    navController.navigate(Screen.PagamentoQrCode)
                }
            }
        }
    }

    HomeConteudo(
        uiState = uiState,
        onIntent = homeViewModel::onIntent
    )
}

@Composable
fun HomeConteudo(
    uiState: HomeUiState,
    onIntent: (HomeIntent) -> Unit
) {

    LazyColumn(
        modifier = Modifier
            .background(Branco)
            .fillMaxSize()
            .padding(dimensionResource(id = R.dimen.spacing_large))
    ) {

        item {
            CabecalhoHome(
                nomeUsuario = uiState.nomeUsuario
            )
        }

        item {
            Spacer(
                modifier = Modifier.size(
                    dimensionResource(id = R.dimen.spacing_medium)
                )
            )

            BoxSaldo(
                saldo = uiState.saldo,
                saldoVisivel = uiState.saldoVisivel,
                onSaldoClick = {
                    onIntent(HomeIntent.AlternarVisibilidadeSaldo)
                }
            )
        }

        item {
            Spacer(
                modifier = Modifier.size(
                    dimensionResource(id = R.dimen.spacing_medium)
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                BotaoServico(
                    idImage = R.drawable.pix,
                    descricao = stringResource(R.string.area_pix),
                    nomeServico = stringResource(R.string.pix),
                    onClick = {
                        onIntent(HomeIntent.PixClicked)
                    }
                )

                BotaoServico(
                    idImage = R.drawable.transacao,
                    descricao = stringResource(R.string.area_transferencia),
                    nomeServico = stringResource(R.string.transferir),
                    onClick = {
                        onIntent(HomeIntent.TransferirClicked)
                    }
                )

                BotaoServico(
                    idImage = R.drawable.varredura,
                    descricao = stringResource(R.string.area_pagamento),
                    nomeServico = stringResource(R.string.pagar),
                    onClick = {
                        onIntent(HomeIntent.PagarClicked)
                    }
                )

                BotaoServico(
                    idImage = R.drawable.codigo_qr,
                    descricao = stringResource(R.string.qr_code),
                    nomeServico = stringResource(R.string.qr_code),
                    onClick = {
                        onIntent(HomeIntent.QrCodeClicked)
                    }
                )
            }
        }

        item {
            Spacer(
                modifier = Modifier.size(
                    dimensionResource(id = R.dimen.spacing_large)
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = stringResource(R.string.ultimas_transacoes),
                    fontWeight = FontWeight.Bold,
                    fontSize = dimensionResource(
                        id = R.dimen.text_size_medium
                    ).value.sp
                )

                Text(
                    text = stringResource(R.string.ver_todas),
                    fontSize = dimensionResource(
                        id = R.dimen.text_size_medium
                    ).value.sp,
                    color = Azul,
                    modifier = Modifier.clickable {
                        onIntent(
                            HomeIntent.VerTodasTransacoesClicked
                        )
                    }
                )
            }

            Column {

                uiState.transacoes.forEach { card ->

                    CardTransacao(
                        idImage = card.image,
                        descricao = card.description,
                        nomeServico = card.name,
                        data = card.date,
                        hora = card.hour,
                        valor = card.value,
                        tipoTransacao = card.tipo
                    )
                }
            }
        }
    }
}

@Composable
fun BotaoServico(
    idImage: Int,
    descricao: String,
    nomeServico: String,
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .background(
                CinzaAzulado,
                shape = RoundedCornerShape(
                    dimensionResource(id = R.dimen.spacing_small)
                )
            )
            .width(dimensionResource(id = R.dimen.spacing_2x_large))
            .clickable(onClick = onClick)
            .padding(
                vertical = dimensionResource(id = R.dimen.spacing_medium)
            )
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {

            Image(
                painter = painterResource(id = idImage),
                contentDescription = descricao,
                modifier = Modifier.size(
                    dimensionResource(id = R.dimen.spacing_large)
                )
            )

            Spacer(
                modifier = Modifier.size(
                    dimensionResource(id = R.dimen.spacing_small)
                )
            )

            Text(
                text = nomeServico,
                fontSize = dimensionResource(
                    id = R.dimen.text_size_small
                ).value.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun CabecalhoHome(
    nomeUsuario: String
) {

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {

        Image(
            painter = painterResource(id = R.drawable.user),
            contentDescription = null,
            modifier = Modifier
                .padding(
                    end = dimensionResource(id = R.dimen.spacing_medium)
                )
                .size(
                    dimensionResource(id = R.dimen.logo_medium)
                )
                .clip(
                    RoundedCornerShape(
                        dimensionResource(id = R.dimen.spacing_extra_large)
                    )
                )
        )

        Column {

            Text(
                text = "Olá, $nomeUsuario!",
                fontWeight = FontWeight.Bold,
                fontSize = dimensionResource(
                    id = R.dimen.text_size_medium
                ).value.sp
            )

            Text(
                text = stringResource(R.string.que_bom)
            )
        }
    }
}

@Composable
fun BoxSaldo(
    saldo: Double,
    saldoVisivel: Boolean,
    onSaldoClick: () -> Unit
) {

    val saldoFormatado = "R$ ${"%.2f".format(saldo).replace(".", ",")}"

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                CinzaAzulado,
                shape = RoundedCornerShape(
                    dimensionResource(id = R.dimen.spacing_small)
                )
            )
            .padding(
                top = dimensionResource(id = R.dimen.spacing_medium),
                bottom = dimensionResource(id = R.dimen.spacing_extra_large),
                start = dimensionResource(id = R.dimen.spacing_medium),
                end = dimensionResource(id = R.dimen.spacing_medium)
            )
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {

            Column {

                Text(
                    text = stringResource(R.string.saldo_conta),
                    fontSize = dimensionResource(
                        id = R.dimen.text_size_medium
                    ).value.sp
                )

                Text(
                    text = if (saldoVisivel) {
                        saldoFormatado
                    } else {
                        "R$ ••••••"
                    },
                    fontWeight = FontWeight.Bold,
                    fontSize = dimensionResource(
                        id = R.dimen.text_size_2x_large
                    ).value.sp
                )
            }

            Image(
                painter = if (saldoVisivel) {
                    painterResource(id = R.drawable.esconder_senha)
                } else {
                    painterResource(id = R.drawable.mostrar_senha)
                },
                contentDescription = "Mostrar ou ocultar saldo",
                modifier = Modifier
                    .padding(
                        start = dimensionResource(id = R.dimen.spacing_large)
                    )
                    .size(
                        dimensionResource(id = R.dimen.icon_size_large)
                    )
                    .clickable(onClick = onSaldoClick)
            )
        }
    }
}

