package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data

import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Clothe
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.User

object UserRepository {

    private val userExample = mutableListOf(
        User(
            id = 1,
            nombre = "Carles"
        )
    )


    fun getAllUsers(): List<User> {
        return userExample.toList()
    }

    //Method for getting a clothe by id
    fun getUserById(id: Int): User? {
        return userExample.find { it.id == id }
    }


}