package com.avanade.carteiradigital.data.remote.api

import com.avanade.carteiradigital.data.remote.dto.TransacaoDto
import com.avanade.carteiradigital.data.remote.dto.CriarTransacaoDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface TransacaoApi {

    @GET("transacoes")
    suspend fun listarTransacoes(
        @Query("contaId") contaId: Long
    ): List<TransacaoDto>

    @POST("transacoes")
    suspend fun criarTransacao(
        @Body transacao: CriarTransacaoDto
    ): TransacaoDto
}