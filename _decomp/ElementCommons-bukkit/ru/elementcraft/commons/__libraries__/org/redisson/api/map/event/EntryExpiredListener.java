// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.map.event;

public interface EntryExpiredListener<K, V> extends MapEntryListener
{
    void onExpired(final EntryEvent<K, V> p0);
}
