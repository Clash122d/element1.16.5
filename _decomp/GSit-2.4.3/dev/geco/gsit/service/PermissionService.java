// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.service;

import org.bukkit.entity.Player;
import org.bukkit.permissions.Permissible;

public class PermissionService
{
    public boolean hasPermission(final Permissible permissible, final String... permissions) {
        if (!(permissible instanceof Player)) {
            return true;
        }
        for (int length = permissions.length, i = 0; i < length; ++i) {
            final String permission = permissions[i];
            if (permissible.isPermissionSet("GSit." + permission)) {
                return permissible.hasPermission("GSit." + permission);
            }
            if (permissible.hasPermission("GSit." + permission)) {
                return true;
            }
        }
        return permissible.hasPermission("GSit.*");
    }
}
