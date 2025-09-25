package com.obligatorio.obligatorio.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequestMapping("/")
public class ControladorInicio {

    @GetMapping
    public String Page() {

        return "index";
    }
}
