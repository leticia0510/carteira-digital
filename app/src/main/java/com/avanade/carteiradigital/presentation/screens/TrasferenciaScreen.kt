package com.avanade.carteiradigital.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.avanade.carteiradigital.R
import com.avanade.carteiradigital.presentation.component.BotaoLaranja
import com.avanade.carteiradigital.presentation.component.FiltroItem
import com.avanade.carteiradigital.presentation.component.InputPadrao
import com.avanade.carteiradigital.ui.theme.Branco

@Composable
fun TrasferenciaScreen() {
    LazyColumn(
        modifier = Modifier
            .background(Branco)
            .fillMaxSize()
            .padding(dimensionResource(id = R.dimen.spacing_large))
    ) {
        item {
            Row (
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(id = R.string.transferencia),
                    fontSize = dimensionResource(id = R.dimen.text_size_2x_large).value.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = dimensionResource(id = R.dimen.spacing_extra_large)),
                ) {
                Text(
                    text = stringResource(id = R.string.conta_destino),
                    fontSize = dimensionResource(id = R.dimen.text_size_large).value.sp,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = dimensionResource(id = R.dimen.spacing_medium)),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FiltroItem(
                        texto = stringResource(id = R.string.chave_pix),
                        selecionado = true,
                        onClick = { /* Lógica para selecionar o filtro "Chave Pix" */ }
                    )
                    FiltroItem(
                        texto = stringResource(id = R.string.agencia_conta),
                        selecionado = false,
                        onClick = { /* Lógica para selecionar o filtro "Ag" */ }
                    )
                    FiltroItem(
                        texto = stringResource(id = R.string.contato),
                        selecionado = false,
                        onClick = { /* Lógica para selecionar o filtro "Chave Pix" */ }
                    )
                }
            }
        }
        item {
            InputPadrao(
                label = stringResource(id = R.string.chave_pix),
                placeholder = stringResource(id = R.string.digite_a_chave_pix),
                texto = "",
                onValueChange = { /* Lógica para lidar com a mudança de valor */ },
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.padding(vertical = dimensionResource(id = R.dimen.spacing_medium)))
            InputPadrao(
                label = stringResource(id = R.string.valor),
                placeholder = stringResource(id = R.string.rs),
                texto = "",
                onValueChange = { /* Lógica para lidar com a mudança de valor */ },
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.padding(vertical = dimensionResource(id = R.dimen.spacing_medium)))
            InputPadrao(
                label = stringResource(id = R.string.descricao),
                placeholder = stringResource(id = R.string.exemplo),
                texto = "",
                onValueChange = { /* Lógica para lidar com a mudança de valor */ },
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.padding(vertical = dimensionResource(id = R.dimen.spacing_2x_large)))
            BotaoLaranja(
                onClick = { /* Lógica para lidar com o clique no botão */ },
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(id = R.string.continuar)
            )
        }
    }
}

@Preview
@Composable
fun TrasferenciaScreenPreview() {
    TrasferenciaScreen()
}