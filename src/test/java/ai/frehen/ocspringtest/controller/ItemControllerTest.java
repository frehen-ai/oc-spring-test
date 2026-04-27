package ai.frehen.ocspringtest.controller;

import java.util.List;
import java.util.UUID;

import ai.frehen.ocspringtest.exception.ResourceNotFoundException;
import ai.frehen.ocspringtest.model.CreateItemRequest;
import ai.frehen.ocspringtest.model.Item;
import ai.frehen.ocspringtest.model.UpdateItemRequest;
import ai.frehen.ocspringtest.service.ItemService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ItemController.class)
class ItemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @MockitoBean
    private ItemService itemService;

    @Test
    void findAll_returnsItems() throws Exception {
        var item = new Item(UUID.randomUUID(), "Test", "Desc");
        when(itemService.findAll()).thenReturn(List.of(item));

        mockMvc.perform(get("/api/items"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].name").value("Test"));
    }

    @Test
    void findById_returnsItem() throws Exception {
        var id = UUID.randomUUID();
        when(itemService.findById(id)).thenReturn(new Item(id, "Test", "Desc"));

        mockMvc.perform(get("/api/items/{id}", id))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Test"));
    }

    @Test
    void findById_notFound() throws Exception {
        var id = UUID.randomUUID();
        when(itemService.findById(id)).thenThrow(new ResourceNotFoundException("Item not found: " + id));

        mockMvc.perform(get("/api/items/{id}", id))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.message").value("Item not found: " + id));
    }

    @Test
    void create_returnsCreated() throws Exception {
        var request = new CreateItemRequest("New", "Desc");
        var item = new Item(UUID.randomUUID(), "New", "Desc");
        when(itemService.create(any())).thenReturn(item);

        mockMvc.perform(post("/api/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.name").value("New"));
    }

    @Test
    void update_returnsUpdated() throws Exception {
        var id = UUID.randomUUID();
        var request = new UpdateItemRequest("Updated", "NewDesc");
        var item = new Item(id, "Updated", "NewDesc");
        when(itemService.update(eq(id), any())).thenReturn(item);

        mockMvc.perform(put("/api/items/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Updated"));
    }

    @Test
    void delete_returnsNoContent() throws Exception {
        var id = UUID.randomUUID();
        doNothing().when(itemService).delete(id);

        mockMvc.perform(delete("/api/items/{id}", id))
            .andExpect(status().isNoContent());
    }

    @Test
    void delete_notFound() throws Exception {
        var id = UUID.randomUUID();
        doThrow(new ResourceNotFoundException("Item not found: " + id)).when(itemService).delete(id);

        mockMvc.perform(delete("/api/items/{id}", id))
            .andExpect(status().isNotFound());
    }
}
