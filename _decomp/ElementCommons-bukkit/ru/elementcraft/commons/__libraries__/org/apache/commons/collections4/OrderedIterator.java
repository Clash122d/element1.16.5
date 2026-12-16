// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4;

import java.util.Iterator;

public interface OrderedIterator<E> extends Iterator<E>
{
    boolean hasPrevious();
    
    E previous();
}
