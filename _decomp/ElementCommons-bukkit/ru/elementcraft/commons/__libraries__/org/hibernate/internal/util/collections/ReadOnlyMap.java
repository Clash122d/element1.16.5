// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

public interface ReadOnlyMap<K, V>
{
    public static final ReadOnlyMap EMPTY = new EmptyReadOnlyMap();
    
    V get(final K p0);
    
    void dispose();
}
