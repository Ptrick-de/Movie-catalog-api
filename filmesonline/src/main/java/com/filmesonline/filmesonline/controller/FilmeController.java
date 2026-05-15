package com.filmesonline.filmesonline.controller;

import com.filmesonline.filmesonline.model.Filme;
import com.filmesonline.filmesonline.service.FilmeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    //injecao de dependencia
    private final FilmeService filmeService;

    public FilmeController(FilmeService filmeService) {
        this.filmeService = filmeService;
    }


    @GetMapping
    public List<Filme> getAll() {return filmeService.getAll();}

    @PostMapping
    public Filme create(@RequestBody Filme filme){return filmeService.save(filme); }
}
