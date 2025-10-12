package dms.service;

import dms.model.Document;
import dms.model.User;
public class AccessControlService {

    // Simple role-based check
    public boolean canEdit(User user, Document document) {
        // Only the document author or an ADMIN can edit
        return user.getRole().equals("ADMIN") || user.getUserId().equals(document.getAuthor().getUserId());
    }

    public boolean canView(User user, Document document) {
        // For simplicity, everyone can view, except if they're explicitly blocked
        // (A more complex system would check permissions maps)
        return true;
    }
}