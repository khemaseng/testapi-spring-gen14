package co.istad.testapigen14;

public record ProductRequest(
        String name,
        String description,
        Double price,
        Integer quantity
) {
}