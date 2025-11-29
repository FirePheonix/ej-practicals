package com.firepheonix.ej.employeemgmt;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Base64;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class EmployeeManagementApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void helloEndpointReturnsMessage() throws Exception {
        mockMvc.perform(get("/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Employee Management API is running."));
    }

    @Test
    void invalidEmployeeDataReturnsBadRequest() throws Exception {
        String credentials = Base64.getEncoder()
                .encodeToString("hr_admin:hr2024".getBytes());

        mockMvc.perform(post("/employees")
                        .header("Authorization", "Basic " + credentials)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"fullName\":\"\",\"workEmail\":\"bad\",\"jobTitle\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fullName")
                        .value("Employee full name is required"))
                .andExpect(jsonPath("$.workEmail")
                        .value("Please provide a valid work email address"));
    }
}