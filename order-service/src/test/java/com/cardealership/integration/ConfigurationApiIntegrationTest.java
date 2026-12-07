package com.cardealership.integration;

import org.junit.jupiter.api.Test;

import java.util.UUID;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.JwtRequestPostProcessor;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ConfigurationApiIntegrationTest extends AbstractPostgresIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnOptions() throws Exception {
        mockMvc.perform(get("/db/options").with(jwtWithRole("USER")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(4)))
                .andExpect(jsonPath("$[0].componentType", notNullValue()));
    }

    @Test
    void shouldReturnConfigurations() throws Exception {
        mockMvc.perform(get("/db/configurations").with(jwtWithRole("USER")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void shouldFilterConfigurationsByBrand() throws Exception {
        mockMvc.perform(get("/db/configurations").with(jwtWithRole("USER")).param("brand", "BMW"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].brand", is("BMW")));
    }

    @Test
    void shouldFilterConfigurationsByComponentName() throws Exception {
        mockMvc.perform(get("/db/configurations").with(jwtWithRole("USER")).param("componentName", "Automatic 8AT"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    private JwtRequestPostProcessor jwtWithRole(String role) {
        return jwt()
                .jwt(token -> token
                        .subject(UUID.randomUUID().toString())
                        .claim("preferred_username", role.toLowerCase()))
                .authorities(new SimpleGrantedAuthority("ROLE_" + role));
    }
}