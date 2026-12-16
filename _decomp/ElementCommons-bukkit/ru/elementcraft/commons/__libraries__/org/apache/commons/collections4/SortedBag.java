// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4;

import java.util.Comparator;

public interface SortedBag<E> extends Bag<E>
{
    Comparator<? super E> comparator();
    
    E first();
    
    E last();
}
