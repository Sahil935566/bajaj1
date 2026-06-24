package com.chitkara.bfhl;

import com.chitkara.bfhl.dto.BfhlRequestDto;
import com.chitkara.bfhl.dto.BfhlResponseDto;
import com.chitkara.bfhl.service.BfhlServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BfhlApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private BfhlServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new BfhlServiceImpl();
    }

    // ── SERVICE UNIT TESTS ───────────────────────────────────────────────────

    @Test
    @DisplayName("Example A: mixed input with letters, numbers and special char")
    void testExampleA_service() {
        BfhlRequestDto req = new BfhlRequestDto();
        req.setData(List.of("a", "1", "334", "4", "R", "$"));

        BfhlResponseDto resp = service.processData(req);

        assertThat(resp.isSuccess()).isTrue();
        assertThat(resp.getOddNumbers()).containsExactly("1");
        assertThat(resp.getEvenNumbers()).containsExactly("334", "4");
        assertThat(resp.getAlphabets()).containsExactly("A", "R");
        assertThat(resp.getSpecialCharacters()).containsExactly("$");
        assertThat(resp.getSum()).isEqualTo("339");
        assertThat(resp.getConcatString()).isEqualTo("Ra");
    }

    @Test
    @DisplayName("Example B: multiple letters, numbers and special characters")
    void testExampleB_service() {
        BfhlRequestDto req = new BfhlRequestDto();
        req.setData(List.of("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));

        BfhlResponseDto resp = service.processData(req);

        assertThat(resp.isSuccess()).isTrue();
        assertThat(resp.getOddNumbers()).containsExactly("5");
        assertThat(resp.getEvenNumbers()).containsExactly("2", "4", "92");
        assertThat(resp.getAlphabets()).containsExactly("A", "Y", "B");
        assertThat(resp.getSpecialCharacters()).containsExactly("&", "-", "*");
        assertThat(resp.getSum()).isEqualTo("103");
        assertThat(resp.getConcatString()).isEqualTo("ByA");
    }

    @Test
    @DisplayName("Example C: only multi-char alphabetic tokens")
    void testExampleC_service() {
        BfhlRequestDto req = new BfhlRequestDto();
        req.setData(List.of("A", "ABCD", "DOE"));

        BfhlResponseDto resp = service.processData(req);

        assertThat(resp.isSuccess()).isTrue();
        assertThat(resp.getOddNumbers()).isEmpty();
        assertThat(resp.getEvenNumbers()).isEmpty();
        assertThat(resp.getAlphabets()).containsExactly("A", "ABCD", "DOE");
        assertThat(resp.getSpecialCharacters()).isEmpty();
        assertThat(resp.getSum()).isEqualTo("0");
        assertThat(resp.getConcatString()).isEqualTo("EoDdCbAa");
    }

    @Test
    @DisplayName("Empty data array returns success with zeroes/empties")
    void testEmptyData_service() {
        BfhlRequestDto req = new BfhlRequestDto();
        req.setData(List.of());

        BfhlResponseDto resp = service.processData(req);

        assertThat(resp.isSuccess()).isTrue();
        assertThat(resp.getSum()).isEqualTo("0");
        assertThat(resp.getConcatString()).isEmpty();
    }

    // ── CONTROLLER INTEGRATION TESTS ────────────────────────────────────────

    @Test
    @DisplayName("POST /bfhl returns 200 for valid request")
    void testPostBfhl_returns200() throws Exception {
        String body = """
                { "data": ["a", "1", "334", "4", "R", "$"] }
                """;

        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.odd_numbers[0]").value("1"))
                .andExpect(jsonPath("$.even_numbers").isArray())
                .andExpect(jsonPath("$.sum").value("339"))
                .andExpect(jsonPath("$.concat_string").value("Ra"));
    }

    @Test
    @DisplayName("POST /bfhl returns 400 when data field is missing")
    void testPostBfhl_missingData_returns400() throws Exception {
        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.is_success").value(false));
    }

    @Test
    @DisplayName("POST /bfhl returns 400 for malformed JSON")
    void testPostBfhl_malformedJson_returns400() throws Exception {
        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("not-valid-json"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.is_success").value(false));
    }
}
