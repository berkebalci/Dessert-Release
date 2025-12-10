package com.example.dessertrelease.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.sql.DataSource

class UserPreferencesRepository(
    private val datastore: DataStore<Preferences>
) {


    private companion object{
        val IS_LINEAR_LAYOUT = booleanPreferencesKey("is_linear_layout")
        const val TAG = "UserPreferencesRepo"
    }
    val preferences: Flow<Boolean> = datastore.data.map {
            preferences ->
        preferences[IS_LINEAR_LAYOUT] ?: true
    }
    suspend fun saveLayoutPreference(isLinearLayout: Boolean){
        datastore.edit {
            preferences ->
            preferences[IS_LINEAR_LAYOUT] = isLinearLayout

        }
    }




}