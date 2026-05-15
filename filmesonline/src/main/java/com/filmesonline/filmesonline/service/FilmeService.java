package com.filmesonline.filmesonline.service;

import com.filmesonline.filmesonline.model.Filme;
import com.filmesonline.filmesonline.repository.FilmeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmeService {

    private final FilmeRepository filmeRepository;

    public FilmeService(FilmeRepository filmeRepository) {
        this.filmeRepository = filmeRepository;
    }
    //listar
    public List<Filme> getAll(){return filmeRepository.findAll();}
    //criar
    public Filme save(Filme filme) {return filmeRepository.save(filme);}
    //deletar
    public void delete(Long id){filmeRepository.deleteById(id);}
}
