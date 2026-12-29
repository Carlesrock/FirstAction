package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.data

import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.model.Usuario

object UsuarioRepositorio {

    private val usuarioExample = mutableListOf(
        Usuario(
            id = 1,
            nombre = "Carles",
            fotoPerfil ="https://lh3.googleusercontent.com/a/ACg8ocKG_jLLZwwPLUEf8cic5N7AaBbWN0nr3l69yk9pZhN19RN0JQ=s60-c-mo"
        )
    )


    fun getAllUsers(): List<Usuario> {
        return usuarioExample.toList()
    }

    //Method for getting a clothe by id
    fun getUserById(id: Int): Usuario? {
        return usuarioExample.find { it.id == id }
    }


}