// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.listener;

import java.util.EventListener;

@FunctionalInterface
public interface PatternMessageListener<M> extends EventListener
{
    void onMessage(final CharSequence p0, final CharSequence p1, final M p2);
}
