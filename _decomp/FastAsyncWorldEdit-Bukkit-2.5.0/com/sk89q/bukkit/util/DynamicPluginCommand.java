// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.bukkit.util;

import org.bukkit.OfflinePlayer;
import com.sk89q.wepif.PermissionsResolverManager;
import com.sk89q.minecraft.util.commands.CommandsManager;
import org.bukkit.command.TabCompleter;
import com.sk89q.util.StringUtil;
import org.bukkit.command.CommandSender;
import java.util.List;
import java.util.Arrays;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.PluginIdentifiableCommand;
import org.bukkit.command.Command;

public class DynamicPluginCommand extends Command implements PluginIdentifiableCommand
{
    protected final CommandExecutor owner;
    protected final Object registeredWith;
    protected final Plugin owningPlugin;
    protected String[] permissions;
    
    public DynamicPluginCommand(final String[] aliases, final String desc, final String usage, final CommandExecutor owner, final Object registeredWith, final Plugin plugin) {
        super(aliases[0], desc, usage, (List)Arrays.asList(aliases));
        this.permissions = new String[0];
        this.owner = owner;
        this.owningPlugin = plugin;
        this.registeredWith = registeredWith;
    }
    
    public boolean execute(final CommandSender sender, final String label, final String[] args) {
        return this.owner.onCommand(sender, (Command)this, label, args);
    }
    
    public Object getOwner() {
        return this.owner;
    }
    
    public Object getRegisteredWith() {
        return this.registeredWith;
    }
    
    public void setPermissions(final String[] permissions) {
        this.permissions = permissions;
        if (permissions != null) {
            super.setPermission(StringUtil.joinString(permissions, ";"));
        }
    }
    
    public String[] getPermissions() {
        return this.permissions;
    }
    
    public Plugin getPlugin() {
        return this.owningPlugin;
    }
    
    public List<String> tabComplete(final CommandSender sender, final String alias, final String[] args) throws IllegalArgumentException {
        if (this.registeredWith instanceof CommandInspector) {
            return ((TabCompleter)this.owner).onTabComplete(sender, (Command)this, alias, args);
        }
        return super.tabComplete(sender, alias, args);
    }
    
    public boolean testPermissionSilent(final CommandSender sender) {
        if (this.permissions == null || this.permissions.length == 0) {
            return true;
        }
        if (this.registeredWith instanceof final CommandInspector resolver) {
            return resolver.testPermission(sender, this);
        }
        if (this.registeredWith instanceof final CommandsManager commandsManager) {
            try {
                for (final String permission : this.permissions) {
                    if (commandsManager.hasPermission(sender, permission)) {
                        return true;
                    }
                }
                return false;
            }
            catch (final Throwable t) {
                return super.testPermissionSilent(sender);
            }
        }
        if (PermissionsResolverManager.isInitialized() && sender instanceof OfflinePlayer) {
            for (final String permission : this.permissions) {
                if (PermissionsResolverManager.getInstance().hasPermission((OfflinePlayer)sender, permission)) {
                    return true;
                }
            }
            return false;
        }
        return super.testPermissionSilent(sender);
    }
}
