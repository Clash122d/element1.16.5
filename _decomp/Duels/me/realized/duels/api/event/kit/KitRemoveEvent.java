// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.kit;

import org.jetbrains.annotations.NotNull;
import me.realized.duels.api.kit.Kit;
import org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

public class KitRemoveEvent extends KitEvent
{
    private static final HandlerList handlers;
    
    public KitRemoveEvent(@Nullable final CommandSender source, @NotNull final Kit kit) {
        super(source, kit);
    }
    
    public static HandlerList getHandlerList() {
        return KitRemoveEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return KitRemoveEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
