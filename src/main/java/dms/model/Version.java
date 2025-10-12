package dms.model;

import java.time.LocalDateTime;

public class Version {
    private final int versionNumber;
    private final String content;
    private final LocalDateTime timestamp;
    private final User editor;

    public Version(int versionNumber, String content, User editor) {
        this.versionNumber = versionNumber;
        this.content = content;
        this.timestamp = LocalDateTime.now();
        this.editor = editor;
    }

    // Getters
    public int getVersionNumber() { return versionNumber; }
    public String getContent() { return content; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public User getEditor() { return editor; }
}