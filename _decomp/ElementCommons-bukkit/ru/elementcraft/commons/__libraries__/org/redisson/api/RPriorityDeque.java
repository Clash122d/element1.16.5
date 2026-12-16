// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.stream.Stream;

public interface RPriorityDeque<V> extends RDeque<V>, RPriorityQueue<V>
{
    Stream<V> descendingStream();
}
