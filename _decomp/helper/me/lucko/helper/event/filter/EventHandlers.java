// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.filter;

import javax.annotation.Nonnull;
import org.bukkit.event.Cancellable;
import java.util.function.Consumer;

public final class EventHandlers
{
    private static final Consumer<? extends Cancellable> SET_CANCELLED;
    private static final Consumer<? extends Cancellable> UNSET_CANCELLED;
    
    @Nonnull
    public static <T extends Cancellable> Consumer<T> cancel() {
        return (Consumer<T>)EventHandlers.SET_CANCELLED;
    }
    
    @Nonnull
    public static <T extends Cancellable> Consumer<T> uncancel() {
        return (Consumer<T>)EventHandlers.UNSET_CANCELLED;
    }
    
    private EventHandlers() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    static {
        SET_CANCELLED = (e -> e.setCancelled(true));
        UNSET_CANCELLED = (e -> e.setCancelled(false));
    }
}
