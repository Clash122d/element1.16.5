// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.util.stream.DoubleStream;
import java.util.stream.Stream;
import java.util.Iterator;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleSpliterators;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleSpliterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleIterators;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleIterator;
import java.util.function.Predicate;
import java.util.Collection;
import java.util.function.Consumer;
import java.util.Set;
import java.io.Serializable;

public final class FloatSets
{
    static final int ARRAY_SET_CUTOFF = 4;
    public static final EmptySet EMPTY_SET;
    static final FloatSet UNMODIFIABLE_EMPTY_SET;
    
    private FloatSets() {
    }
    
    public static FloatSet emptySet() {
        return FloatSets.EMPTY_SET;
    }
    
    public static FloatSet singleton(final float element) {
        return new Singleton(element);
    }
    
    public static FloatSet singleton(final Float element) {
        return new Singleton(element);
    }
    
    public static FloatSet synchronize(final FloatSet s) {
        return new SynchronizedSet(s);
    }
    
    public static FloatSet synchronize(final FloatSet s, final Object sync) {
        return new SynchronizedSet(s, sync);
    }
    
    public static FloatSet unmodifiable(final FloatSet s) {
        return new UnmodifiableSet(s);
    }
    
    static {
        EMPTY_SET = new EmptySet();
        UNMODIFIABLE_EMPTY_SET = unmodifiable(new FloatArraySet(FloatArrays.EMPTY_ARRAY));
    }
    
    public static class EmptySet extends FloatCollections.EmptyCollection implements FloatSet, Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected EmptySet() {
        }
        
        @Override
        public boolean remove(final float ok) {
            throw new UnsupportedOperationException();
        }
        
        public Object clone() {
            return FloatSets.EMPTY_SET;
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof Set && ((Set)o).isEmpty();
        }
        
        @Deprecated
        @Override
        public boolean rem(final float k) {
            return super.rem(k);
        }
        
        private Object readResolve() {
            return FloatSets.EMPTY_SET;
        }
    }
    
    public static class Singleton extends AbstractFloatSet implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final float element;
        
        protected Singleton(final float element) {
            this.element = element;
        }
        
        @Override
        public boolean contains(final float k) {
            return Float.floatToIntBits(k) == Float.floatToIntBits(this.element);
        }
        
        @Override
        public boolean remove(final float k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public FloatListIterator iterator() {
            return FloatIterators.singleton(this.element);
        }
        
        @Override
        public FloatSpliterator spliterator() {
            return FloatSpliterators.singleton(this.element);
        }
        
        @Override
        public int size() {
            return 1;
        }
        
        @Override
        public float[] toFloatArray() {
            return new float[] { this.element };
        }
        
        @Deprecated
        @Override
        public void forEach(final Consumer<? super Float> action) {
            action.accept(this.element);
        }
        
        @Override
        public boolean addAll(final Collection<? extends Float> c) {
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
        public boolean removeIf(final Predicate<? super Float> filter) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void forEach(final FloatConsumer action) {
            action.accept(this.element);
        }
        
        @Override
        public boolean addAll(final FloatCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean removeAll(final FloatCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean retainAll(final FloatCollection c) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean removeIf(final FloatPredicate filter) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public DoubleIterator doubleIterator() {
            return DoubleIterators.singleton(this.element);
        }
        
        @Override
        public DoubleSpliterator doubleSpliterator() {
            return DoubleSpliterators.singleton(this.element);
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
    
    public static class SynchronizedSet extends FloatCollections.SynchronizedCollection implements FloatSet, Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected SynchronizedSet(final FloatSet s, final Object sync) {
            super(s, sync);
        }
        
        protected SynchronizedSet(final FloatSet s) {
            super(s);
        }
        
        @Override
        public boolean remove(final float k) {
            synchronized (this.sync) {
                return this.collection.rem(k);
            }
        }
        
        @Deprecated
        @Override
        public boolean rem(final float k) {
            return super.rem(k);
        }
    }
    
    public static class UnmodifiableSet extends FloatCollections.UnmodifiableCollection implements FloatSet, Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected UnmodifiableSet(final FloatSet s) {
            super(s);
        }
        
        @Override
        public boolean remove(final float k) {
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
        public boolean rem(final float k) {
            return super.rem(k);
        }
    }
}
