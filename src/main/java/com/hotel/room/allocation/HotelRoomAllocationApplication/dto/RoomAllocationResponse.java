package com.hotel.room.allocation.HotelRoomAllocationApplication.dto;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RoomAllocationResponse {
    private Integer usagePremium;
    private Integer usageEconomy;
    private BigDecimal revenuePremium;
    private BigDecimal revenueEconomy;
}
