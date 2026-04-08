package com.barella.GerenciamentoDeCategorias.Services;

import com.barella.GerenciamentoDeCategorias.Models.CategoriaModel;
import com.barella.GerenciamentoDeCategorias.Repositories.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {
    @Autowired
    private CategoriaRepository categoriaRepository;

    //Delete
    public void deletarCategoria(Long id){
        categoriaRepository.deleteById(id);
    }
    //post
    public CategoriaModel criarCategoria(CategoriaModel categoria){
        return categoriaRepository.save(categoria);
    }
    //listar
    public List<CategoriaModel> listarCategoria(){
        return categoriaRepository.findAll();
    }
    //buscar por id
    public CategoriaModel buscarPorId(Long id){
        return categoriaRepository.findById(id).get();
    }
}
