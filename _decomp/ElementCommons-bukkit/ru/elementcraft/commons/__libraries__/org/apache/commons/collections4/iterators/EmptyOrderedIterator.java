// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.iterators;

import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.ResettableIterator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.OrderedIterator;

public class EmptyOrderedIterator<E> extends AbstractEmptyIterator<E> implements OrderedIterator<E>, ResettableIterator<E>
{
    public static final OrderedIterator INSTANCE;
    
    public static <E> OrderedIterator<E> emptyOrderedIterator() {
        return EmptyOrderedIterator.INSTANCE;
    }
    
    protected EmptyOrderedIterator() {
    }
    
    static {
        INSTANCE = new EmptyOrderedIterator();
    }
}
