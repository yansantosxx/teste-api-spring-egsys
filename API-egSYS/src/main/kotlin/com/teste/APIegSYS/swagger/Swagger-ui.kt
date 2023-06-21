package com.teste.APIegSYS.swagger

import io.swagger.v3.oas.annotations.OpenAPIDefinition
import io.swagger.v3.oas.annotations.info.Contact
import io.swagger.v3.oas.annotations.info.Info
import io.swagger.v3.oas.annotations.info.License

@OpenAPIDefinition(info = Info(
    title = "API-egSYS",
    version = "1.0",
    description = "API Restfull desenvolvida em kotlin com Spring Boot",
    license = License(name = "Apache 2.0"),
    contact = Contact(url = "https://www.linkedin.com/in/yan-zaremar%C3%A9-660179161/", name = "Yan Zaremaré", email = "yansantos060796@gmail.com")
))
class Swagger {
}