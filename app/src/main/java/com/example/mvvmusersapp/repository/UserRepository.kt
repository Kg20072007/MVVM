package com.example.mvvmusersapp.repository

import com.example.mvvmusersapp.model.User
import kotlinx.coroutines.delay

class UserRepository {

    suspend fun getUsers(): List<User> {
        delay(2000)

        return listOf(
            User(1, "Angie Gomez", "angie@gmail.com"),
            User(2, "Viviana Gomez", "vivianagomez@gmail.com"),
            User(3, "Sebastian Martinez", "sebastian@gmail.com")
        )
    }
}