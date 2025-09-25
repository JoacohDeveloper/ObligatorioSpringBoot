package com.obligatorio.obligatorio.controladores;

import java.io.File;
import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/uploadfile")
public class controladorPruebas {

    @GetMapping
    public String mostrarFormulario(Model model) {

        File carpetaDestino = new File("C:/ArchivosSubidos");

        String[] archivos = carpetaDestino.list();

        model.addAttribute("archivos", archivos);

        return "subir-archivo";
    }

    @PostMapping
    public String subirArchivo(MultipartFile archivo, RedirectAttributes attributes) {

        if (archivo.isEmpty()) {
            attributes.addFlashAttribute("mensaje", "El archivo no es valido");
            return "redirect:/uploadfile";
        }

        File carpetaDestino = new File("C:/ArchivosSubidos");

        File archivoDestino = new File(carpetaDestino, archivo.getOriginalFilename());

        System.out.println("\nFile Size: " + archivo.getSize() + " bytes");

        System.out.println("Nombre del archivo: " + archivo.getOriginalFilename());

        System.out.println("Tipo de contenido: " + archivo.getContentType() + "\n");

        try {
            archivo.transferTo(archivoDestino);

            attributes.addFlashAttribute("mensaje", "archivo subido");
        } catch (IOException e) {
            attributes.addFlashAttribute("mensaje", "No se pudo subir el archivo");
        }

        return "redirect:/uploadfile";
    }
}
