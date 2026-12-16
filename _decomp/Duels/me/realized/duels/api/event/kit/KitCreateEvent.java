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

public class KitCreateEvent extends KitEvent
{
    private static final HandlerList handlers;
    private final Player source;
    
    public KitCreateEvent(@NotNull final Player source, @NotNull final Kit kit) {
        super((CommandSender)source, kit);
        Objects.requireNonNull(source, "source");
        this.source = source;
    }
    
    public static HandlerList getHandlerList() {
        return KitCreateEvent.handlers;
    }
    
    @NotNull
    public Player getSource() {
        return this.source;
    }
    
    public HandlerList getHandlers() {
        return KitCreateEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
