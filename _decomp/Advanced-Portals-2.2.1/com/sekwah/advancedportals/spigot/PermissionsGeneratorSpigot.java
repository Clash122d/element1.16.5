// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot;

import java.util.Iterator;
import java.util.List;
import com.sekwah.advancedportals.core.permissions.PermissionBuilder;
import com.sekwah.advancedportals.core.permissions.Permissions;

public class PermissionsGeneratorSpigot
{
    private PermissionsGeneratorSpigot() {
    }
    
    public static String getPermissions() {
        return toPermBlock(Permissions.ROOT);
    }
    
    public static String toPermBlock(final PermissionBuilder permission) {
        final StringBuilder builder = new StringBuilder();
        builder.append("\n");
        final String indent = "  ";
        if (!permission.isDoNotExport()) {
            builder.append(indent).append(permission).append(":\n");
            builder.append(indent).append(indent).append("default: ");
            builder.append(permission.getPermissionDefault().toString().toLowerCase());
            builder.append("\n");
            if (permission.getDescription() != null) {
                builder.append(indent).append(indent).append("description: ");
                builder.append(permission.getDescription()).append("\n");
            }
            final List<PermissionBuilder> children = permission.getGrantChildren();
            if (!children.isEmpty()) {
                builder.append(indent).append(indent).append("children:\n");
                for (final PermissionBuilder child : children) {
                    builder.append(indent).append(indent).append(indent);
                    builder.append(child.toString()).append(": true").append("\n");
                }
            }
        }
        for (final PermissionBuilder child2 : permission.getChildren()) {
            builder.append(toPermBlock(child2));
        }
        return builder.toString();
    }
}
