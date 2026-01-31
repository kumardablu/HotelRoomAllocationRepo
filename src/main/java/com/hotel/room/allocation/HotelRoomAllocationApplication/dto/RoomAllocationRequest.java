package com.hotel.room.allocation.HotelRoomAllocationApplication.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RoomAllocationRequest {

    private int premiumRooms;
    private int economyRooms;
    private List<BigDecimal> potentialGuests;

}
