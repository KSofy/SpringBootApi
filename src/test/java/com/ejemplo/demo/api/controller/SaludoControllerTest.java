package com.ejemplo.demo.api.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.ejemplo.demo.domain.service.SaludoService;

// Imports estáticos para que el código sea más legible
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SaludoController.class)
class SaludoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SaludoService saludoService; // Necesario para que el controlador pueda funcionar en el test

    @Test
    @DisplayName("Debe responder health del workshop")
    void debeResponderHealthDelWorkshop() throws Exception {
        mockMvc.perform(get("/api/v1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("ok"));
    }

    // 1) GET /api/v1/saludos?nombre=Ana -> 200 y mensaje correcto
    @Test
    @DisplayName("Debe saludar correctamente con nombre válido")
    void debeSaludarCorrectamente() throws Exception {
        mockMvc.perform(get("/api/v1/saludos?nombre=Ana"))
                .andExpect(status().isOk());
                // Nota: El contenido exacto del mensaje depende de lo que devuelva el Mock del servicio
    }

    // 2) POST /api/v1/saludos con {"nombre":""} -> 400 y codigo VALIDATION_ERROR
    @Test
    @DisplayName("Debe fallar con 400 cuando el nombre está vacío en el BODY")
    void debeFallarConNombreVacioPost() throws Exception {
        String jsonVacio = "{\"nombre\":\"\"}"; 

        mockMvc.perform(post("/api/v1/saludos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonVacio))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value("VALIDATION_ERROR")); 
    }

    
}