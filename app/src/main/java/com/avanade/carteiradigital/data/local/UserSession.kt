package com.avanade.carteiradigital.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.dataStore by preferencesDataStore(
    name = "user_session"
)

class UserSession(
    private val context: Context
) {

    companion object {
        private val USER_ID = longPreferencesKey("user_id")
    }

    suspend fun salvarUsuarioId(usuarioId: Long) {

        context.dataStore.edit { preferences ->
            preferences[USER_ID] = usuarioId
        }
    }

    suspend fun buscarUsuarioId(): Long? {

        val preferences = context.dataStore.data.first()

        return preferences[USER_ID]
    }

    suspend fun limparSessao() {

        context.dataStore.edit { preferences ->
            preferences.remove(USER_ID)
        }
    }
}
