// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.map;

import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.MapIterator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.IterableMap;

public abstract class AbstractIterableMap<K, V> implements IterableMap<K, V>
{
    @Override
    public MapIterator<K, V> mapIterator() {
        return new EntrySetToMapIteratorAdapter<K, V>(this.entrySet());
    }
}
