// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.listener;

import java.util.EventListener;

public interface PatternStatusListener extends EventListener
{
    void onPSubscribe(final String p0);
    
    void onPUnsubscribe(final String p0);
}
