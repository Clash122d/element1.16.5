// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4;

public interface BoundedMap<K, V> extends IterableMap<K, V>
{
    boolean isFull();
    
    int maxSize();
}
