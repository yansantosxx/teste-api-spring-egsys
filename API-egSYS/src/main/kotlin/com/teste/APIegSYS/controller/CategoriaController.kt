package com.teste.APIegSYS.controller

import com.teste.APIegSYS.model.Categoria
import com.teste.APIegSYS.repository.CategoriaRepository
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*


@RestController
@RequestMapping("categorias")
class CategoriaController (private val repository: CategoriaRepository){

    @PostMapping("/criarCategoria")
    fun create(@RequestBody categoria : Categoria) =
        try{
        repository.save(categoria);
        ResponseEntity.ok("{\"code\":200, \"resultado\":\"" + "Categoria criada com sucesso" + "\"}");
        }catch (_: Exception){};

    @DeleteMapping("/deletarCategoria/{id}")
    fun delete(@PathVariable id: Long) : ResponseEntity<Void> =
    repository.findById(id).map { repository.delete(it);
        ResponseEntity<Void>(HttpStatus.OK)
    }.orElse(ResponseEntity.notFound().build())

    @PutMapping("/atualizarCategoria/{id}")
    fun update(@PathVariable id: Long, @RequestBody categoria: Categoria) : ResponseEntity<Categoria> = repository.findById(id).map {
        val categoriaToUpdate = it.copy (nome = categoria.nome, descricao = categoria.descricao, endereco = categoria.endereco)
        delete(id);
        ResponseEntity.ok(repository.save(categoriaToUpdate))
    }.orElse(ResponseEntity.notFound().build())

    @GetMapping("/buscarTodasCategorias")
    fun buscarTodasCategorias(): List<Categoria> = repository.findAll();

    @GetMapping("/buscarUmaCategoria/{id}")
    fun buscarCategoriaId(@PathVariable id: Long) : ResponseEntity<Categoria> = repository.findById(id).map {
        ResponseEntity.ok(it)
    }.orElse(ResponseEntity.notFound().build());

}