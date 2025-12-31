package com.example.userinfo.data

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore("user_prefs")

class UserDataStore( private val context: Context) {

    companion object {
        val NAME  = stringPreferencesKey("Name")
        val EMAIL = stringPreferencesKey("Email")
        val AGE = intPreferencesKey("Age")

    }

    suspend fun saveUser( user : User){
        context.dataStore.edit { prefs ->
            prefs[NAME] = user.name
            prefs[EMAIL] = user.email
            prefs[AGE] = user.age
        }
    }

    val getUser: Flow<User> = context.dataStore.data.map { prefs ->
        User (
            name = prefs[NAME] ?: "",
            email = prefs[EMAIL] ?: "",
            age = prefs[AGE] ?: 0
        )
    }
}