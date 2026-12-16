// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.map.event;

public interface EntryRemovedListener<K, V> extends MapEntryListener
{
    void onRemoved(final EntryEvent<K, V> p0);
}
