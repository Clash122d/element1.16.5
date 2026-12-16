// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import org.bukkit.permissions.PermissionAttachmentInfo;
import java.util.Set;
import org.bukkit.permissions.PermissionAttachment;
import org.bukkit.plugin.Plugin;
import org.bukkit.permissions.Permission;
import org.bukkit.Server;
import java.util.UUID;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.command.CommandSender;

public class BukkitSenderProvider implements CommandSender
{
    protected final ConsoleCommandSender base;
    private final MessageHook hook;
    
    public BukkitSenderProvider(final ConsoleCommandSender base, final MessageHook hook) {
        this.base = base;
        this.hook = hook;
    }
    
    public void sendMessage(final String message) {
        this.hook.sendMessage(message);
    }
    
    public void sendMessage(final String[] messages) {
        for (final String msg : messages) {
            this.sendMessage(msg);
        }
    }
    
    public void sendMessage(final UUID uuid, final String message) {
        this.sendMessage(message);
    }
    
    public void sendMessage(final UUID uuid, final String[] messages) {
        this.sendMessage(messages);
    }
    
    public Server getServer() {
        return this.base.getServer();
    }
    
    public String getName() {
        return this.base.getName();
    }
    
    public CommandSender.Spigot spigot() {
        try {
            Class.forName("org.bukkit.command.CommandSender$Spigot");
            return ModernCommandSenderSpigotCreator.stupidDumbHackToMakeTheJvmHappy(this);
        }
        catch (final ClassNotFoundException ignored) {
            return null;
        }
    }
    
    public boolean isPermissionSet(final String name) {
        return this.base.isPermissionSet(name);
    }
    
    public boolean isPermissionSet(final Permission perm) {
        return this.base.isPermissionSet(perm);
    }
    
    public boolean hasPermission(final String name) {
        return this.base.hasPermission(name);
    }
    
    public boolean hasPermission(final Permission perm) {
        return this.base.hasPermission(perm);
    }
    
    public PermissionAttachment addAttachment(final Plugin plugin, final String name, final boolean value) {
        return this.base.addAttachment(plugin, name, value);
    }
    
    public PermissionAttachment addAttachment(final Plugin plugin) {
        return this.base.addAttachment(plugin);
    }
    
    public PermissionAttachment addAttachment(final Plugin plugin, final String name, final boolean value, final int ticks) {
        return this.base.addAttachment(plugin, name, value, ticks);
    }
    
    public PermissionAttachment addAttachment(final Plugin plugin, final int ticks) {
        return this.base.addAttachment(plugin, ticks);
    }
    
    public void removeAttachment(final PermissionAttachment attachment) {
        this.base.removeAttachment(attachment);
    }
    
    public void recalculatePermissions() {
        this.base.recalculatePermissions();
    }
    
    public Set<PermissionAttachmentInfo> getEffectivePermissions() {
        return this.base.getEffectivePermissions();
    }
    
    public boolean isOp() {
        return this.base.isOp();
    }
    
    public void setOp(final boolean value) {
        this.base.setOp(value);
    }
    
    public interface MessageHook
    {
        void sendMessage(final String message);
    }
}
