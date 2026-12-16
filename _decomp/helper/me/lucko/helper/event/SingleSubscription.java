// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event;

import javax.annotation.Nonnull;
import org.bukkit.event.Event;

public interface SingleSubscription<T extends Event> extends Subscription
{
    @Nonnull
    Class<T> getEventClass();
}
