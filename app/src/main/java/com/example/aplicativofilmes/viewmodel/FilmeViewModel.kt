package com.example.aplicativofilmes.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.aplicativofilmes.model.Filme
import com.example.aplicativofilmes.model.Validacao

class FilmeViewModel: ViewModel() {

    var listaFilmes = mutableStateOf(listOf<Filme>())
        private set

    fun salvarFilme(titulo: String, diretor: String) : String {
        if (Validacao.Companion.haCamposEmBranco(titulo, diretor)) {
            return "Preencha todos os campos!"
        }

        var filme = Filme(
            Validacao.Companion.getId(),
            titulo,
            diretor
        )

        listaFilmes.value += filme

        return "Filme salvo com sucesso!"
    }

    fun excluirFilme(id: Int) {
        listaFilmes.value = listaFilmes.value.filter { it.id != id }
    }

    fun atualizarFilme(id: Int, titulo: String, diretor: String) : String {
        if (Validacao.Companion.haCamposEmBranco(titulo, diretor)) {
            return ("Ao editar, preencha todos os dados do filme!")
        }

        val filmesAtualizados = listaFilmes.value.map { filme ->
            if (filme.id == id) {
                filme.copy(titulo = titulo, diretor = diretor)
            } else {
                filme
            }
        }

        listaFilmes.value = filmesAtualizados

        return "Filme atualizado!"
    }
}