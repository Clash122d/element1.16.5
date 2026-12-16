// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Iterator;
import java.util.TreeMap;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.BasicCollectionPersister;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.util.SortedSet;

@Incubating
public class PersistentSortedSet<E> extends PersistentSet<E> implements SortedSet<E>
{
    protected Comparator<? super E> comparator;
    
    public PersistentSortedSet() {
    }
    
    public PersistentSortedSet(final SharedSessionContractImplementor session, final Comparator<E> comparator) {
        super(session);
        this.comparator = comparator;
    }
    
    public PersistentSortedSet(final SharedSessionContractImplementor session, final SortedSet<E> set) {
        super(session, set);
        this.comparator = set.comparator();
    }
    
    protected Serializable snapshot(final BasicCollectionPersister persister) throws HibernateException {
        final TreeMap<E, E> clonedSet = new TreeMap<E, E>(this.comparator);
        for (final E setElement : this.set) {
            final E copy = (E)persister.getElementType().deepCopy(setElement, persister.getFactory());
            clonedSet.put(copy, copy);
        }
        return clonedSet;
    }
    
    public void setComparator(final Comparator<? super E> comparator) {
        this.comparator = comparator;
    }
    
    @Override
    public Comparator<? super E> comparator() {
        return this.comparator;
    }
    
    @Override
    public SortedSet<E> subSet(final E fromElement, final E toElement) {
        this.read();
        final SortedSet<E> subSet = ((SortedSet)this.set).subSet(fromElement, toElement);
        return new SubSetProxy(subSet);
    }
    
    @Override
    public SortedSet<E> headSet(final E toElement) {
        this.read();
        final SortedSet<E> headSet = ((SortedSet)this.set).headSet(toElement);
        return new SubSetProxy(headSet);
    }
    
    @Override
    public SortedSet<E> tailSet(final E fromElement) {
        this.read();
        final SortedSet<E> tailSet = ((SortedSet)this.set).tailSet(fromElement);
        return new SubSetProxy(tailSet);
    }
    
    @Override
    public E first() {
        this.read();
        return ((SortedSet)this.set).first();
    }
    
    @Override
    public E last() {
        this.read();
        return ((SortedSet)this.set).last();
    }
    
    class SubSetProxy extends SetProxy<E> implements SortedSet<E>
    {
        SubSetProxy(final SortedSet<E> s) {
            super(s);
        }
        
        @Override
        public Comparator<? super E> comparator() {
            return ((SortedSet)this.set).comparator();
        }
        
        @Override
        public E first() {
            return ((SortedSet)this.set).first();
        }
        
        @Override
        public SortedSet<E> headSet(final E toValue) {
            return new SubSetProxy(((SortedSet)this.set).headSet(toValue));
        }
        
        @Override
        public E last() {
            return ((SortedSet)this.set).last();
        }
        
        @Override
        public SortedSet<E> subSet(final E fromValue, final E toValue) {
            return new SubSetProxy(((SortedSet)this.set).subSet(fromValue, toValue));
        }
        
        @Override
        public SortedSet<E> tailSet(final E fromValue) {
            return new SubSetProxy(((SortedSet)this.set).tailSet(fromValue));
        }
    }
}
