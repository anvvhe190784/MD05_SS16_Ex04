package com.example.ss16ex04;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(OutputCaptureExtension.class)
class CustomFieldsJsonLoggingTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldIncludeCustomAppNameAndEnvFieldsOnEveryJsonLogLine(CapturedOutput output) throws Exception {
        mockMvc.perform(get("/api/orders/test"))
                .andExpect(status().isOk());

        String[] lines = output.getOut().split("\\R");
        List<JsonNode> jsonLogs = new ArrayList<>();
        for (String line : lines) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                JsonNode node = objectMapper.readTree(trimmed);
                assertThat(node.isObject()).isTrue();
                assertThat(node.path("app_name").asText()).isEqualTo("order-service");
                assertThat(node.path("env").asText()).isEqualTo("production");
                jsonLogs.add(node);
            }
        }

        assertThat(jsonLogs).isNotEmpty();
        boolean hasOrderMessage = jsonLogs.stream().anyMatch(node ->
                node.path("message").asText().contains("Order created successfully"));
        assertThat(hasOrderMessage).isTrue();
    }
}
