// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth;

import java.util.ArrayList;
import java.util.List;

public class H2AuthConfig
{
    private boolean allowUserRegistration;
    private boolean createMissingRoles;
    private List<RealmConfig> realms;
    private List<UserToRolesMapperConfig> userToRolesMappers;
    
    public H2AuthConfig() {
        this.allowUserRegistration = true;
        this.createMissingRoles = true;
    }
    
    public boolean isAllowUserRegistration() {
        return this.allowUserRegistration;
    }
    
    public void setAllowUserRegistration(final boolean allowUserRegistration) {
        this.allowUserRegistration = allowUserRegistration;
    }
    
    public boolean isCreateMissingRoles() {
        return this.createMissingRoles;
    }
    
    public void setCreateMissingRoles(final boolean createMissingRoles) {
        this.createMissingRoles = createMissingRoles;
    }
    
    public List<RealmConfig> getRealms() {
        if (this.realms == null) {
            this.realms = new ArrayList<RealmConfig>();
        }
        return this.realms;
    }
    
    public void setRealms(final List<RealmConfig> realms) {
        this.realms = realms;
    }
    
    public List<UserToRolesMapperConfig> getUserToRolesMappers() {
        if (this.userToRolesMappers == null) {
            this.userToRolesMappers = new ArrayList<UserToRolesMapperConfig>();
        }
        return this.userToRolesMappers;
    }
    
    public void setUserToRolesMappers(final List<UserToRolesMapperConfig> userToRolesMappers) {
        this.userToRolesMappers = userToRolesMappers;
    }
}
