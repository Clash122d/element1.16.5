// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.event;

import lombok.Generated;
import eu.decentsoftware.holograms.event.DecentHologramsReloadEvent;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import eu.decentsoftware.holograms.event.HologramClickEvent;
import eu.decentsoftware.holograms.api.actions.ClickType;
import eu.decentsoftware.holograms.api.holograms.HologramPage;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import org.bukkit.entity.Player;

public final class EventFactory
{
    public static boolean fireHologramClickEvent(final Player player, final Hologram hologram, final HologramPage page, final ClickType clickType, final int entityId) {
        if (HologramClickEvent.getHandlerList().getRegisteredListeners().length == 0) {
            return true;
        }
        final HologramClickEvent event = new HologramClickEvent(player, hologram, page, clickType, entityId);
        Bukkit.getPluginManager().callEvent((Event)event);
        return !event.isCancelled();
    }
    
    public static void fireReloadEvent() {
        if (DecentHologramsReloadEvent.getHandlerList().getRegisteredListeners().length == 0) {
            return;
        }
        final DecentHologramsReloadEvent event = new DecentHologramsReloadEvent();
        Bukkit.getPluginManager().callEvent((Event)event);
    }
    
    @Generated
    private EventFactory() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
