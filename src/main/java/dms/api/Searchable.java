package dms.api;

import dms.model.Document;
import dms.model.User;
import java.util.List;

public interface Searchable {
    List<Document> search(String query, User user);
}