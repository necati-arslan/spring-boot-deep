package com.example.testapp;

import com.example.testapp.controller.EchoController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = EchoController.class)
class EchoControllerMvcTest {

    @Autowired
    MockMvc mvc;

    @Test
    void should_echo_query_param() throws Exception {
        mvc.perform(get("/echo").param("q", "hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("hello"));
    }
}
