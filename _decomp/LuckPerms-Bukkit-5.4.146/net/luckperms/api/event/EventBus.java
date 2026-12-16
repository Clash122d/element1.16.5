// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event;

import java.util.Set;
import java.util.function.Consumer;

public interface EventBus
{
     <T extends LuckPermsEvent> EventSubscription<T> subscribe(final Class<T> p0, final Consumer<? super T> p1);
    
     <T extends LuckPermsEvent> EventSubscription<T> subscribe(final Object p0, final Class<T> p1, final Consumer<? super T> p2);
    
     <T extends LuckPermsEvent> Set<EventSubscription<T>> getSubscriptions(final Class<T> p0);
}
