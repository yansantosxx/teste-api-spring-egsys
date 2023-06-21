package com.teste.APIegSYS.model

import javax.persistence.Id
import javax.persistence.Entity
import javax.persistence.GeneratedValue
import java.sql.Timestamp

@Entity(name = "tarefas")
data class Tarefas(val titulo: String, val descricao: String, val id_categoria: String, val dateTime: Timestamp) {
    @Id
    @GeneratedValue
    var id: Long? = null
}