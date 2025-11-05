package com.example.project_reactnative.service;

import com.example.project_reactnative.model.entity.Room;
import com.example.project_reactnative.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomServiceImp implements RoomService {
    @Autowired
    private RoomRepository roomRepository;

    @Override
    public List<Room> getRoomsByTitle(String title) {
        return roomRepository.findRoomsByTitleContainingIgnoreCase(title);
    }
}
