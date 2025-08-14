/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.Gabriel.Caso2;

import java.util.Locale;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class ProjectConfig implements WebMvcConfigurer {

    @Bean
    public LocaleResolver localeResolver() {
        var slr = new SessionLocaleResolver();
        slr.setDefaultLocale(Locale.getDefault());
        slr.setLocaleAttributeName("session.current.locale");
        slr.setTimeZoneAttributeName("session.current.timezone");
        return slr;
    }

    @Bean
    public LocaleChangeInterceptor localeChangeInterceptor() {
        var lci = new LocaleChangeInterceptor();
        lci.setParamName("lang");
        return lci;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registro) {
        registro.addInterceptor(localeChangeInterceptor());
    }

    @Bean("messageSource")
    public MessageSource messageSource() {
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setBasenames("messages");
        messageSource.setDefaultEncoding("UTF-8");
        return messageSource;
    }

@Override
public void addViewControllers(ViewControllerRegistry registry) {
    registry.addViewController("/").setViewName("index");
    registry.addViewController("/index").setViewName("index");
    registry.addViewController("/login").setViewName("login");
    registry.addViewController("/registro/nuevo").setViewName("registro/nuevo");

    // Películas
    registry.addViewController("/pelicula/nuevo").setViewName("pelicula/nuevo");
    registry.addViewController("/pelicula/eliminar").setViewName("pelicula/eliminar");
    registry.addViewController("/pelicula/listado").setViewName("pelicula/listado");
    registry.addViewController("/pelicula/ver").setViewName("pelicula/ver");
    registry.addViewController("/pelicula/modificar").setViewName("pelicula/modificar");
    registry.addViewController("/pelicula/guardar").setViewName("pelicula/guardar");

    // Géneros
    registry.addViewController("/genero/nuevo").setViewName("genero/nuevo");
    registry.addViewController("/genero/eliminar").setViewName("genero/eliminar");
    registry.addViewController("/genero/listado").setViewName("genero/listado");
    registry.addViewController("/genero/modificar").setViewName("genero/modificar");
    registry.addViewController("/genero/guardar").setViewName("genero/guardar");

    registry.addViewController("/nosotros/listado").setViewName("nosotros/listado");
}

@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .authorizeHttpRequests(requests -> requests

            // Permitir acceso público
            .requestMatchers(
                "/", "/index", "/errores/**", "/carrito/**", "/pruebas/**",
                "/registro/**", "/js/**", "/webjars/**", 
                "/image/**", "/video/**", "/css/**"
            ).permitAll()

            // Solo ADMIN puede eliminar
            .requestMatchers(
                "/pelicula/eliminar/**",
                "/genero/eliminar/**",
                "/usuario/eliminar/**"
            ).hasRole("ADMIN")

            // ADMIN o VENDEDORES pueden crear/modificar
            .requestMatchers(
                "/pelicula/nuevo", "/pelicula/guardar",
                "/pelicula/modificar/**",
                "/genero/nuevo", "/genero/guardar",
                "/genero/modificar/**",
                "/usuario/nuevo", "/usuario/guardar",
                "/usuario/modificar/**",
                "/reportes/**"
            ).hasAnyRole("ADMIN", "VENDEDOR")

            // Todos los roles pueden listar o ver películas y géneros
            .requestMatchers(
                "/pelicula/listado",
                "/pelicula/ver/**",
                "/genero/listado",
                "/nosotros/listado"
            ).hasAnyRole("ADMIN", "VENDEDOR", "USER")

            .anyRequest().authenticated()
        )
        .formLogin(form -> form
            .loginPage("/login")
            .permitAll()
        )
        .logout(logout -> logout.permitAll())
        .csrf().disable();

    return http.build();
}

@Autowired
private UserDetailsService userDetailsService;

@Autowired
public void configurerGlobal(AuthenticationManagerBuilder build) throws Exception {
    build.userDetailsService(userDetailsService)
         .passwordEncoder(new BCryptPasswordEncoder());
}
}
