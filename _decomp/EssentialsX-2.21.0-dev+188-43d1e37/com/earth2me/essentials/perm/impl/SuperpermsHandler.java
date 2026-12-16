// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.perm.impl;

import org.bukkit.plugin.Plugin;
import java.util.Arrays;
import com.earth2me.essentials.Essentials;
import java.util.function.Supplier;
import com.earth2me.essentials.User;
import java.util.function.Function;
import java.util.Iterator;
import org.bukkit.permissions.PermissionAttachmentInfo;
import com.earth2me.essentials.utils.TriState;
import org.bukkit.permissions.Permission;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.OfflinePlayer;
import com.earth2me.essentials.perm.IPermissionsHandler;

public class SuperpermsHandler implements IPermissionsHandler
{
    protected boolean emulateWildcards() {
        return true;
    }
    
    @Override
    public boolean addToGroup(final OfflinePlayer base, final String group) {
        return false;
    }
    
    @Override
    public boolean removeFromGroup(final OfflinePlayer base, final String group) {
        return false;
    }
    
    @Override
    public String getGroup(final OfflinePlayer base) {
        return null;
    }
    
    @Override
    public List<String> getGroups(final OfflinePlayer base) {
        return null;
    }
    
    @Override
    public List<String> getGroups() {
        return null;
    }
    
    @Override
    public boolean canBuild(final Player base, final String group) {
        return this.hasPermission(base, "essentials.build");
    }
    
    @Override
    public boolean inGroup(final Player base, final String group) {
        return this.hasPermission(base, "group." + group);
    }
    
    private boolean isDeniedToOps(final String node) {
        final Permission perm = Bukkit.getServer().getPluginManager().getPermission(node);
        return perm != null && !perm.getDefault().getValue(true);
    }
    
    @Override
    public boolean hasPermission(final Player base, String node) {
        if (!this.emulateWildcards()) {
            return base.hasPermission(node);
        }
        String permCheck;
        int index;
        for (permCheck = node; !base.isPermissionSet(permCheck) && !this.isDeniedToOps(node); node = node.substring(0, index), permCheck = node + ".*") {
            index = node.lastIndexOf(46);
            if (index < 1) {
                return base.hasPermission("*");
            }
        }
        return base.hasPermission(permCheck);
    }
    
    @Override
    public boolean isPermissionSet(final Player base, final String node) {
        return base.isPermissionSet(node);
    }
    
    @Override
    public TriState isPermissionSetExact(final Player base, final String node) {
        for (final PermissionAttachmentInfo perm : base.getEffectivePermissions()) {
            if (perm.getPermission().equalsIgnoreCase(node)) {
                return perm.getValue() ? TriState.TRUE : TriState.FALSE;
            }
        }
        return TriState.UNSET;
    }
    
    @Override
    public String getPrefix(final Player base) {
        return null;
    }
    
    @Override
    public String getSuffix(final Player base) {
        return null;
    }
    
    @Override
    public void registerContext(final String context, final Function<User, Iterable<String>> calculator, final Supplier<Iterable<String>> suggestions) {
    }
    
    @Override
    public void unregisterContexts() {
    }
    
    @Override
    public String getBackendName() {
        return this.getEnabledPermsPlugin();
    }
    
    @Override
    public boolean tryProvider(final Essentials ess) {
        return this.getEnabledPermsPlugin() != null;
    }
    
    public String getEnabledPermsPlugin() {
        String enabledPermsPlugin = null;
        final List<String> specialCasePlugins = Arrays.asList("PermissionsEx", "GroupManager", "SimplyPerms", "Privileges", "bPermissions", "zPermissions", "PermissionsBukkit", "DroxPerms", "xPerms", "LuckPerms");
        for (final Plugin plugin : Bukkit.getPluginManager().getPlugins()) {
            if (specialCasePlugins.contains(plugin.getName())) {
                enabledPermsPlugin = plugin.getName();
                break;
            }
        }
        return enabledPermsPlugin;
    }
}
