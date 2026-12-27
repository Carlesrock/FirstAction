package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data

import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.User

object UserRepository {

    private val userExample = mutableListOf(
        User(
            id = 1,
            nombre = "Carles",
            fotoPerfil ="https://lh3.googleusercontent.com/a/ACg8ocKG_jLLZwwPLUEf8cic5N7AaBbWN0nr3l69yk9pZhN19RN0JQ=s60-c-mo"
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