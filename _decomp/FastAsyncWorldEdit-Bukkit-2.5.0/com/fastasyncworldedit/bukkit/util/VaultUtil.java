// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.util;

import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.Bukkit;
import net.milkbowl.vault.permission.Permission;

public class VaultUtil
{
    public final Permission permission;
    
    public VaultUtil() {
        final RegisteredServiceProvider<Permission> permissionProvider = (RegisteredServiceProvider<Permission>)Bukkit.getServer().getServicesManager().getRegistration((Class)Permission.class);
        if (permissionProvider != null) {
            this.permission = (Permission)permissionProvider.getProvider();
        }
        else {
            this.permission = null;
        }
    }
}
