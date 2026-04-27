package ai.frehen.ocspringtest.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import ai.frehen.ocspringtest.exception.ResourceNotFoundException;
import ai.frehen.ocspringtest.model.CreateItemRequest;
import ai.frehen.ocspringtest.model.Item;
import ai.frehen.ocspringtest.model.UpdateItemRequest;
import org.springframework.stereotype.Service;

@Service
public class ItemService {

    private final Map<UUID, Item> items = new ConcurrentHashMap<>();

    public List<Item> findAll() {
        return new ArrayList<>(items.values());
    }

    public Item findById(UUID id) {
        var item = items.get(id);
        if (item == null) {
            throw new ResourceNotFoundException("Item not found: " + id);
        }
        return item;
    }

    public Item create(CreateItemRequest request) {
        if (request.name() == null || request.name().isBlank()) {
            throw new IllegalArgumentException("Item name is required");
        }
        var item = new Item(UUID.randomUUID(), request.name(), request.description());
        items.put(item.id(), item);
        return item;
    }

    public Item update(UUID id, UpdateItemRequest request) {
        var existing = findById(id);
        var updated = new Item(
            existing.id(),
            request.name() != null ? request.name() : existing.name(),
            request.description() != null ? request.description() : existing.description()
        );
        items.put(id, updated);
        return updated;
    }

    public void delete(UUID id) {
        if (items.remove(id) == null) {
            throw new ResourceNotFoundException("Item not found: " + id);
        }
    }
}
