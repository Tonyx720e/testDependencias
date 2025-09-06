package com.dependencias.pruebas.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class TestController {

    @GetMapping("/dependencias")
    public String dependencia(){
        return "Dependencia utilizada en este proyecto: Spring Boot Starter Web"
        + " spring-boot-starter-parent";
    }

    @GetMapping("/")
    public String hello(){
        return "Test de ------> Spring web funciona correctamente";
    }

    @GetMapping("/saludo")
    public String saludo(@RequestParam(defaultValue = "Mundo") String nombre){
        return "Test.... Hola " + nombre + " Esto es Spring boot";

    }

    @GetMapping("/Productos")
    public String productos(){
        return "Test.... Aqui lista de productos";
    }

    @GetMapping("/usuarios")
    public String usuarios(){
        return "Test.... Aqui lista de usuarios";
    }

 @GetMapping("/info")
    public String info() {
        return """
            <h2>Información del endpoint</h2>
            <p>Spring Boot Starter Web está funcionando</p>
            <p>Endpoints disponibles:</p>
            <ul>
                <li>GET / - Página de inicio</li>
                <li>GET /saludo?nombre=TuNombre - Saludo personalizado</li>
                <li>GET /info - Esta página</li>
            </ul>
            """;
    }

}
