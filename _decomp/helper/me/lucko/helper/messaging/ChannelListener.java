// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging;

import javax.annotation.Nonnull;

@FunctionalInterface
public interface ChannelListener<T>
{
    void onMessage(@Nonnull final ChannelAgent<T> p0, @Nonnull final T p1);
}
