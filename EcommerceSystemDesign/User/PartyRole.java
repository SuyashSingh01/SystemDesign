package EcommerceSystemDesign.User;

public class PartyRole {

    private final PartyRoleType role;

    public PartyRole(PartyRoleType role) {
        this.role = role;
    }

    public PartyRoleType getPartyRole() {
        return role;
    }
}
