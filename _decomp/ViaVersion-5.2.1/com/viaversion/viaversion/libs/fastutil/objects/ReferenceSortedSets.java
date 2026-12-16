// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.fastutil.objects;

import java.util.Spliterator;
import java.util.SortedSet;
import java.util.NoSuchElementException;
import java.io.Serializable;
import java.util.Comparator;

public final class ReferenceSortedSets
{
    public static final EmptySet EMPTY_SET;
    
    private ReferenceSortedSets() {
    }
    
    public static <K> ReferenceSortedSet<K> emptySet() {
        return ReferenceSortedSets.EMPTY_SET;
    }
    
    public static <K> ReferenceSortedSet<K> singleton(final K element) {
        return new Singleton<K>(element);
    }
    
    public static <K> ReferenceSortedSet<K> singleton(final K element, final Comparator<? super K> comparator) {
        return new Singleton<K>(element, comparator);
    }
    
    public static <K> ReferenceSortedSet<K> synchronize(final ReferenceSortedSet<K> s) {
        return (ReferenceSortedSet<K>)new ReferenceSortedSets.SynchronizedSortedSet((ReferenceSortedSet)s);
    }
    
    public static <K> ReferenceSortedSet<K> synchronize(final ReferenceSortedSet<K> s, final Object sync) {
        return (ReferenceSortedSet<K>)new ReferenceSortedSets.SynchronizedSortedSet((ReferenceSortedSet)s, sync);
    }
    
    public static <K> ReferenceSortedSet<K> unmodifiable(final ReferenceSortedSet<K> s) {
        return (ReferenceSortedSet<K>)new ReferenceSortedSets.UnmodifiableSortedSet((ReferenceSortedSet)s);
    }
    
    static {
        EMPTY_SET = new EmptySet();
    }
    
    public static class EmptySet<K> extends ReferenceSets.EmptySet<K> implements ReferenceSortedSet<K>, Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected EmptySet() {
        }
        
        @Override
        public ObjectBidirectionalIterator<K> iterator(final K from) {
            return ObjectIterators.EMPTY_ITERATOR;
        }
        
        @Override
        public ReferenceSortedSet<K> subSet(final K from, final K to) {
            return ReferenceSortedSets.EMPTY_SET;
        }
        
        @Override
        public ReferenceSortedSet<K> headSet(final K from) {
            return ReferenceSortedSets.EMPTY_SET;
        }
        
        @Override
        public ReferenceSortedSet<K> tailSet(final K to) {
            return ReferenceSortedSets.EMPTY_SET;
        }
        
        @Override
        public K first() {
            throw new NoSuchElementException();
        }
        
        @Override
        public K last() {
            throw new NoSuchElementException();
        }
        
        @Override
        public Comparator<? super K> comparator() {
            return null;
        }
        
        @Override
        public Object clone() {
            return ReferenceSortedSets.EMPTY_SET;
        }
        
        private Object readResolve() {
            return ReferenceSortedSets.EMPTY_SET;
        }
    }
    
    public static class Singleton<K> extends ReferenceSets.Singleton<K> implements ReferenceSortedSet<K>, Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        final Comparator<? super K> comparator;
        
        protected Singleton(final K element, final Comparator<? super K> comparator) {
            super(element);
            this.comparator = comparator;
        }
        
        Singleton(final K element) {
            this(element, null);
        }
        
        final int compare(final K k1, final K k2) {
            return (this.comparator == null) ? ((Comparable)k1).compareTo(k2) : this.comparator.compare((Object)k1, (Object)k2);
        }
        
        @Override
        public ObjectBidirectionalIterator<K> iterator(final K from) {
            final ObjectBidirectionalIterator<K> i = this.iterator();
            if (this.compare(this.element, from) <= 0) {
                i.next();
            }
            return i;
        }
        
        @Override
        public Comparator<? super K> comparator() {
            return this.comparator;
        }
        
        @Override
        public ObjectSpliterator<K> spliterator() {
            return ObjectSpliterators.singleton(this.element, this.comparator);
        }
        
        @Override
        public ReferenceSortedSet<K> subSet(final K from, final K to) {
            if (this.compare(from, this.element) <= 0 && this.compare(this.element, to) < 0) {
                return this;
            }
            return ReferenceSortedSets.EMPTY_SET;
        }
        
        @Override
        public ReferenceSortedSet<K> headSet(final K to) {
            if (this.compare(this.element, to) < 0) {
                return this;
            }
            return ReferenceSortedSets.EMPTY_SET;
        }
        
        @Override
        public ReferenceSortedSet<K> tailSet(final K from) {
            if (this.compare(from, this.element) <= 0) {
                return this;
            }
            return ReferenceSortedSets.EMPTY_SET;
        }
        
        @Override
        public K first() {
            return this.element;
        }
        
        @Override
        public K last() {
            return this.element;
        }
    }
}
