// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.command;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import org.bukkit.permissions.Permissible;

public interface CommandProperties
{
    String getName();
    
    String getPermission();
    
    String getPermissionMessage();
    
    String getUsageArgs();
    
    int getMinArgs();
    
    default boolean hasPermission(final Permissible permissible) {
        final String permission = this.getPermission();
        return permission == null || permissible.hasPermission(permission);
    }
    
    default void validate() {
        Preconditions.notEmpty(this.getName(), "getName()");
    }
}
