// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event;

import java.util.function.Consumer;

public interface EventSubscription<T extends LuckPermsEvent> extends AutoCloseable
{
    Class<T> getEventClass();
    
    boolean isActive();
    
    void close();
    
    Consumer<? super T> getHandler();
}
