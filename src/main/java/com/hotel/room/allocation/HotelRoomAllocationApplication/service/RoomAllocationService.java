package com.hotel.room.allocation.HotelRoomAllocationApplication.service;

import com.hotel.room.allocation.HotelRoomAllocationApplication.dto.RoomAllocationRequest;
import com.hotel.room.allocation.HotelRoomAllocationApplication.dto.RoomAllocationResponse;

public interface RoomAllocationService {
    public RoomAllocationResponse getRoomAllocationResponse(RoomAllocationRequest roomAllocationRequest);
}
