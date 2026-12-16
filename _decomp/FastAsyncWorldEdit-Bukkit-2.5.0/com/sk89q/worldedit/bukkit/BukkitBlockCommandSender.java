// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.block.Block;
import org.bukkit.Material;
import com.sk89q.worldedit.session.SessionKey;
import com.sk89q.worldedit.util.auth.AuthorizationException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.WorldEdit;
import java.util.Locale;
import org.bukkit.command.CommandSender;
import com.sk89q.worldedit.util.formatting.text.adapter.bukkit.TextAdapter;
import com.sk89q.worldedit.util.formatting.WorldEditText;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.fastasyncworldedit.core.util.TaskManager;
import java.nio.charset.StandardCharsets;
import com.google.common.base.Preconditions;
import java.util.UUID;
import com.sk89q.worldedit.util.Location;
import org.bukkit.command.BlockCommandSender;
import com.sk89q.worldedit.extension.platform.Locatable;
import com.sk89q.worldedit.extension.platform.AbstractNonPlayerActor;

public class BukkitBlockCommandSender extends AbstractNonPlayerActor implements Locatable
{
    private static final String UUID_PREFIX = "CMD";
    private final BlockCommandSender sender;
    private final WorldEditPlugin plugin;
    private final Location location;
    private final UUID uuid;
    
    public BukkitBlockCommandSender(final WorldEditPlugin plugin, final BlockCommandSender sender) {
        Preconditions.checkNotNull((Object)plugin);
        Preconditions.checkNotNull((Object)sender);
        this.plugin = plugin;
        this.sender = sender;
        this.location = BukkitAdapter.adapt(sender.getBlock().getLocation());
        this.uuid = UUID.nameUUIDFromBytes(("CMD" + sender.getName()).getBytes(StandardCharsets.UTF_8));
    }
    
    @Override
    public String getName() {
        return this.sender.getName();
    }
    
    @Deprecated
    @Override
    public void printRaw(final String msg) {
        TaskManager.taskManager().sync(() -> {
            msg.split("\n");
            final String[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final String part = array[i];
                this.sender.sendMessage(part);
            }
            return null;
        });
    }
    
    @Deprecated
    @Override
    public void print(final String msg) {
        TaskManager.taskManager().sync(() -> {
            msg.split("\n");
            final String[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final String part = array[i];
                this.print(TextComponent.of(part, TextColor.LIGHT_PURPLE));
            }
            return null;
        });
    }
    
    @Deprecated
    @Override
    public void printDebug(final String msg) {
        TaskManager.taskManager().sync(() -> {
            msg.split("\n");
            final String[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final String part = array[i];
                this.print(TextComponent.of(part, TextColor.GRAY));
            }
            return null;
        });
    }
    
    @Deprecated
    @Override
    public void printError(final String msg) {
        TaskManager.taskManager().sync(() -> {
            msg.split("\n");
            final String[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final String part = array[i];
                this.print(TextComponent.of(part, TextColor.RED));
            }
            return null;
        });
    }
    
    @Override
    public void print(final Component component) {
        TaskManager.taskManager().sync(() -> {
            TextAdapter.sendMessage((CommandSender)this.sender, WorldEditText.format(component, this.getLocale()));
            return null;
        });
    }
    
    @Override
    public Locale getLocale() {
        return WorldEdit.getInstance().getConfiguration().defaultLocale;
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Override
    public boolean setLocation(final Location location) {
        return false;
    }
    
    @Override
    public Extent getExtent() {
        return this.location.getExtent();
    }
    
    @Override
    public UUID getUniqueId() {
        return this.uuid;
    }
    
    @Override
    public String[] getGroups() {
        return new String[0];
    }
    
    @Override
    public void checkPermission(final String permission) throws AuthorizationException {
        if (!this.hasPermission(permission)) {
            throw new AuthorizationException();
        }
    }
    
    @Override
    public boolean hasPermission(final String permission) {
        return this.sender.hasPermission(permission);
    }
    
    @Override
    public boolean togglePermission(final String permission) {
        return true;
    }
    
    @Override
    public void setPermission(final String permission, final boolean value) {
    }
    
    public BlockCommandSender getSender() {
        return this.sender;
    }
    
    @Override
    public SessionKey getSessionKey() {
        return new SessionKey() {
            private volatile boolean active = true;
            
            private void updateActive() {
                final Block block = BukkitBlockCommandSender.this.sender.getBlock();
                if (!block.getWorld().isChunkLoaded(block.getX() >> 4, block.getZ() >> 4)) {
                    this.active = false;
                    return;
                }
                final Material type = block.getType();
                this.active = (type == Material.COMMAND_BLOCK || type == Material.CHAIN_COMMAND_BLOCK || type == Material.REPEATING_COMMAND_BLOCK);
            }
            
            @Override
            public String getName() {
                return BukkitBlockCommandSender.this.sender.getName();
            }
            
            @Override
            public boolean isActive() {
                if (Bukkit.isPrimaryThread()) {
                    this.updateActive();
                }
                else {
                    Bukkit.getScheduler().callSyncMethod((Plugin)BukkitBlockCommandSender.this.plugin, () -> {
                        this.updateActive();
                        return null;
                    });
                }
                return this.active;
            }
            
            @Override
            public boolean isPersistent() {
                return true;
            }
            
            @Override
            public UUID getUniqueId() {
                return BukkitBlockCommandSender.this.uuid;
            }
        };
    }
}
