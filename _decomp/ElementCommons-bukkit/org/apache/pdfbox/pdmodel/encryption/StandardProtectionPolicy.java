// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.encryption;

public final class StandardProtectionPolicy extends ProtectionPolicy
{
    private AccessPermission permissions;
    private String ownerPassword;
    private String userPassword;
    
    public StandardProtectionPolicy(final String ownerPassword, final String userPassword, final AccessPermission permissions) {
        this.ownerPassword = "";
        this.userPassword = "";
        this.ownerPassword = ownerPassword;
        this.userPassword = userPassword;
        this.permissions = permissions;
    }
    
    public AccessPermission getPermissions() {
        return this.permissions;
    }
    
    public void setPermissions(final AccessPermission permissions) {
        this.permissions = permissions;
    }
    
    public String getOwnerPassword() {
        return this.ownerPassword;
    }
    
    public void setOwnerPassword(final String ownerPassword) {
        this.ownerPassword = ownerPassword;
    }
    
    public String getUserPassword() {
        return this.userPassword;
    }
    
    public void setUserPassword(final String userPassword) {
        this.userPassword = userPassword;
    }
}
