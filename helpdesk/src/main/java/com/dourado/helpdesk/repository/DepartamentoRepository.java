package com.helpdesk.repository;

import com.helpdesk.model.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DepartamentoRepository extends JpaRepository<Departamento, UUID> {
    List<Departamento> findByEmpresaId(UUID empresaId);
}
