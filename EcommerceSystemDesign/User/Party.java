package EcommerceSystemDesign.User;

import EcommerceSystemDesign.Security.PermissionType;

import java.util.Objects;

public class Party {
    private final PartyType type;
    private final PermissionType permission;
    private final String partyName;
    private PartyStatus status;

    // Was package-private, so no code outside the User package could create a Party.
    public Party(PartyType type, PermissionType permission, String partyName) {
        this.type = Objects.requireNonNull(type, "type");
        this.permission = permission;
        this.partyName = Objects.requireNonNull(partyName, "partyName");
        this.status = PartyStatus.ACTIVE;
    }

    public String getPartyName() {
        return partyName;
    }

    public PermissionType getPartyPermission() {
        return permission;
    }

    public PartyType getPartyType() {
        return type;
    }

    public PartyStatus getStatus() {
        return status;
    }

    public void setStatus(PartyStatus status) {
        this.status = Objects.requireNonNull(status, "status");
    }
}
