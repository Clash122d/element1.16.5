// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4;

import java.util.Collection;

public interface BoundedCollection<E> extends Collection<E>
{
    boolean isFull();
    
    int maxSize();
}
