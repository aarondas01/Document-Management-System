package dms.storage;

import dms.model.Document;
import dms.model.Folder;
import dms.model.User;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryStorage {
    // Singleton Instance
    private static final InMemoryStorage INSTANCE = new InMemoryStorage();

    // In-memory "tables"
    private final Map<String, Document> documents;
    private final Map<String, User> users;
    private final Map<String, Folder> folders;

    private InMemoryStorage() {
        this.documents = new ConcurrentHashMap<>();
        this.users = new ConcurrentHashMap<>();
        this.folders = new ConcurrentHashMap<>();
    }

    public static InMemoryStorage getInstance() {
        return INSTANCE;
    }

    // --- Document Operations ---
    public void saveDocument(Document document) {
        documents.put(document.getDocumentId(), document);
    }

    public Document getDocument(String id) {
        return documents.get(id);
    }

    public Collection<Document> getAllDocuments() {
        return documents.values();
    }

    // --- User Operations ---
    public void saveUser(User user) {
        users.put(user.getUserId(), user);
    }

    public User getUser(String id) {
        return users.get(id);
    }

    // --- Folder Operations ---
    public void saveFolder(Folder folder) {
        folders.put(folder.getFolderId(), folder);
    }

    public Folder getFolder(String id) {
        return folders.get(id);
    }
}