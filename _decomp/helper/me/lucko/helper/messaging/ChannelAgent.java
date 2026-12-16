// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging;

import java.util.Set;
import javax.annotation.Nonnull;
import me.lucko.helper.terminable.Terminable;

public interface ChannelAgent<T> extends Terminable
{
    @Nonnull
    Channel<T> getChannel();
    
    @Nonnull
    Set<ChannelListener<T>> getListeners();
    
    boolean hasListeners();
    
    boolean addListener(@Nonnull final ChannelListener<T> p0);
    
    boolean removeListener(@Nonnull final ChannelListener<T> p0);
    
    void close();
}
