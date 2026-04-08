package com.barella.GerenciamentoDeCategorias.Repositories;

import com.barella.GerenciamentoDeCategorias.Models.CategoriaModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<CategoriaModel, Long> {
}
