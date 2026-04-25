package com.daw.cinemadaw.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.daw.cinemadaw.domain.cinema.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {
}