// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.permission;

import org.bukkit.entity.Player;
import me.neznamy.tab.api.TabPlayer;
import net.milkbowl.vault.permission.Permission;
import me.neznamy.tab.shared.permission.PermissionPlugin;

public class Vault implements PermissionPlugin
{
    private Permission permission;
    private String vaultVersion;
    
    public Vault(final Permission permission, final String vaultVersion) {
        this.permission = permission;
        this.vaultVersion = vaultVersion;
    }
    
    @Override
    public String getPrimaryGroup(final TabPlayer p) {
        if (this.getName().equals("SuperPerms")) {
            return "<null>";
        }
        return this.permission.getPrimaryGroup((Player)p.getPlayer());
    }
    
    @Override
    public String[] getAllGroups(final TabPlayer p) {
        if (this.getName().equals("SuperPerms")) {
            return new String[] { "<null>" };
        }
        return this.permission.getPlayerGroups((Player)p.getPlayer());
    }
    
    @Override
    public String getName() {
        return this.permission.getName();
    }
    
    @Override
    public String getVersion() {
        return "Vault " + this.vaultVersion;
    }
}
