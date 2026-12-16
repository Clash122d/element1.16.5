// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import javax.annotation.Nonnull;
import com.sk89q.worldedit.util.auth.Subject;

public enum Permission
{
    ADMIN("fawe.admin", "admin");
    
    public final String permission;
    public final String cat;
    
    private Permission(final String permission, final String category) {
        this.permission = permission;
        this.cat = category;
    }
    
    public static boolean hasPermission(@Nonnull final Subject player, final String permission) {
        if (player.hasPermission(Permission.ADMIN.permission) || player.hasPermission(permission)) {
            return true;
        }
        final String[] nodes = permission.split("\\.");
        final StringBuilder n = new StringBuilder();
        for (int i = 0; i < nodes.length - 1; ++i) {
            n.append(nodes[i]).append(".");
            if (player.hasPermission("" + n)) {
                return true;
            }
        }
        return false;
    }
}
