// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.kit;

import java.util.Objects;
import org.bukkit.command.CommandSender;
import me.realized.duels.api.kit.Kit;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public class KitEquipEvent extends KitEvent implements Cancellable
{
    private static final HandlerList handlers;
    private final Player source;
    private boolean cancelled;
    
    public KitEquipEvent(@NotNull final Player source, @NotNull final Kit kit) {
        super((CommandSender)source, kit);
        Objects.requireNonNull(source, "source");
        this.source = source;
    }
    
    public static HandlerList getHandlerList() {
        return KitEquipEvent.handlers;
    }
    
    @NotNull
    public Player getSource() {
        return this.source;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public HandlerList getHandlers() {
        return KitEquipEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
