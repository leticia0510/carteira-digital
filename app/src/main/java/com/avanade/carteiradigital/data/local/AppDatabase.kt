
package com.avanade.carteiradigital.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

import com.avanade.carteiradigital.data.local.dao.UsuarioDao
import com.avanade.carteiradigital.data.local.entity.TokenRecuperacaoEntity
import com.avanade.carteiradigital.data.local.entity.UsuarioEntity
import com.avanade.carteiradigital.data.local.entity.ConfiguracaoEntity
import com.avanade.carteiradigital.data.local.entity.NotificacaoEntity
import com.avanade.carteiradigital.data.local.entity.ContaEntity
import com.avanade.carteiradigital.data.local.entity.AgendamentoEntity
import com.avanade.carteiradigital.data.local.entity.FavoritoEntity
import com.avanade.carteiradigital.data.local.entity.CategoriaEntity
import com.avanade.carteiradigital.data.local.entity.TransacaoEntity
import com.avanade.carteiradigital.data.local.entity.TransferenciaEntity
import com.avanade.carteiradigital.data.local.entity.PagamentoQrEntity
import com.avanade.carteiradigital.data.local.entity.ComprovanteEntity

@Database(
    entities = [
        UsuarioEntity::class,
        TokenRecuperacaoEntity::class,
        ConfiguracaoEntity::class,
        NotificacaoEntity::class,
        ContaEntity::class,
        AgendamentoEntity::class,
        FavoritoEntity::class,
        CategoriaEntity::class,
        TransacaoEntity::class,
        TransferenciaEntity::class,
        PagamentoQrEntity::class,
        ComprovanteEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun usuarioDao(): UsuarioDao

    companion object {
        const val DATABASE_NAME = "carteira_digital.db"
    }
}
