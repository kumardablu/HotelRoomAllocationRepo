package com.hotel.room.allocation.HotelRoomAllocationApplication.service.impl;

import com.hotel.room.allocation.HotelRoomAllocationApplication.dto.RoomAllocationRequest;
import com.hotel.room.allocation.HotelRoomAllocationApplication.dto.RoomAllocationResponse;
import com.hotel.room.allocation.HotelRoomAllocationApplication.exception.InvalidRequestException;
import com.hotel.room.allocation.HotelRoomAllocationApplication.service.RoomAllocationService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class RoomAllocationServiceImpl implements RoomAllocationService {

    @Override
    public RoomAllocationResponse getRoomAllocationResponse(RoomAllocationRequest request) {
        if (request == null) {
            throw new InvalidRequestException("Request must not be null");
        }

        if (request.getPremiumRooms() < 0 || request.getEconomyRooms() < 0) {
            throw new InvalidRequestException("Room count cannot be negative");
        }

        if (request.getPotentialGuests() == null || request.getPotentialGuests().isEmpty()) {
            throw new InvalidRequestException("Potential guests list must not be empty");
        }

        // Split guests
        List<BigDecimal> premiumGuests = new ArrayList<>();
        List<BigDecimal> economyGuests = new ArrayList<>();

        for (BigDecimal guest : request.getPotentialGuests()) {
            if (guest.compareTo(BigDecimal.valueOf(100)) >= 0) {
                premiumGuests.add(guest);
            } else {
                economyGuests.add(guest);
            }
        }

        // Sort descending
        premiumGuests.sort(Comparator.reverseOrder());
        economyGuests.sort(Comparator.reverseOrder());

        int premiumRooms = request.getPremiumRooms();
        int economyRooms = request.getEconomyRooms();

        int premiumUsed = 0;
        int economyUsed = 0;

        BigDecimal premiumRevenue = BigDecimal.ZERO;
        BigDecimal economyRevenue = BigDecimal.ZERO;

        // Allocate premium guests
        for (int i = 0; i < Math.min(premiumRooms, premiumGuests.size()); i++) {
            premiumRevenue = premiumRevenue.add(premiumGuests.get(i));
            premiumUsed++;
        }

        // Allocate economy guests
        for (int i = 0; i < Math.min(economyRooms, economyGuests.size()); i++) {
            economyRevenue = economyRevenue.add(economyGuests.get(i));
            economyUsed++;
        }

        // Smart upgrade
        int remainingPremiumRooms = premiumRooms - premiumUsed;
        int remainingEconomyGuests = economyGuests.size() - economyUsed;

        int upgradeCount = Math.min(remainingPremiumRooms, remainingEconomyGuests);

        for (int i = 0; i < upgradeCount; i++) {
            premiumRevenue = premiumRevenue.add(
                    economyGuests.get(economyUsed + i)
            );
            premiumUsed++;
        }

        return new RoomAllocationResponse(
                premiumUsed,
                economyUsed,
                premiumRevenue,
                economyRevenue
        );
    }

}
