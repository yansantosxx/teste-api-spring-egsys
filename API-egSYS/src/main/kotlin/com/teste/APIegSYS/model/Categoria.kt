package com.teste.APIegSYS.model

import javax.persistence.Entity
import javax.persistence.GeneratedValue
import javax.persistence.Id

@Entity(name = "categorias")
data class Categoria(val nome: String, val descricao: String, val endereco: String) {
    @Id
    @GeneratedValue
    var id: Long? = null;
}