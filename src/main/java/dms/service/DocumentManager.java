package dms.service;

import dms.model.Document;
import dms.model.User;
import dms.model.Version;
import dms.storage.InMemoryStorage;
import java.time.LocalDateTime;

public class DocumentManager {

    private final InMemoryStorage storage = InMemoryStorage.getInstance();
    private final AccessControlService acs = new AccessControlService();

    // 1. Create Document
    public Document createDocument(String title, String content, User author, String category, String folderId) {
        Document doc = new Document(title, content, author, category, folderId);
        storage.saveDocument(doc);
        return doc;
    }

    // 2. Edit Document (creates a new version)
    public boolean editDocument(String documentId, String newContent, User editor) {
        Document doc = storage.getDocument(documentId);
        if (doc == null || doc.isDeleted()) {
            System.out.println("Error: Document not found or is deleted.");
            return false;
        }

        if (!acs.canEdit(editor, doc)) {
            System.out.println("Error: User " + editor.getUsername() + " does not have permission to edit.");
            return false;
        }

        doc.addVersion(newContent, editor); // Creates a new version automatically
        return true;
    }

    // 3. Retrieve Document (latest or specific version)
    public Version retrieveVersion(String documentId, int versionNumber, User user) {
        Document doc = storage.getDocument(documentId);

        if (doc == null || doc.isDeleted() || !acs.canView(user, doc)) {
            return null; // Access denied or not found
        }

        if (versionNumber <= 0) {
            // Retrieve latest version
            doc.setLastAccessed(LocalDateTime.now()); // Bonus feature
            return doc.getLatestVersion();
        } else {
            // Retrieve specific version
            return doc.getSpecificVersion(versionNumber);
        }
    }

    // 4. Delete Document (Soft Delete)
    public boolean deleteDocument(String documentId, User user) {
        Document doc = storage.getDocument(documentId);
        if (doc == null || doc.isDeleted()) return false;

        if (acs.canEdit(user, doc)) { // Using edit permission for deletion simplicity
            doc.setDeleted(true);
            return true;
        }
        return false;
    }

    // 4. Restore Document
    public boolean restoreDocument(String documentId, User user) {
        Document doc = storage.getDocument(documentId);
        if (doc == null || !doc.isDeleted()) return false;

        if (acs.canEdit(user, doc)) {
            doc.setDeleted(false);
            return true;
        }
        return false;
    }

    // --- Other methods (e.g., metadata update, folder management) would go here ---
}