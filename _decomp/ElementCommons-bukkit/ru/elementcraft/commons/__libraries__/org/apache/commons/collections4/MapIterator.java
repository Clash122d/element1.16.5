// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4;

import java.util.Iterator;

public interface MapIterator<K, V> extends Iterator<K>
{
    boolean hasNext();
    
    K next();
    
    K getKey();
    
    V getValue();
    
    void remove();
    
    V setValue(final V p0);
}
