// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.hook;

import lombok.Generated;
import org.bukkit.event.EventHandler;
import net.ess3.api.events.teleport.TeleportWarmupEvent;
import org.bukkit.plugin.Plugin;
import net.minelink.ctplus.TagManager;
import org.bukkit.event.Listener;

public class EssentialsXHook implements Listener
{
    private final TagManager tag;
    
    public void setup(final Plugin plugin) {
        plugin.getServer().getPluginManager().registerEvents((Listener)this, plugin);
    }
    
    @EventHandler
    public void onTeleport(final TeleportWarmupEvent e) {
        if (this.tag.isTagged(e.getTeleportee().getBase().getUniqueId()) || this.tag.isTagged(e.getTeleporter().getBase().getUniqueId())) {
            e.setCancelled(true);
        }
    }
    
    @Generated
    public EssentialsXHook(final TagManager tag) {
        this.tag = tag;
    }
}
