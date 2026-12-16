// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.queue.DequeMoveArgs;
import java.util.List;
import java.util.Deque;

public interface RDeque<V> extends Deque<V>, RQueue<V>, RDequeAsync<V>
{
    int addFirstIfExists(final V... p0);
    
    int addFirst(final V... p0);
    
    int addLastIfExists(final V... p0);
    
    int addLast(final V... p0);
    
    List<V> pollLast(final int p0);
    
    List<V> pollFirst(final int p0);
    
    V move(final DequeMoveArgs p0);
}
