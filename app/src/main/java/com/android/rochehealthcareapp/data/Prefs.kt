package com.android.rochehealthcareapp.data

import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import android.content.Context
import kotlinx.coroutines.flow.map
val Context.securePrefs by preferencesDataStore(name = "secure")
object Keys { val TOKEN = stringPreferencesKey("token") }
suspend fun saveToken(ctx: Context, token: String) =
    ctx.securePrefs.edit { it[Keys.TOKEN] = token }
fun tokenFlow(ctx: Context) = ctx.securePrefs.data.map { it[Keys.TOKEN]