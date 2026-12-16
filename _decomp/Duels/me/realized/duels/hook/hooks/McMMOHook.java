// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks;

import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import java.util.HashMap;
import org.bukkit.permissions.PermissionAttachment;
import java.util.UUID;
import java.util.Map;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.PluginHook;

public class McMMOHook extends PluginHook<DuelsPlugin>
{
    public static final String NAME = "mcMMO";
    private final Config config;
    private final Map<UUID, PermissionAttachment> attachments;
    
    public McMMOHook(final DuelsPlugin plugin) {
        super(plugin, "mcMMO");
        this.attachments = new HashMap<UUID, PermissionAttachment>();
        this.config = plugin.getConfiguration();
    }
    
    public void disableSkills(final Player player) {
        if (!this.config.isDisableSkills()) {
            return;
        }
        final PermissionAttachment attachment = this.attachments.computeIfAbsent(player.getUniqueId(), result -> player.addAttachment((Plugin)this.plugin));
        attachment.setPermission("mcmmo.skills.*", false);
        player.recalculatePermissions();
    }
    
    public void enableSkills(final Player player) {
        if (!this.config.isDisableSkills()) {
            return;
        }
        final PermissionAttachment attachment = this.attachments.remove(player.getUniqueId());
        if (attachment == null) {
            return;
        }
        attachment.remove();
    }
}
