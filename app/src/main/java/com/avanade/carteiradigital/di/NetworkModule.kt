package com.avanade.carteiradigital.di

import com.avanade.carteiradigital.data.remote.RetrofitClient
import com.avanade.carteiradigital.data.repository.TransacaoRepositoryImpl
import com.avanade.carteiradigital.domain.repository.TransacaoRepository
import org.koin.dsl.module

val networkModule = module {

    single {
        RetrofitClient.transacaoApi
    }

    single<TransacaoRepository> {
        TransacaoRepositoryImpl(
            transacaoApi = get()
        )
    }
}