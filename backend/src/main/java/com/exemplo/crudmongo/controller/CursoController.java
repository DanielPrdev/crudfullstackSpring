package com.exemplo.crudmongo.controller;

import com.exemplo.crudmongo.Model.Curso;
import com.exemplo.crudmongo.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/cursos")
@CrossOrigin(origins = "*")
public class CursoController {

    @Autowired
    private CursoService service;

    // ✅ Listar todos os cursos
    @GetMapping
    public List<Curso> listar() {
        return service.listarTodos();
    }

    // ✅ Criar novo curso
    @PostMapping
    public ResponseEntity<Curso> criar(@RequestBody Curso curso) {
        Curso novo = service.salvar(curso);
        return ResponseEntity.ok(novo);
    }

    // ✅ Atualizar curso existente
    @PutMapping("/{id}")
    public ResponseEntity<Curso> atualizar(@PathVariable Long id, @RequestBody Curso curso) {
        Curso atualizado = service.atualizar(id, curso);
        return ResponseEntity.ok(atualizado);
    }

    // ✅ Excluir curso
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> excluir(@PathVariable Long id) {
        service.excluir(id);
        Map<String, String> resposta = new HashMap<>();
        resposta.put("mensagem", "Curso excluído com sucesso!");
        return ResponseEntity.ok(resposta);
    }

    // ✅ Buscar curso por ID (opcional)
    @GetMapping("/{id}")
    public ResponseEntity<Curso> buscarPorId(@PathVariable Long id) {
        Curso curso = service.buscarPorId(id);
        return ResponseEntity.ok(curso);
    }

    // ✅ Tratamento de erros (exceções)
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleInvalidParams(IllegalArgumentException ex) {
        Map<String, String> erro = new HashMap<>();
        erro.put("erro", ex.getMessage());
        return ResponseEntity.badRequest().body(erro);
    }
}
