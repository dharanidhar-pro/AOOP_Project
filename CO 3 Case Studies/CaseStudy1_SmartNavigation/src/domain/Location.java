package case1.domain;

public record Location(String name) {
    public Location {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Location name is required");
    }
}