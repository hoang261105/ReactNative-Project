package com.example.project_reactnative.service;

import com.example.project_reactnative.model.entity.Room;

import java.util.List;

public interface RoomService {
    List<Room> getRoomsByTitle(String title);
}
