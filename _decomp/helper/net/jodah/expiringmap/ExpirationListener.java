// 
// Decompiled by Procyon v0.6.0
// 

package net.jodah.expiringmap;

public interface ExpirationListener<K, V>
{
    void expired(final K p0, final V p1);
}
