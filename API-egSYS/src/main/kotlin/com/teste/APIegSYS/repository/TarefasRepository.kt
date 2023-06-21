package com.teste.APIegSYS.repository

import com.teste.APIegSYS.model.Tarefas
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TarefasRepository : JpaRepository<Tarefas, Long> {

}