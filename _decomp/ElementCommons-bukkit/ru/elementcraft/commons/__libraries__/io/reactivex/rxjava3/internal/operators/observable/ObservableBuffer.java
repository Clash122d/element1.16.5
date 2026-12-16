// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import java.util.Collection;

public final class ObservableBuffer<T, U extends Collection<? super T>> extends AbstractObservableWithUpstream<T, U>
{
    final int count;
    final int skip;
    final Supplier<U> bufferSupplier;
    
    public ObservableBuffer(final ObservableSource<T> source, final int count, final int skip, final Supplier<U> bufferSupplier) {
        super(source);
        this.count = count;
        this.skip = skip;
        this.bufferSupplier = bufferSupplier;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super U> t) {
        if (this.skip == this.count) {
            final BufferExactObserver<T, U> bes = new BufferExactObserver<T, U>(t, this.count, this.bufferSupplier);
            if (bes.createBuffer()) {
                this.source.subscribe(bes);
            }
        }
        else {
            this.source.subscribe(new BufferSkipObserver<Object, Object>(t, this.count, this.skip, this.bufferSupplier));
        }
    }
    
    static final class BufferExactObserver<T, U extends Collection<? super T>> implements Observer<T>, Disposable
    {
        final Observer<? super U> downstream;
        final int count;
        final Supplier<U> bufferSupplier;
        U buffer;
        int size;
        Disposable upstream;
        
        BufferExactObserver(final Observer<? super U> actual, final int count, final Supplier<U> bufferSupplier) {
            this.downstream = actual;
            this.count = count;
            this.bufferSupplier = bufferSupplier;
        }
        
        boolean createBuffer() {
            U b;
            try {
                b = Objects.requireNonNull(this.bufferSupplier.get(), "Empty buffer supplied");
            }
            catch (final Throwable t) {
                Exceptions.throwIfFatal(t);
                this.buffer = null;
                if (this.upstream == null) {
                    EmptyDisposable.error(t, this.downstream);
                }
                else {
                    this.upstream.dispose();
                    this.downstream.onError(t);
                }
                return false;
            }
            this.buffer = b;
            return true;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        @Override
        public void onNext(final T t) {
            final U b = this.buffer;
            if (b != null) {
                b.add(t);
                if (++this.size >= this.count) {
                    this.downstream.onNext(b);
                    this.size = 0;
                    this.createBuffer();
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.buffer = null;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            final U b = this.buffer;
            if (b != null) {
                this.buffer = null;
                if (!b.isEmpty()) {
                    this.downstream.onNext(b);
                }
                this.downstream.onComplete();
            }
        }
    }
    
    static final class BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -8223395059921494546L;
        final Observer<? super U> downstream;
        final int count;
        final int skip;
        final Supplier<U> bufferSupplier;
        Disposable upstream;
        final ArrayDeque<U> buffers;
        long index;
        
        BufferSkipObserver(final Observer<? super U> actual, final int count, final int skip, final Supplier<U> bufferSupplier) {
            this.downstream = actual;
            this.count = count;
            this.skip = skip;
            this.bufferSupplier = bufferSupplier;
            this.buffers = new ArrayDeque<U>();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        @Override
        public void onNext(final T t) {
            if (this.index++ % this.skip == 0L) {
                U b;
                try {
                    b = ExceptionHelper.nullCheck(this.bufferSupplier.get(), "The bufferSupplier returned a null Collection.");
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.buffers.clear();
                    this.upstream.dispose();
                    this.downstream.onError(e);
                    return;
                }
                this.buffers.offer(b);
            }
            final Iterator<U> it = this.buffers.iterator();
            while (it.hasNext()) {
                final U b2 = it.next();
                b2.add(t);
                if (this.count <= b2.size()) {
                    it.remove();
                    this.downstream.onNext(b2);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.buffers.clear();
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            while (!this.buffers.isEmpty()) {
                this.downstream.onNext(this.buffers.poll());
            }
            this.downstream.onComplete();
        }
    }
}
