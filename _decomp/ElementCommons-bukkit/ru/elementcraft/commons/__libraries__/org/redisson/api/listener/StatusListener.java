// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.listener;

import java.util.EventListener;

public interface StatusListener extends EventListener
{
    void onSubscribe(final String p0);
    
    void onUnsubscribe(final String p0);
}
