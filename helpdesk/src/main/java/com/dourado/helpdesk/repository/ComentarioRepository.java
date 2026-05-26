package com.helpdesk.repository;

import com.helpdesk.model.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ComentarioRepository extends JpaRepository<Comentario, UUID> {
    List<Comentario> findByChamadoId(UUID chamadoId);
    List<Comentario> findByChamadoIdAndInterno(UUID chamadoId, boolean interno);
}
