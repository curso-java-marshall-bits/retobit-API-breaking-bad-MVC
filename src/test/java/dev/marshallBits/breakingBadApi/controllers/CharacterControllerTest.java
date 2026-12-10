package dev.marshallBits.breakingBadApi.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.marshallBits.breakingBadApi.dto.CreateCharacterDTO;
import dev.marshallBits.breakingBadApi.models.CharacterStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Order;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CharacterControllerTest {
    // MockMVC (Modelo Vista Controlador)
    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    @Order(1)
    @DisplayName("GET: Recibimos 10 characters en api/characters")
    void getAllCharacters() throws Exception {
       mockMvc.perform(get("/api/characters"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(10));
    }

    @Test
    @Order(2)
    @DisplayName("POST: un nuevo character funciona correctamente en api/characters")
    void postNewCharacter() throws Exception{
        CreateCharacterDTO saul = CreateCharacterDTO
                .builder()
                .name("Saul Goodman")
                .occupation("Lawyer")
                .status(CharacterStatus.ALIVE)
                .build();

        mockMvc.perform(post("/api/characters")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(saul))
        )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Saul Goodman"))
                .andExpect(jsonPath("$.occupation").value("Lawyer"));
    }

    @Test
    @Order(3)
    @DisplayName("Recibe un Character a través de ID")
    void getCharacterById() throws Exception {
        Long characterId = 2L;

        mockMvc.perform(get("/api/characters/{characterId}",characterId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Jesse Pinkman"))
                .andExpect(jsonPath("$.occupation").value("Ex-estudiante"))
                .andExpect(jsonPath("$.status").value("ALIVE"));
    }

    @Test
    @Order(4)
    @DisplayName("PATCH: Modifica el status de un Character a través de ID")
    void patchCharacterById() throws Exception {
        Long characterId = 4L;

        mockMvc.perform(patch("/api/characters/{characterId}/status",characterId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("DEAD"));
    }

    @Test
    @Order(5)
    @DisplayName("PUT: actualiza correctamente un Character por su id")
    void putCharacterById()throws Exception{
        Long characterId = 3L;
        CreateCharacterDTO skyler = CreateCharacterDTO
                .builder()
                .name("Sky Blanco")
                .occupation("Contadora")
                .status(CharacterStatus.ALIVE)
                .imageUrl("https://example.com/walter-white.jpg")
                .build();

        mockMvc.perform(put("/api/characters/{characterId}",characterId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(skyler))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Sky Blanco"))
                .andExpect(jsonPath("$.occupation").value("Contadora"))
                .andExpect(jsonPath("$.status").value("ALIVE"))
                .andExpect(jsonPath("$.imageUrl").value("https://example.com/walter-white.jpg"));

    }

}
