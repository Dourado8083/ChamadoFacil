package com.helpdesk.repository;

import com.helpdesk.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CategoriaRepository extends JpaRepository<Categoria, UUID> {
    List<Categoria> findByEmpresaId(UUID empresaId);
}
