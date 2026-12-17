package com.avanade.carteiradigital.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.avanade.carteiradigital.R
import com.avanade.carteiradigital.ui.theme.Branco
import com.avanade.carteiradigital.ui.theme.CinzaAzulado
import com.avanade.carteiradigital.ui.theme.Preto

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
                    id = R.dimen.spacing_medium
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
                id = R.dimen.text_size_2x_small
            ).value.sp,
            color = if (selecionado) Branco else Preto
        )
    }
}