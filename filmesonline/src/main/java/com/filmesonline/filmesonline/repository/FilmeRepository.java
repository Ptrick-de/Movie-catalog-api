package com.filmesonline.filmesonline.repository;

import com.filmesonline.filmesonline.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilmeRepository extends JpaRepository<Filme, Long>   {
}
