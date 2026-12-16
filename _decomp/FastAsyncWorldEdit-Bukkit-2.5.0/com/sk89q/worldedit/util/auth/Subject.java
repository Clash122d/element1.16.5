// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.auth;

public interface Subject
{
    String[] getGroups();
    
    void checkPermission(final String permission) throws AuthorizationException;
    
    boolean hasPermission(final String permission);
    
    default boolean togglePermission(final String permission) {
        if (this.hasPermission(permission)) {
            this.setPermission(permission, false);
            return false;
        }
        this.setPermission(permission, true);
        return true;
    }
    
    void setPermission(final String permission, final boolean value);
}
