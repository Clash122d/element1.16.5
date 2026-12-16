// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.iterators;

import java.util.Iterator;

public abstract class AbstractIteratorDecorator<E> extends AbstractUntypedIteratorDecorator<E, E>
{
    protected AbstractIteratorDecorator(final Iterator<E> iterator) {
        super(iterator);
    }
    
    @Override
    public E next() {
        return this.getIterator().next();
    }
}
