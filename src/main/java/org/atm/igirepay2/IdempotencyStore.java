package Lab1.service;

import java.util.HashSet;
import java.util.Set;

public class IdempotencyStore {
    private Set<String> processed = new HashSet<>();

    public boolean isDuplicate(String refId) {
        return processed.contains(refId);
    }

    public void markProcessed(String refId) {
        processed.add(refId);
        System.out.println("Stored: " + refId);
    }

    public void showAll() {
        System.out.println("\nProcessed IDs: " + processed);
    }
}
