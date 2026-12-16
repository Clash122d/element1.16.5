// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event;

import org.bukkit.event.Event;
import java.util.Set;
import javax.annotation.Nonnull;

public interface MergedSubscription<T> extends Subscription
{
    @Nonnull
    Class<? super T> getHandledClass();
    
    @Nonnull
    Set<Class<? extends Event>> getEventClasses();
}
