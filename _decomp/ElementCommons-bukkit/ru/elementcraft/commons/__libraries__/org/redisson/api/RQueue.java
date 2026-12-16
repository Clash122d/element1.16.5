// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import java.util.Queue;

public interface RQueue<V> extends Queue<V>, RExpirable, RQueueAsync<V>
{
    V pollLastAndOfferFirstTo(final String p0);
    
    List<V> readAll();
    
    List<V> poll(final int p0);
    
    int addListener(final ObjectListener p0);
}
