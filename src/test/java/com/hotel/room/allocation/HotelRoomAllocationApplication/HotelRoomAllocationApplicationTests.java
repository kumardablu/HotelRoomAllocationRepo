package com.hotel.room.allocation.HotelRoomAllocationApplication;

import com.hotel.room.allocation.HotelRoomAllocationApplication.controller.HotelRoomController;
import com.hotel.room.allocation.HotelRoomAllocationApplication.dto.RoomAllocationRequest;
import com.hotel.room.allocation.HotelRoomAllocationApplication.dto.RoomAllocationResponse;
import com.hotel.room.allocation.HotelRoomAllocationApplication.service.RoomAllocationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class HotelRoomControllerTest {

    private RoomAllocationService roomAllocationService;
    private HotelRoomController controller;

    @BeforeEach
    void setUp() {
        roomAllocationService = mock(RoomAllocationService.class);
        controller = new HotelRoomController(roomAllocationService);
    }

    @Test
    void shouldReturnOkResponse_whenRequestIsValid() {

        RoomAllocationRequest request = new RoomAllocationRequest(
                7,
                5,
                List.of(
                        new BigDecimal("23"),
                        new BigDecimal("45"),
                        new BigDecimal("155"),
                        new BigDecimal("374"),
                        new BigDecimal("22"),
                        new BigDecimal("99.99"),
                        new BigDecimal("100"),
                        new BigDecimal("101"),
                        new BigDecimal("115"),
                        new BigDecimal("209")
                )
        );

        RoomAllocationResponse serviceResponse = new RoomAllocationResponse(
                6,
                4,
                new BigDecimal("1054"),
                new BigDecimal("189.99")
        );

        when(roomAllocationService.getRoomAllocationResponse(request))
                .thenReturn(serviceResponse);

        ResponseEntity<Object> response =
                controller.getRoomAllocationResponse(request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody() instanceof RoomAllocationResponse);

        RoomAllocationResponse body =
                (RoomAllocationResponse) response.getBody();

        assertEquals(6, body.getUsagePremium());
    }
}
