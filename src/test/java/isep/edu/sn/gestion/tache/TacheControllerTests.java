package isep.edu.sn.gestion.tache;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import java.util.Collections;

import isep.edu.sn.gestion.tache.controller.TacheController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.test.web.servlet.MockMvc;

import isep.edu.sn.gestion.tache.service.TacheService;

@WebMvcTest(TacheController.class)
public class TacheControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TacheService taskService;

    @Test
    public void testGetTasks() throws Exception {
        when(taskService.getAllTaches()).thenReturn(Collections.emptyList());
        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }
}

