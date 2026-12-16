// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.bag;

import java.util.Collection;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.Bag;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.SortedBag;

public abstract class AbstractSortedBagDecorator<E> extends AbstractBagDecorator<E> implements SortedBag<E>
{
    private static final long serialVersionUID = -8223473624050467718L;
    
    protected AbstractSortedBagDecorator() {
    }
    
    protected AbstractSortedBagDecorator(final SortedBag<E> bag) {
        super(bag);
    }
    
    @Override
    protected SortedBag<E> decorated() {
        return (SortedBag)super.decorated();
    }
    
    @Override
    public E first() {
        return this.decorated().first();
    }
    
    @Override
    public E last() {
        return this.decorated().last();
    }
    
    @Override
    public Comparator<? super E> comparator() {
        return this.decorated().comparator();
    }
}
