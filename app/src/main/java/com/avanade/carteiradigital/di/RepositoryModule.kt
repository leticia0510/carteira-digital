package com.avanade.carteiradigital.di

import com.avanade.carteiradigital.data.local.UserSession
import com.avanade.carteiradigital.data.repository.ContaRepositoryImpl
import com.avanade.carteiradigital.data.repository.TransacaoRepositoryImpl
import com.avanade.carteiradigital.data.repository.UsuarioRepositoryImpl
import com.avanade.carteiradigital.domain.repository.ContaRepository
import com.avanade.carteiradigital.domain.repository.TransacaoRepository
import com.avanade.carteiradigital.domain.repository.UsuarioRepository
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module


val repositoryModule = module {

    single<UsuarioRepository> {
        UsuarioRepositoryImpl(
            get(),
            get()
        )
    }

    single {
        UserSession(androidContext())
    }

    single<ContaRepository> {
        ContaRepositoryImpl(
            get()
        )
    }

    single<TransacaoRepository> {
        TransacaoRepositoryImpl(
            get()
        )
    }

}