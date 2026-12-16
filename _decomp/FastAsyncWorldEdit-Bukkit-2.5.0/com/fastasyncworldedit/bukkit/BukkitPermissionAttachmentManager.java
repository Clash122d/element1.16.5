// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit;

import org.bukkit.permissions.Permissible;
import org.bukkit.plugin.Plugin;
import org.bukkit.permissions.ServerOperator;
import org.bukkit.permissions.PermissibleBase;
import javax.annotation.Nullable;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.permissions.PermissionAttachment;
import org.bukkit.entity.Player;
import java.util.Map;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;

public class BukkitPermissionAttachmentManager
{
    private final WorldEditPlugin plugin;
    private final Map<Player, PermissionAttachment> attachments;
    private PermissionAttachment noopAttachment;
    
    public BukkitPermissionAttachmentManager(final WorldEditPlugin plugin) {
        this.attachments = new ConcurrentHashMap<Player, PermissionAttachment>();
        this.plugin = plugin;
    }
    
    public PermissionAttachment getOrAddAttachment(@Nullable final Player p) {
        if (p == null) {
            return null;
        }
        if (p.hasMetadata("NPC")) {
            if (this.noopAttachment == null) {
                this.noopAttachment = new PermissionAttachment((Plugin)this.plugin, (Permissible)new PermissibleBase((ServerOperator)null));
            }
            return this.noopAttachment;
        }
        return this.attachments.computeIfAbsent(p, k -> k.addAttachment((Plugin)this.plugin));
    }
    
    public void removeAttachment(@Nullable final Player p) {
        if (p == null) {
            return;
        }
        final PermissionAttachment attach = this.attachments.remove(p);
        if (attach != null) {
            p.removeAttachment(attach);
        }
    }
}
