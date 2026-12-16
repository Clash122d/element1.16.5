// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.perm;

import org.bukkit.plugin.PluginManager;
import java.util.Map;
import org.bukkit.Material;
import com.google.common.collect.ImmutableMap;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import java.util.Iterator;
import org.bukkit.World;
import org.bukkit.Bukkit;

public final class PermissionsDefaults
{
    private PermissionsDefaults() {
    }
    
    public static void registerAllBackDefaults() {
        for (final World world : Bukkit.getWorlds()) {
            registerBackDefaultFor(world);
        }
    }
    
    public static void registerBackDefaultFor(final World w) {
        final String permName = "essentials.back.into." + w.getName();
        Permission p = Bukkit.getPluginManager().getPermission(permName);
        if (p == null) {
            p = new Permission(permName, "Allows access to /back when the destination location is within world " + w.getName(), PermissionDefault.TRUE);
            Bukkit.getPluginManager().addPermission(p);
        }
    }
    
    public static void registerAllHatDefaults() {
        final PluginManager pluginManager = Bukkit.getPluginManager();
        final Permission hatPerm = pluginManager.getPermission("essentials.hat.prevent-type.*");
        if (hatPerm != null) {
            return;
        }
        final ImmutableMap.Builder<String, Boolean> children = (ImmutableMap.Builder<String, Boolean>)ImmutableMap.builder();
        for (final Material mat : Material.values()) {
            final String matPerm = "essentials.hat.prevent-type." + mat.name().toLowerCase();
            children.put((Object)matPerm, (Object)true);
            pluginManager.addPermission(new Permission(matPerm, "Prevent using " + mat + " as a type of hat.", PermissionDefault.FALSE));
        }
        pluginManager.addPermission(new Permission("essentials.hat.prevent-type.*", "Prevent all types of hats", PermissionDefault.FALSE, (Map)children.build()));
    }
}
