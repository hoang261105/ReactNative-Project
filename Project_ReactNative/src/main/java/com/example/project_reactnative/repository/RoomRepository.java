package com.example.project_reactnative.repository;

import com.example.project_reactnative.model.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findRoomsByTitleContainingIgnoreCase(String roomName);
}
