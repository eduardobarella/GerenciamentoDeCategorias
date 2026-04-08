package com.barella.GerenciamentoDeCategorias.Controllers;

import com.barella.GerenciamentoDeCategorias.Models.CategoriaModel;
import com.barella.GerenciamentoDeCategorias.Services.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RequestMapping("/categorias")
@RestController
public class CategoriaController {
    @Autowired
    private CategoriaService categoriaService;

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deletarCategoria(@PathVariable Long id){
        categoriaService.deletarCategoria(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<CategoriaModel>> listarCategorias(){
        List<CategoriaModel> request = categoriaService.listarCategoria();
        return ResponseEntity.ok().body(request);
    }
    @GetMapping(path = "/{id}")
    public ResponseEntity<CategoriaModel> buscarporId(@PathVariable Long id){
        CategoriaModel request = categoriaService.buscarPorId(id);
        return ResponseEntity.ok().body(request);
    }
    @PostMapping
    public ResponseEntity<CategoriaModel> criarCategoria(@RequestBody CategoriaModel categoria){
        CategoriaModel request = categoriaService.criarCategoria(categoria);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(request.getId())
                .toUri();
        return ResponseEntity.created(uri).build();
    }
}
