package ai.frehen.ocspringtest.model;

import java.util.UUID;

public record Item(
    UUID id,
    String name,
    String description
) {
    public Item withName(String name) {
        return new Item(this.id, name, this.description);
    }

    public Item withDescription(String description) {
        return new Item(this.id, this.name, description);
    }
}
