package EcommerceSystemDesign.User;

// Moved to its own public file. It used to be package-private inside PartyRole.java,
// so code outside the User package could not call new PartyRole(...).
public enum PartyRoleType {
    APPLICATION_USER,
    WEB_USER
}
