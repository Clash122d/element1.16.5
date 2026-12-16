// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

final class EmptyReadOnlyMap<K, V> implements ReadOnlyMap<K, V>
{
    @Override
    public V get(final K key) {
        return null;
    }
    
    @Override
    public void dispose() {
    }
}
