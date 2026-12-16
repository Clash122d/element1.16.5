// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.listener;

import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;

@FunctionalInterface
public interface FlushListener extends ObjectListener
{
    void onFlush(final InetSocketAddress p0);
}
