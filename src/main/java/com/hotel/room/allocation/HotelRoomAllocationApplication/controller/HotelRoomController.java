package com.hotel.room.allocation.HotelRoomAllocationApplication.controller;

import com.hotel.room.allocation.HotelRoomAllocationApplication.dto.ErrorResponse;
import com.hotel.room.allocation.HotelRoomAllocationApplication.dto.RoomAllocationRequest;
import com.hotel.room.allocation.HotelRoomAllocationApplication.dto.RoomAllocationResponse;
import com.hotel.room.allocation.HotelRoomAllocationApplication.service.RoomAllocationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/hotels")
public class HotelRoomController {

    private final RoomAllocationService roomAllocationService;

    public HotelRoomController(RoomAllocationService roomAllocationService) {
        this.roomAllocationService = roomAllocationService;
    }

    @PostMapping("/occupancy")
    public ResponseEntity<Object> getRoomAllocationResponse(
            @RequestBody RoomAllocationRequest request) {

        try {
            RoomAllocationResponse response =
                    roomAllocationService.getRoomAllocationResponse(request);

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException ex) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(buildErrorResponse(
                            HttpStatus.BAD_REQUEST.value(),
                            ex.getMessage()
                    ));

        } catch (Exception ex) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(buildErrorResponse(
                            HttpStatus.INTERNAL_SERVER_ERROR.value(),
                            "Error while allocating hotel room : "+ex.getMessage()
                    ));
        }
    }

    private ErrorResponse buildErrorResponse(int status, String message) {
        return new ErrorResponse(status, message);
    }
}
