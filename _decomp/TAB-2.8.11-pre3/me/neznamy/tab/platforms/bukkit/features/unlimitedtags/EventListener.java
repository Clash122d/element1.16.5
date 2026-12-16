// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.features.unlimitedtags;

import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.TAB;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.event.Listener;

public class EventListener implements Listener
{
    private NameTagX feature;
    
    public EventListener(final NameTagX feature) {
        this.feature = feature;
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void a(final PlayerToggleSneakEvent e) {
        final TabPlayer p = TAB.getInstance().getPlayer(e.getPlayer().getUniqueId());
        if (p == null || !p.isLoaded()) {
            return;
        }
        if (!this.feature.isDisabledWorld(p.getWorldName())) {
            TAB.getInstance().getCPUManager().runMeasuredTask("processing PlayerToggleSneakEvent", TabFeature.NAMETAGX, UsageType.PLAYER_TOGGLE_SNEAK_EVENT, () -> p.getArmorStandManager().sneak(e.isSneaking()));
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void a(final PlayerMoveEvent e) {
        final TabPlayer p = TAB.getInstance().getPlayer(e.getPlayer().getUniqueId());
        if (p == null) {
            return;
        }
        if (p.isPreviewingNametag()) {
            TAB.getInstance().getCPUManager().runMeasuredTask("processing PlayerMoveEvent", TabFeature.NAMETAGX, UsageType.PLAYER_MOVE_EVENT, () -> p.getArmorStandManager().teleport(p));
        }
    }
}
