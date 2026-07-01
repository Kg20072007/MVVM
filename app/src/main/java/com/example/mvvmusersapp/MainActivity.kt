package com.example.mvvmusersapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mvvmusersapp.model.User
import com.example.mvvmusersapp.ui.theme.MVVMUsersAppTheme
import com.example.mvvmusersapp.viewmodel.UiState
import com.example.mvvmusersapp.viewmodel.UserViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MVVMUsersAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    UserListScreen()
                }
            }
        }
    }
}

@Composable
fun UserListScreen(
    viewModel: UserViewModel = viewModel()
) {

    val uiState by viewModel.uiState.collectAsState()

    when (uiState) {

        is UiState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is UiState.Success -> {

            val users = (uiState as UiState.Success).users

            LazyColumn {
                items(users) { user ->
                    UserItem(user)
                }
            }
        }

        is UiState.Error -> {

            val message = (uiState as UiState.Error).message

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "Error: $message",
                        color = MaterialTheme.colorScheme.error
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Button(
                        onClick = {
                            viewModel.loadUsers()
                        }
                    ) {
                        Text("Reintentar")
                    }
                }
            }
        }
    }
}

@Composable
fun UserItem(user: User) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = user.name,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = user.email,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}