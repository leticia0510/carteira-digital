package com.avanade.carteiradigital.di

import com.avanade.carteiradigital.presentation.viewmodel.CadastroViewModel
import com.avanade.carteiradigital.presentation.viewmodel.ExtratoViewModel
import com.avanade.carteiradigital.presentation.viewmodel.HomeViewModel
import com.avanade.carteiradigital.presentation.viewmodel.LoginViewModel
import com.avanade.carteiradigital.presentation.viewmodel.SplashViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {

    viewModelOf(::SplashViewModel)

    viewModelOf(::LoginViewModel)

    viewModelOf(::CadastroViewModel)

    viewModelOf(::HomeViewModel)

    viewModelOf(::ExtratoViewModel)

}