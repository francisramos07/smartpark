package com.smartpark.exam.franciscoramos.controller;

import com.smartpark.exam.franciscoramos.common.exception.NotFoundException;
import com.smartpark.exam.franciscoramos.dao.entity.ParkingLot;
import com.smartpark.exam.franciscoramos.service.api.ISmartParkService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SmartParkController.class)
class SmartParkControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ISmartParkService service;

    @Test
    void createLot_valid_returns201() throws Exception {
        ParkingLot lot = new ParkingLot();
        lot.setId("lot-1");
        lot.setLocation("Mall");
        lot.setCapacity(10);
        lot.setOccupied(0);
        when(service.createLot(any())).thenReturn(lot);

        mockMvc.perform(post("/api/lots")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"location\":\"Mall\",\"capacity\":10}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.lotId").value("lot-1"))
                .andExpect(jsonPath("$.data.occupied").value(0));
    }

    @Test
    void createLot_missingFields_returns400() throws Exception {
        mockMvc.perform(post("/api/lots")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.data.location").value("is required"))
                .andExpect(jsonPath("$.data.capacity").value("is required"));
        verify(service, never()).createLot(any());
    }

    @Test
    void registerVehicle_invalidOwnerName_returns400() throws Exception {
        mockMvc.perform(post("/api/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"plateNo\":\"ABC-1234\",\"type\":\"CAR\",\"ownerName\":\"Juan 123\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.data.ownerName").value("must contain only letters and spaces"));
    }

    @Test
    void registerVehicle_unknownType_returns400() throws Exception {
        mockMvc.perform(post("/api/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"plateNo\":\"ABC-1234\",\"type\":\"BUS\",\"ownerName\":\"Juan\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    void getLot_unknownId_returns404() throws Exception {
        when(service.getLot("missing")).thenThrow(new NotFoundException("Lot Not Found: missing"));

        mockMvc.perform(get("/api/lots/missing"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("Lot Not Found: missing"))
                .andExpect(jsonPath("$.trace").doesNotExist());
    }
}
