package com.helpdesk.repository;

import com.helpdesk.model.Chamado;
import com.helpdesk.model.enums.StatusChamado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface ChamadoRepository extends JpaRepository<Chamado, UUID> {

    List<Chamado> findByEmpresaId(UUID empresaId);

    List<Chamado> findByEmpresaIdAndStatus(UUID empresaId, StatusChamado status);

    List<Chamado> findByAbertoPorId(UUID usuarioId);

    List<Chamado> findByAtendenteId(UUID atendenteId);

    @Query("SELECT COUNT(c) FROM Chamado c WHERE c.empresa.id = :empresaId AND c.status = :status")
    long countByEmpresaIdAndStatus(UUID empresaId, StatusChamado status);
}
