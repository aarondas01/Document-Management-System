package dms.model;

import java.time.LocalDateTime;
import java.util.*;

public class Document {
    private final String documentId;
    private String title;
    private final User author;
    private final List<Version> versionHistory; // Composition: Document owns Versions
    private Set<String> tags;
    private String category;
    private String folderId; // For organization
    private boolean isDeleted; // Soft delete flag
    private LocalDateTime lastAccessed; // Bonus Feature

    public Document(String title, String initialContent, User author, String category, String folderId) {
        this.documentId = UUID.randomUUID().toString();
        this.title = title;
        this.author = author;
        this.tags = new HashSet<>();
        this.category = category;
        this.folderId = folderId;
        this.isDeleted = false;
        this.lastAccessed = LocalDateTime.now();
        this.versionHistory = new ArrayList<>();
        // Create initial version (Version 1)
        this.versionHistory.add(new Version(1, initialContent, author));
    }

    // --- Core Methods ---

    // Get the latest content/version
    public Version getLatestVersion() {
        if (versionHistory.isEmpty()) return null;
        return versionHistory.get(versionHistory.size() - 1);
    }

    // Add a new version (Edit Document)
    public void addVersion(String newContent, User editor) {
        int nextVersionNumber = versionHistory.size() + 1;
        versionHistory.add(new Version(nextVersionNumber, newContent, editor));
    }

    // Retrieve a specific version (null if not found)
    public Version getSpecificVersion(int versionNumber) {
        return versionHistory.stream()
                .filter(v -> v.getVersionNumber() == versionNumber)
                .findFirst()
                .orElse(null);
    }

    // Getter/Setters
    public String getDocumentId() { return documentId; }
    public String getTitle() { return title; }
    public User getAuthor() { return author; }
    public List<Version> getVersionHistory() { return versionHistory; }
    public String getContent() { return getLatestVersion() != null ? getLatestVersion().getContent() : ""; }
    public boolean isDeleted() { return isDeleted; }

    // Setters for soft delete/restore
    public void setDeleted(boolean deleted) { this.isDeleted = deleted; }

    // Setters for metadata
    public void setTitle(String title) { this.title = title; }
    public Set<String> getTags() { return tags; }
    public void addTag(String tag) { this.tags.add(tag); }
    // ... other getters/setters for category, folderId, lastAccessed ...

    public LocalDateTime getLastAccessed() {
        return lastAccessed;
    }

    public void setLastAccessed(LocalDateTime lastAccessed) {
        this.lastAccessed = lastAccessed;
    }
}