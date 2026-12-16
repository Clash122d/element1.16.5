// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.event;

import lombok.Generated;
import eu.decentsoftware.holograms.api.actions.ClickType;
import eu.decentsoftware.holograms.api.holograms.HologramPage;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public class HologramClickEvent extends DecentHologramsEvent implements Cancellable
{
    private static final HandlerList HANDLERS;
    private boolean cancelled;
    @NotNull
    private final Player player;
    @NotNull
    private final Hologram hologram;
    @NotNull
    private final HologramPage page;
    @NotNull
    private final ClickType click;
    private final int entityId;
    
    public HologramClickEvent(@NotNull final Player player, @NotNull final Hologram hologram, @NotNull final HologramPage page, @NotNull final ClickType click, final int entityId) {
        super(true);
        this.cancelled = false;
        this.player = player;
        this.hologram = hologram;
        this.page = page;
        this.click = click;
        this.entityId = entityId;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public HandlerList getHandlers() {
        return HologramClickEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return HologramClickEvent.HANDLERS;
    }
    
    public static boolean isRegistered() {
        return HologramClickEvent.HANDLERS.getRegisteredListeners().length > 0;
    }
    
    @NotNull
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @NotNull
    @Generated
    public Hologram getHologram() {
        return this.hologram;
    }
    
    @NotNull
    @Generated
    public HologramPage getPage() {
        return this.page;
    }
    
    @NotNull
    @Generated
    public ClickType getClick() {
        return this.click;
    }
    
    @Generated
    public int getEntityId() {
        return this.entityId;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
