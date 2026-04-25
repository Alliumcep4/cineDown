package com.daw.cinemadaw.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.daw.cinemadaw.domain.ticket.Ticket;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    boolean existsByScreeningIdAndSeatId(Long screeningId, Long seatId);
    List<Ticket> findByScreeningId(Long screeningId);
}
