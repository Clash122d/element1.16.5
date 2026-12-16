// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.permission;

import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import java.util.UUID;
import me.neznamy.tab.api.TabPlayer;

public class BungeePerms implements PermissionPlugin
{
    private String version;
    
    public BungeePerms(final String version) {
        this.version = version;
    }
    
    @Override
    public String getPrimaryGroup(final TabPlayer p) throws Exception {
        final Object bungeePerms = Class.forName("net.alpenblock.bungeeperms.BungeePerms").getMethod("getInstance", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
        final Object permissionsManager = bungeePerms.getClass().getMethod("getPermissionsManager", (Class<?>[])new Class[0]).invoke(bungeePerms, new Object[0]);
        final Object user = permissionsManager.getClass().getMethod("getUser", UUID.class).invoke(permissionsManager, p.getUniqueId());
        final Object group = permissionsManager.getClass().getMethod("getMainGroup", user.getClass()).invoke(permissionsManager, user);
        return (String)group.getClass().getMethod("getName", (Class<?>[])new Class[0]).invoke(group, new Object[0]);
    }
    
    @Override
    public String[] getAllGroups(final TabPlayer p) throws Exception {
        final Object bungeePerms = Class.forName("net.alpenblock.bungeeperms.BungeePerms").getMethod("getInstance", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
        final Object permissionsManager = bungeePerms.getClass().getMethod("getPermissionsManager", (Class<?>[])new Class[0]).invoke(bungeePerms, new Object[0]);
        final Object user = permissionsManager.getClass().getMethod("getUser", UUID.class).invoke(permissionsManager, p.getUniqueId());
        final Set<String> groups = new HashSet<String>();
        for (final Object group : (Iterable)user.getClass().getMethod("getGroups", (Class<?>[])new Class[0]).invoke(user, new Object[0])) {
            groups.add((String)group.getClass().getMethod("getName", (Class<?>[])new Class[0]).invoke(group, new Object[0]));
        }
        return groups.toArray(new String[0]);
    }
    
    @Override
    public String getVersion() {
        return this.version;
    }
}
