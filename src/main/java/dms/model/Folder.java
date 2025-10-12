package dms.model;

import java.util.UUID;

public class Folder {
    private final String folderId;
    private final String name;

    public Folder(String name) {
        this.folderId = UUID.randomUUID().toString();
        this.name = name;
    }

    // Getters
    public String getFolderId() { return folderId; }
    public String getName() { return name; }
}