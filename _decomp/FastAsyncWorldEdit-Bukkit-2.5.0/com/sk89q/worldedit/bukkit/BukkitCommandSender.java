// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import org.bukkit.entity.Entity;
import javax.annotation.Nullable;
import com.sk89q.worldedit.session.SessionKey;
import com.sk89q.worldedit.WorldEdit;
import java.util.Locale;
import com.sk89q.worldedit.util.auth.AuthorizationException;
import com.sk89q.worldedit.util.formatting.text.adapter.bukkit.TextAdapter;
import com.sk89q.worldedit.util.formatting.WorldEditText;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.bukkit.entity.Player;
import com.google.common.base.Preconditions;
import org.bukkit.command.CommandSender;
import java.util.UUID;
import com.sk89q.worldedit.extension.platform.AbstractNonPlayerActor;

public class BukkitCommandSender extends AbstractNonPlayerActor
{
    private static final UUID DEFAULT_ID;
    private final CommandSender sender;
    private final WorldEditPlugin plugin;
    
    public BukkitCommandSender(final WorldEditPlugin plugin, final CommandSender sender) {
        Preconditions.checkNotNull((Object)plugin);
        Preconditions.checkNotNull((Object)sender);
        Preconditions.checkArgument(!(sender instanceof Player), (Object)"Cannot wrap a player");
        this.plugin = plugin;
        this.sender = sender;
    }
    
    @Override
    public UUID getUniqueId() {
        return BukkitCommandSender.DEFAULT_ID;
    }
    
    @Override
    public String getName() {
        return this.sender.getName();
    }
    
    @Deprecated
    @Override
    public void printRaw(final String msg) {
        for (final String part : msg.split("\n")) {
            this.sender.sendMessage(part);
        }
    }
    
    @Deprecated
    @Override
    public void print(final String msg) {
        final String[] split = msg.split("\n");
        for (int length = split.length, i = 0; i < length; ++i) {
            final String part = split[i];
            this.sender.sendMessage("§d" + part);
        }
    }
    
    @Deprecated
    @Override
    public void printDebug(final String msg) {
        final String[] split = msg.split("\n");
        for (int length = split.length, i = 0; i < length; ++i) {
            final String part = split[i];
            this.sender.sendMessage("§7" + part);
        }
    }
    
    @Deprecated
    @Override
    public void printError(final String msg) {
        final String[] split = msg.split("\n");
        for (int length = split.length, i = 0; i < length; ++i) {
            final String part = split[i];
            this.sender.sendMessage("§c" + part);
        }
    }
    
    @Override
    public void print(final Component component) {
        TextAdapter.sendMessage(this.sender, WorldEditText.format(component, this.getLocale()));
    }
    
    @Override
    public String[] getGroups() {
        return new String[0];
    }
    
    @Override
    public boolean hasPermission(final String perm) {
        return true;
    }
    
    @Override
    public void setPermission(final String permission, final boolean value) {
    }
    
    @Override
    public void checkPermission(final String permission) throws AuthorizationException {
    }
    
    @Override
    public Locale getLocale() {
        return WorldEdit.getInstance().getConfiguration().defaultLocale;
    }
    
    public CommandSender getSender() {
        return this.sender;
    }
    
    @Override
    public SessionKey getSessionKey() {
        return new SessionKey() {
            @Nullable
            @Override
            public String getName() {
                return BukkitCommandSender.this.sender.getName();
            }
            
            @Override
            public boolean isActive() {
                if (BukkitCommandSender.this.sender instanceof final Entity entity) {
                    return entity.isValid() && !entity.isDead();
                }
                return true;
            }
            
            @Override
            public boolean isPersistent() {
                return true;
            }
            
            @Override
            public UUID getUniqueId() {
                return BukkitCommandSender.DEFAULT_ID;
            }
        };
    }
    
    static {
        DEFAULT_ID = UUID.fromString("a233eb4b-4cab-42cd-9fd9-7e7b9a3f74be");
    }
}
