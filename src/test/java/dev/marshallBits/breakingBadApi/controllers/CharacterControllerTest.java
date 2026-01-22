package dev.marshallBits.breakingBadApi.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.marshallBits.breakingBadApi.dto.CreateCharacterDTO;
import dev.marshallBits.breakingBadApi.models.CharacterStatus;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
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
    @DisplayName("GET: Recibimos 10 characters en api/caracters")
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
    @DisplayName("GET: Obtener un character a traves de su id")
    void getCharacterById() throws Exception {

        mockMvc.perform(get("/api/characters/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Walter White"))
                .andExpect(jsonPath("$.occupation").value("Profesor de Química"));
    }

    @Test
    @Order(4)
    @DisplayName("PATCH: Actualizar status del personajes a traves de su id")
    void updateCharacterStatusById() throws Exception {

        mockMvc.perform(patch("/api/characters/1/status"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Walter White"))
                .andExpect(jsonPath("$.status").value(CharacterStatus.DEAD.toString()));
    }

    @Test
    @Order(5)
    @DisplayName("PUT: actualizar un personaje funciona a traves de su ide")
    void updateCharacter() throws Exception {
        CreateCharacterDTO newWalter = CreateCharacterDTO
                .builder()
                .name("Walter White")
                .occupation("Criminal")
                .status(CharacterStatus.DEAD)
                .build();

        mockMvc.perform(put("/api/characters/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newWalter))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Walter White"))
                .andExpect(jsonPath("$.occupation").value("Criminal"))
                .andExpect(jsonPath("$.status").value(CharacterStatus.DEAD.toString()));


    }
}
