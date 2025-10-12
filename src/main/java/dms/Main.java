package dms;

import dms.model.Document;
import dms.model.Folder;
import dms.model.User;
import dms.model.Version;
import dms.service.DocumentManager;
import dms.service.SearchService;
import dms.storage.InMemoryStorage;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Document Management System Demo ---");

        // Dependencies
        InMemoryStorage storage = InMemoryStorage.getInstance();
        DocumentManager manager = new DocumentManager();
        SearchService searchService = new SearchService();

        // 1. Setup Users and Folders
        User userA = new User("User A", "EDITOR");
        User userB = new User("User B", "VIEWER");
        Folder designs = new Folder("Project Designs");

        storage.saveUser(userA);
        storage.saveUser(userB);
        storage.saveFolder(designs);

        System.out.println("\nSetup Complete. User A: " + userA.getUsername() + ", Folder: " + designs.getName());

        // --- Sample Use Case ---

        // 1. User A creates a document titled "Design Notes".
        System.out.println("\n1. User A creates document 'Design Notes'.");
        String initialContent = "V1: Initial draft for the system architecture.";
        Document doc1 = manager.createDocument("Design Notes", initialContent, userA, "Architecture", designs.getFolderId());
        doc1.addTag("architecture");
        doc1.addTag("design");

        System.out.println("   -> Document ID: " + doc1.getDocumentId() + ", Current Content: " + doc1.getContent());

        // 2. A edits the document 3 times -> 3 versions are saved.
        System.out.println("\n2. User A edits the document (V2, V3, V4).");
        manager.editDocument(doc1.getDocumentId(), "V2: Added details on in-memory storage.", userA);
        manager.editDocument(doc1.getDocumentId(), "V3: Defined the Searchable interface for OCP.", userA);
        manager.editDocument(doc1.getDocumentId(), "V4: Final review and cleanup.", userA);

        System.out.println("   -> Total versions: " + doc1.getVersionHistory().size() + ", Latest Content: " + doc1.getContent());

        // 3. A retrieves version 2 to compare changes.
        System.out.println("\n3. User A retrieves version 2.");
        Version v2 = manager.retrieveVersion(doc1.getDocumentId(), 2, userA);
        if (v2 != null) {
            System.out.println("   -> Retrieved Version 2 Content: " + v2.getContent());
        }

        // 4. A deletes the document -> marked as soft deleted.
        System.out.println("\n4. User A soft deletes the document.");
        boolean deleted = manager.deleteDocument(doc1.getDocumentId(), userA);
        System.out.println("   -> Document isDeleted flag: " + doc1.isDeleted() + " (Success: " + deleted + ")");

        // 5. A restores the document from trash.
        System.out.println("\n5. User A restores the document.");
        boolean restored = manager.restoreDocument(doc1.getDocumentId(), userA);
        System.out.println("   -> Document isDeleted flag: " + doc1.isDeleted() + " (Success: " + restored + ")");

        // 6. User B searches for "Design" and sees the restored document.
        System.out.println("\n6. User B searches for 'Design'.");
        List<Document> searchResults = searchService.search("Design", userB);

        System.out.println("   -> Search results for 'Design': " + searchResults.size() + " document(s).");
        for (Document doc : searchResults) {
            System.out.println("      - Found: '" + doc.getTitle() + "' (Latest Content: " + doc.getContent().substring(0, Math.min(doc.getContent().length(), 40)) + "...)");
            System.out.println("      - Last Accessed: " + doc.getLastAccessed()); // Use the public getter!
        }

        // --- Access Control Demo ---
        System.out.println("\n--- Access Control Demo ---");
        // User B (VIEWER) tries to edit
        manager.editDocument(doc1.getDocumentId(), "User B's attempt to edit.", userB);
    }
}