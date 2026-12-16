// 
// Decompiled by Procyon v0.6.0
// 

package net.jodah.expiringmap;

public interface EntryLoader<K, V>
{
    V load(final K p0);
}
