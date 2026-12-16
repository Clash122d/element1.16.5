// 
// Decompiled by Procyon v0.6.0
// 

package net.jodah.expiringmap;

public interface ExpiringEntryLoader<K, V>
{
    ExpiringValue<V> load(final K p0);
}
