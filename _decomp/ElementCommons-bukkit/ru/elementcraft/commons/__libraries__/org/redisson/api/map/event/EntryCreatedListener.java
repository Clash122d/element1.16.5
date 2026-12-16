// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.map.event;

public interface EntryCreatedListener<K, V> extends MapEntryListener
{
    void onCreated(final EntryEvent<K, V> p0);
}
