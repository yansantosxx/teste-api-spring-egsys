package com.teste.APIegSYS.configuration

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpMethod
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.provisioning.InMemoryUserDetailsManager

@Configuration
@EnableWebSecurity
class WebSecurityConfiguration : WebSecurityConfigurerAdapter() {

    override fun configure(http: HttpSecurity) {
        http
        .csrf().disable()
            .authorizeRequests()
            .antMatchers(HttpMethod.DELETE, "/").hasRole("ADMIN")
            .antMatchers(HttpMethod.PUT, "/").hasRole("ADMIN")
            .antMatchers(HttpMethod.POST,"/").hasRole("ADMIN")
            .antMatchers(HttpMethod.GET, "/swagger-ui.html").hasRole("ADMIN")
            .antMatchers(HttpMethod.GET, "/categorias/buscarTodasCategorias").permitAll()
            .antMatchers(HttpMethod.GET, "/tarefas/buscarTodasTarefas").permitAll()
            .anyRequest()
            .authenticated()
            .and()
            .httpBasic();
    }

    @Bean
    override fun userDetailsService(): UserDetailsService {
        val egSYS = User.withDefaultPasswordEncoder()
            .username("egSYS")
            .password("123")
            .roles("ADMIN")
            .build()

        return InMemoryUserDetailsManager(egSYS)
    }
}