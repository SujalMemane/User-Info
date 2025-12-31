package com.example.userinfo.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.userinfo.viewmodel.UserViewModel
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext



@Composable
fun inputScreen(viewModel: UserViewModel) {


    val user by viewModel.user.collectAsStateWithLifecycle(
        initialValue = null
    )

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }

    var isSaved by remember { mutableStateOf(false) }
    val context = LocalContext.current



    LaunchedEffect(user) {

        user?.let {
            name = it.name
            email = it.email
            age = if (it.age == 0) "" else it.age.toString()
        }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "User Info ",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Age") },

//            keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(
//                keyboardType = KeyboardType.Number
//            ),
            modifier = Modifier.fillMaxWidth()
        )


        Button(
            onClick = {
                viewModel.saveUser(
                    name,
                    email,
                    age.toIntOrNull() ?: 0,
                )
                isSaved = true
                Toast.makeText(context, "Saved successfully", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(" Save/Update")
        }

        if(isSaved) {
            Text(text = "Name: $name")
            Text(text = "Email: $email")
            Text(text = "Age: $age")
        }
    }

}