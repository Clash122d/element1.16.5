// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntSpliterators;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntSpliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntIterators;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntIterator;
import java.util.function.Predicate;
import java.util.Collection;
import java.util.function.Consumer;
import java.util.Set;
import java.io.Serializable;
import java.util.Iterator;

public final class CharSets
{
    static final int ARRAY_SET_CUTOFF = 4;
    public static final EmptySet EMPTY_SET;
    static final CharSet UNMODIFIABLE_EMPTY_SET;
    
    private CharSets() {
    }
    
    public static CharSet emptySet() {
        return CharSets.EMPTY_SET;
    }
    
    public static CharSet singleton(final char element) {
        return new Singleton(element);
    }
    
    public static CharSet singleton(final Character element) {
        return new Singleton(element);
    }
    
    public static CharSet synchronize(final CharSet s) {
        return new SynchronizedSet(s);
    }
    
    public static CharSet synchronize(final CharSet s, final Object sync) {
        return new SynchronizedSet(s, sync);
    }
    
    public static CharSet unmodifiable(final CharSet s) {
        return new UnmodifiableSet(s);
    }
    
    public static CharSet fromTo(final char from, final char to) {
        return new AbstractCharSet() {
            @Override
            public boolean contains(final char x) {
                return x >= from && x < to;
            }
            
            @Override
            public CharIterator iterator() {
                return CharIterators.fromTo(from, to);
            }
            
            @Override
            public int size() {
                final long size = to - (long)from;
                return (size >= 0L && size <= 2147483647L) ? ((int)size) : Integer.MAX_VALUE;
            }
        };
    }
    
    public static CharSet from(final char from) {
        return new AbstractCharSet() {
            @Override
            public boolean contains(final char x) {
                return x >= from;
            }
            
            @Override
            public CharIterator iterator() {
                return CharIterators.concat(CharIterators.fromTo(from, '\uffff'), CharSets.singleton('\uffff').iterator());
            }
            
            @Override
            public int size() {
                final long size = 65535L - from + 1L;
                return (size >= 0L && size <= 2147483647L) ? ((int)size) : Integer.MAX_VALUE;
            }
        };
    }
    
    public static CharSet to(final char to) {
        return new AbstractCharSet() {
            @Override
            public boolean contains(final char x) {
                return x < to;
            }
            
            @Override
            public CharIterator iterator() {
                return CharIterators.fromTo('\0', to);
            }
            
            @Override
            public int size() {
                final long size = to - 0L;
                return (size >= 0L && size <= 2147483647L) ? ((int)size) : Integer.MAX_VALUE;
            }
        };
    }
    
    static {
        EMPTY_SET = new EmptySet();
        UNMODIFIABLE_EMPTY_SET = unmodifiable(new CharArraySet(CharArrays.EMPTY_ARRAY));
    }
    
    public static class EmptySet extends CharCollections.EmptyCollection implements CharSet, Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected EmptySet() {
        }
        
        @Override
        public boolean remove(final char ok) {
            throw new UnsupportedOperationException();
        }
        
        public Object clone() {
            return CharSets.EMPTY_SET;
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof Set && ((Set)o).isEmpty();
        }
        
        @Deprecated
        @Override
        public boolean rem(final char k) {
            return super.rem(k);
        }
        
        private Object readResolve() {
            return CharSets.EMPTY_SET;
        }
    }
    
    public static class Singleton extends AbstractCharSet implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final char element;
        
        protected Singleton(final char element) {
            this.element = element;
        }
        
        @Override
        public boolean contains(final char k) {
            return k == this.element;
        }
        
        @Override
        public boolean remove(final char k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public CharListIterator iterator() {
            return CharIterators.singleton(this.element);
        }
        
        @Override
        public CharSpliterator spliterator() {
            return CharSpliterators.singleton(this.element);
        }
        
        @Override
        public int size() {
            return 1;
        }
        
        @Override
        public char[] toCharArray() {
            return new char[] { this.element };
        }
        
        @Deprecated
        @Override
        public void forEach(final Consumer<? super Character> action) {
            action.accept(this.element);
        }
        
        @Override
        public boolean addAll(final Collection<? extends Character> c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean removeAll(final Collection<?> c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean retainAll(final Collection<?> c) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public boolean removeIf(final Predicate<? super Character> filter) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void forEach(final CharConsumer action) {
            action.accept(this.element);
        }
        
        @Override
        public boolean addAll(final CharCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean removeAll(final CharCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean retainAll(final CharCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean removeIf(final CharPredicate filter) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public IntIterator intIterator() {
            return IntIterators.singleton(this.element);
        }
        
        @Override
        public IntSpliterator intSpliterator() {
            return IntSpliterators.singleton(this.element);
        }
        
        @Deprecated
        @Override
        public Object[] toArray() {
            return new Object[] { this.element };
        }
        
        public Object clone() {
            return this;
        }
    }
    
    public static class SynchronizedSet extends CharCollections.SynchronizedCollection implements CharSet, Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected SynchronizedSet(final CharSet s, final Object sync) {
            super(s, sync);
        }
        
        protected SynchronizedSet(final CharSet s) {
            super(s);
        }
        
        @Override
        public boolean remove(final char k) {
            synchronized (this.sync) {
                return this.collection.rem(k);
            }
        }
        
        @Deprecated
        @Override
        public boolean rem(final char k) {
            return super.rem(k);
        }
    }
    
    public static class UnmodifiableSet extends CharCollections.UnmodifiableCollection implements CharSet, Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected UnmodifiableSet(final CharSet s) {
            super(s);
        }
        
        @Override
        public boolean remove(final char k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean equals(final Object o) {
            return o == this || this.collection.equals(o);
        }
        
        @Override
        public int hashCode() {
            return this.collection.hashCode();
        }
        
        @Deprecated
        @Override
        public boolean rem(final char k) {
            return super.rem(k);
        }
    }
}
