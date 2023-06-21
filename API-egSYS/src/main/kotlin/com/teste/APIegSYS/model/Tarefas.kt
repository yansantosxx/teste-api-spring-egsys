package com.teste.APIegSYS.model

import lombok.Data
import javax.persistence.Id
import javax.persistence.Entity
import javax.persistence.GeneratedValue
import java.sql.Timestamp

@Data
@Entity(name = "tarefas")
data class Tarefas(val titulo: String, val descricao: String, val id_categoria: String, val dateTime: Timestamp) {
    @Id
    @GeneratedValue
    var id: Long? = null
}