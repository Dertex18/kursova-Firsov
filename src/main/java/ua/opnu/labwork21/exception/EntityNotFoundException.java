package main.java.ua.opnu.labwork21.exception;

public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String entityName, Long id) {
        super(entityName + " з id " + id + " не знайдено");
    }
}
