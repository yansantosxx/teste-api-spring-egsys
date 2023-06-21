package com.teste.APIegSYS.entity

import com.teste.APIegSYS.model.Categoria
import com.teste.APIegSYS.repository.CategoriaRepository
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultHandlers
import org.springframework.test.web.servlet.result.MockMvcResultMatchers


@SpringBootTest
@AutoConfigureMockMvc
class CategoriaTest (){

    @Autowired
    lateinit var categoria: CategoriaRepository

    @Autowired
    lateinit var mockMvc: MockMvc

    @Test
    fun `test find all`() {
        categoria.save(Categoria(nome = "Casa Mae", descricao = "Casa da minha mae", endereco = "rua xxx casa 10 - Brasilia"))

        mockMvc.perform(MockMvcRequestBuilders.get("/categorias/buscarTodasCategorias"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("\$[0].id").isNumber)
            .andExpect(MockMvcResultMatchers.jsonPath("\$[0].nome").isString)
            .andExpect(MockMvcResultMatchers.jsonPath("\$[0].descricao").isString)
            .andExpect(MockMvcResultMatchers.jsonPath("\$[0].endereco").isString)
            .andDo(MockMvcResultHandlers.print())
    }
}