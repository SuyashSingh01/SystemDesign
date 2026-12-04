package EcommerceSystemDesign.User;

// An enum instead of a String: "ACTVE" (typo) becomes a compile error, not a runtime bug.
public enum PartyStatus {
    ACTIVE,
    INACTIVE,
    BLOCKED
}
