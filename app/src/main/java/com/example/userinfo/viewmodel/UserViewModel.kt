package com.example.userinfo.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.userinfo.data.User
import com.example.userinfo.data.UserDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch


class UserViewModel(application: Application) : AndroidViewModel(application){

    private val userDataStore  = UserDataStore(application)

    val user : Flow<User> = userDataStore.getUser

    fun saveUser(name : String, email : String, age : Int )
    {
        viewModelScope.launch {
            userDataStore.saveUser(User(name, email, age))
        }
    }
}