// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.listener;

import java.util.EventListener;

@FunctionalInterface
public interface MessageListener<M> extends EventListener
{
    void onMessage(final CharSequence p0, final M p1);
}
