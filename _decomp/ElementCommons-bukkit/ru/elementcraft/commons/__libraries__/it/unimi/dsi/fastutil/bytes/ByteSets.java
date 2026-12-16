// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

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

public final class ByteSets
{
    static final int ARRAY_SET_CUTOFF = 4;
    public static final EmptySet EMPTY_SET;
    static final ByteSet UNMODIFIABLE_EMPTY_SET;
    
    private ByteSets() {
    }
    
    public static ByteSet emptySet() {
        return ByteSets.EMPTY_SET;
    }
    
    public static ByteSet singleton(final byte element) {
        return new Singleton(element);
    }
    
    public static ByteSet singleton(final Byte element) {
        return new Singleton(element);
    }
    
    public static ByteSet synchronize(final ByteSet s) {
        return new SynchronizedSet(s);
    }
    
    public static ByteSet synchronize(final ByteSet s, final Object sync) {
        return new SynchronizedSet(s, sync);
    }
    
    public static ByteSet unmodifiable(final ByteSet s) {
        return new UnmodifiableSet(s);
    }
    
    public static ByteSet fromTo(final byte from, final byte to) {
        return new AbstractByteSet() {
            @Override
            public boolean contains(final byte x) {
                return x >= from && x < to;
            }
            
            @Override
            public ByteIterator iterator() {
                return ByteIterators.fromTo(from, to);
            }
            
            @Override
            public int size() {
                final long size = to - (long)from;
                return (size >= 0L && size <= 2147483647L) ? ((int)size) : Integer.MAX_VALUE;
            }
        };
    }
    
    public static ByteSet from(final byte from) {
        return new AbstractByteSet() {
            @Override
            public boolean contains(final byte x) {
                return x >= from;
            }
            
            @Override
            public ByteIterator iterator() {
                return ByteIterators.concat(ByteIterators.fromTo(from, (byte)127), ByteSets.singleton((byte)127).iterator());
            }
            
            @Override
            public int size() {
                final long size = 127L - from + 1L;
                return (size >= 0L && size <= 2147483647L) ? ((int)size) : Integer.MAX_VALUE;
            }
        };
    }
    
    public static ByteSet to(final byte to) {
        return new AbstractByteSet() {
            @Override
            public boolean contains(final byte x) {
                return x < to;
            }
            
            @Override
            public ByteIterator iterator() {
                return ByteIterators.fromTo((byte)(-128), to);
            }
            
            @Override
            public int size() {
                final long size = to + 128L;
                return (size >= 0L && size <= 2147483647L) ? ((int)size) : Integer.MAX_VALUE;
            }
        };
    }
    
    static {
        EMPTY_SET = new EmptySet();
        UNMODIFIABLE_EMPTY_SET = unmodifiable(new ByteArraySet(ByteArrays.EMPTY_ARRAY));
    }
    
    public static class EmptySet extends ByteCollections.EmptyCollection implements ByteSet, Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected EmptySet() {
        }
        
        @Override
        public boolean remove(final byte ok) {
            throw new UnsupportedOperationException();
        }
        
        public Object clone() {
            return ByteSets.EMPTY_SET;
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof Set && ((Set)o).isEmpty();
        }
        
        @Deprecated
        @Override
        public boolean rem(final byte k) {
            return super.rem(k);
        }
        
        private Object readResolve() {
            return ByteSets.EMPTY_SET;
        }
    }
    
    public static class Singleton extends AbstractByteSet implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final byte element;
        
        protected Singleton(final byte element) {
            this.element = element;
        }
        
        @Override
        public boolean contains(final byte k) {
            return k == this.element;
        }
        
        @Override
        public boolean remove(final byte k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public ByteListIterator iterator() {
            return ByteIterators.singleton(this.element);
        }
        
        @Override
        public ByteSpliterator spliterator() {
            return ByteSpliterators.singleton(this.element);
        }
        
        @Override
        public int size() {
            return 1;
        }
        
        @Override
        public byte[] toByteArray() {
            return new byte[] { this.element };
        }
        
        @Deprecated
        @Override
        public void forEach(final Consumer<? super Byte> action) {
            action.accept(this.element);
        }
        
        @Override
        public boolean addAll(final Collection<? extends Byte> c) {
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
        public boolean removeIf(final Predicate<? super Byte> filter) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void forEach(final ByteConsumer action) {
            action.accept(this.element);
        }
        
        @Override
        public boolean addAll(final ByteCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean removeAll(final ByteCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean retainAll(final ByteCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean removeIf(final BytePredicate filter) {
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
    
    public static class SynchronizedSet extends ByteCollections.SynchronizedCollection implements ByteSet, Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected SynchronizedSet(final ByteSet s, final Object sync) {
            super(s, sync);
        }
        
        protected SynchronizedSet(final ByteSet s) {
            super(s);
        }
        
        @Override
        public boolean remove(final byte k) {
            synchronized (this.sync) {
                return this.collection.rem(k);
            }
        }
        
        @Deprecated
        @Override
        public boolean rem(final byte k) {
            return super.rem(k);
        }
    }
    
    public static class UnmodifiableSet extends ByteCollections.UnmodifiableCollection implements ByteSet, Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected UnmodifiableSet(final ByteSet s) {
            super(s);
        }
        
        @Override
        public boolean remove(final byte k) {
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
        public boolean rem(final byte k) {
            return super.rem(k);
        }
    }
}
