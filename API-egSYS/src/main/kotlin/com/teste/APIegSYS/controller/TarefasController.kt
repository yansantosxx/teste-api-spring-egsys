package com.teste.APIegSYS.controller

import com.teste.APIegSYS.repository.CategoriaRepository
import com.teste.APIegSYS.repository.TarefasRepository
import com.teste.APIegSYS.model.Tarefas
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("tarefas")
class TarefasController(private val repository: TarefasRepository, private val categoriaRepository: CategoriaRepository) {

    @PostMapping("/criarTarefa")
    fun create(@RequestBody tarefas : Tarefas) =
        try {
            val result = CategoriaController(categoriaRepository).buscarTodasCategorias();
            if(!result.isEmpty()){
                repository.save(tarefas);
                ResponseEntity.ok("{\"code\":200, \"resultado\":\"" + "Tarefa criada com sucesso" + "\"}");
            }else{
            ResponseEntity.ok("{\"code\":500, \"message\":\"" + "Erro: Não é possível criar tarefas, as Categorias não foram criadas" + "\"}");
            }
            }catch (_: Exception){}

    @DeleteMapping("/deletarTarefa/{id}")
    fun delete(@PathVariable id: Long) : ResponseEntity<Void> =
        repository.findById(id).map { repository.delete(it);
            ResponseEntity<Void>(HttpStatus.OK)
        }.orElse(ResponseEntity.notFound().build())

    @PutMapping("/atualizarTarefa/{id}")
    fun update(@PathVariable id: Long, @RequestBody tarefas: Tarefas) : ResponseEntity<Tarefas> = repository.findById(id).map {
        val tarefasToUpdate = it.copy (titulo = tarefas.titulo, descricao = tarefas.descricao, id_categoria = tarefas.id_categoria, dateTime = tarefas.dateTime)
        delete(id);
        ResponseEntity.ok(repository.save(tarefasToUpdate))
    }.orElse(ResponseEntity.notFound().build())

    @GetMapping("/buscarTodasTarefas")
    fun buscarTodasTarefas(): List<Tarefas> = repository.findAll();

    @GetMapping("/buscarUmaTarefa/{id}")
    fun buscarTarefaId(@PathVariable id: Long) : ResponseEntity<Tarefas> = repository.findById(id).map {
        ResponseEntity.ok(it)
    }.orElse(ResponseEntity.notFound().build());

}