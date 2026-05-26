package com.helpdesk.repository;

import com.helpdesk.model.HistoricoStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface HistoricoStatusRepository extends JpaRepository<HistoricoStatus, UUID> {
    List<HistoricoStatus> findByChamadoIdOrderByAlteradoEmAsc(UUID chamadoId);
}
