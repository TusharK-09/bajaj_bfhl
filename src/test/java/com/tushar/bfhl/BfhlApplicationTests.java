package com.tushar.bfhl;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BfhlApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    // Example A from PDF
    @Test
    void testExampleA() throws Exception {
        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"data\":[\"a\",\"1\",\"334\",\"4\",\"R\",\"$\"]}"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.is_success").value(true))
            .andExpect(jsonPath("$.odd_numbers[0]").value("1"))
            .andExpect(jsonPath("$.even_numbers[0]").value("334"))
            .andExpect(jsonPath("$.even_numbers[1]").value("4"))
            .andExpect(jsonPath("$.alphabets[0]").value("A"))
            .andExpect(jsonPath("$.alphabets[1]").value("R"))
            .andExpect(jsonPath("$.special_characters[0]").value("$"))
            .andExpect(jsonPath("$.sum").value("339"))
            .andExpect(jsonPath("$.concat_string").value("Ra"));
    }

    // Example B from PDF
    @Test
    void testExampleB() throws Exception {
        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"data\":[\"2\",\"a\",\"y\",\"4\",\"&\",\"-\",\"*\",\"5\",\"92\",\"b\"]}"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.is_success").value(true))
            .andExpect(jsonPath("$.odd_numbers[0]").value("5"))
            .andExpect(jsonPath("$.even_numbers[0]").value("2"))
            .andExpect(jsonPath("$.sum").value("103"))
            .andExpect(jsonPath("$.concat_string").value("ByA"));
    }

    // Example C from PDF
    @Test
    void testExampleC() throws Exception {
        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"data\":[\"A\",\"ABCD\",\"DOE\"]}"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.is_success").value(true))
            .andExpect(jsonPath("$.sum").value("0"))
            .andExpect(jsonPath("$.concat_string").value("EoDdCbAa"));
    }

    // Empty array
    @Test
    void testEmptyArray() throws Exception {
        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"data\":[]}"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.is_success").value(true))
            .andExpect(jsonPath("$.sum").value("0"))
            .andExpect(jsonPath("$.concat_string").value(""));
    }

    // GET health check
    @Test
    void testHealthCheck() throws Exception {
        mockMvc.perform(get("/bfhl"))
            .andExpect(status().isOk());
    }
}
