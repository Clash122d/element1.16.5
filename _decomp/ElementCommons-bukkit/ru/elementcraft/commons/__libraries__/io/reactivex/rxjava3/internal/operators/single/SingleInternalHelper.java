// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;

public final class SingleInternalHelper
{
    private SingleInternalHelper() {
        throw new IllegalStateException("No instances!");
    }
    
    public static Supplier<NoSuchElementException> emptyThrower() {
        return NoSuchElementSupplier.INSTANCE;
    }
    
    public static <T> Function<SingleSource<? extends T>, Publisher<? extends T>> toFlowable() {
        return (Function<SingleSource<? extends T>, Publisher<? extends T>>)ToFlowable.INSTANCE;
    }
    
    public static <T> Iterable<? extends Flowable<T>> iterableToFlowable(final Iterable<? extends SingleSource<? extends T>> sources) {
        return (Iterable<? extends Flowable<T>>)new ToFlowableIterable(sources);
    }
    
    enum NoSuchElementSupplier implements Supplier<NoSuchElementException>
    {
        INSTANCE;
        
        @Override
        public NoSuchElementException get() {
            return new NoSuchElementException();
        }
    }
    
    enum ToFlowable implements Function<SingleSource, Publisher>
    {
        INSTANCE;
        
        @Override
        public Publisher apply(final SingleSource v) {
            return new SingleToFlowable(v);
        }
    }
    
    static final class ToFlowableIterator<T> implements Iterator<Flowable<T>>
    {
        private final Iterator<? extends SingleSource<? extends T>> sit;
        
        ToFlowableIterator(final Iterator<? extends SingleSource<? extends T>> sit) {
            this.sit = sit;
        }
        
        @Override
        public boolean hasNext() {
            return this.sit.hasNext();
        }
        
        @Override
        public Flowable<T> next() {
            return new SingleToFlowable<T>((SingleSource<? extends T>)this.sit.next());
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
    
    static final class ToFlowableIterable<T> implements Iterable<Flowable<T>>
    {
        private final Iterable<? extends SingleSource<? extends T>> sources;
        
        ToFlowableIterable(final Iterable<? extends SingleSource<? extends T>> sources) {
            this.sources = sources;
        }
        
        @Override
        public Iterator<Flowable<T>> iterator() {
            return new ToFlowableIterator<T>(this.sources.iterator());
        }
    }
}
