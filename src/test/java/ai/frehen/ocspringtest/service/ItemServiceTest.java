package ai.frehen.ocspringtest.service;

import java.util.UUID;

import ai.frehen.ocspringtest.exception.ResourceNotFoundException;
import ai.frehen.ocspringtest.model.CreateItemRequest;
import ai.frehen.ocspringtest.model.UpdateItemRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ItemServiceTest {

    private ItemService service;

    @BeforeEach
    void setUp() {
        service = new ItemService();
    }

    @Test
    void findAll_empty() {
        assertThat(service.findAll()).isEmpty();
    }

    @Test
    void create_and_findAll() {
        var item = service.create(new CreateItemRequest("Test", "Description"));
        assertThat(item.id()).isNotNull();
        assertThat(item.name()).isEqualTo("Test");
        assertThat(service.findAll()).hasSize(1);
    }

    @Test
    void create_blankName_throws() {
        assertThatThrownBy(() -> service.create(new CreateItemRequest("", "desc")))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void findById_notFound_throws() {
        assertThatThrownBy(() -> service.findById(UUID.randomUUID()))
            .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void update_success() {
        var item = service.create(new CreateItemRequest("Original", "Desc"));
        var updated = service.update(item.id(), new UpdateItemRequest("Updated", null));
        assertThat(updated.name()).isEqualTo("Updated");
        assertThat(updated.description()).isEqualTo("Desc");
    }

    @Test
    void delete_success() {
        var item = service.create(new CreateItemRequest("ToDelete", "Desc"));
        service.delete(item.id());
        assertThat(service.findAll()).isEmpty();
    }

    @Test
    void delete_notFound_throws() {
        assertThatThrownBy(() -> service.delete(UUID.randomUUID()))
            .isInstanceOf(ResourceNotFoundException.class);
    }
}
