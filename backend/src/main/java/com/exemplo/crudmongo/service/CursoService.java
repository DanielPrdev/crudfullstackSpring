package com.exemplo.crudmongo.service;

import com.exemplo.crudmongo.Model.Curso;
import com.exemplo.crudmongo.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CursoService {

    @Autowired
    private CursoRepository repository;

    // ✅ Listar todos os cursos
    public List<Curso> listarTodos() {
        return repository.findAll();
    }

    // ✅ Criar novo curso
    public Curso salvar(Curso curso) {
        if (curso.getNome() == null || curso.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome do curso é obrigatório.");
        }
        if (curso.getCargaHoraria() <= 0) {
            throw new IllegalArgumentException("A carga horária deve ser maior que zero.");
        }
        return repository.save(curso);
    }

    // ✅ Atualizar curso existente
    public Curso atualizar(Long id, Curso novoCurso) {
        return repository.findById(id).map(curso -> {
            curso.setNome(novoCurso.getNome());
            curso.setCargaHoraria(novoCurso.getCargaHoraria());
            return repository.save(curso);
        }).orElseThrow(() -> new IllegalArgumentException("Curso não encontrado."));
    }

    // ✅ Excluir curso
    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Curso não encontrado.");
        }
        repository.deleteById(id);
    }

    // ✅ Buscar por ID (caso queira usar futuramente)
    public Curso buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado."));
    }
}
