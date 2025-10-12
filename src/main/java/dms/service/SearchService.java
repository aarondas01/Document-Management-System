package dms.service;

import dms.api.Searchable;
import dms.model.Document;
import dms.model.User;
import dms.storage.InMemoryStorage;
import java.util.List;
import java.util.stream.Collectors;

public class SearchService implements Searchable {

    private final InMemoryStorage storage = InMemoryStorage.getInstance();
    private final AccessControlService acs = new AccessControlService();

    @Override
    public List<Document> search(String query, User user) {
        String lowerQuery = query.toLowerCase();

        // 1. Filter out soft-deleted documents
        // 2. Filter by Access Control
        // 3. Search logic (case-insensitive title, tags, and content keywords)
        return storage.getAllDocuments().stream()
                .filter(doc -> !doc.isDeleted()) // Non-deleted only
                .filter(doc -> acs.canView(user, doc)) // Access check
                .filter(doc ->
                        doc.getTitle().toLowerCase().contains(lowerQuery) || // by title
                                doc.getContent().toLowerCase().contains(lowerQuery) || // by content
                                doc.getAuthor().getUsername().toLowerCase().contains(lowerQuery) || // by author
                                doc.getTags().stream().anyMatch(tag -> tag.toLowerCase().contains(lowerQuery)) // by tags
                )
                .collect(Collectors.toList());
    }
}