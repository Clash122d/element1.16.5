// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BasicQueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class MaybeFlatMapIterableObservable<T, R> extends Observable<R>
{
    final MaybeSource<T> source;
    final Function<? super T, ? extends Iterable<? extends R>> mapper;
    
    public MaybeFlatMapIterableObservable(final MaybeSource<T> source, final Function<? super T, ? extends Iterable<? extends R>> mapper) {
        this.source = source;
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super R> observer) {
        this.source.subscribe(new FlatMapIterableObserver<Object, Object>(observer, this.mapper));
    }
    
    static final class FlatMapIterableObserver<T, R> extends BasicQueueDisposable<R> implements MaybeObserver<T>
    {
        final Observer<? super R> downstream;
        final Function<? super T, ? extends Iterable<? extends R>> mapper;
        Disposable upstream;
        volatile Iterator<? extends R> it;
        volatile boolean cancelled;
        boolean outputFused;
        
        FlatMapIterableObserver(final Observer<? super R> actual, final Function<? super T, ? extends Iterable<? extends R>> mapper) {
            this.downstream = actual;
            this.mapper = mapper;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(final T value) {
            final Observer<? super R> a = this.downstream;
            Iterator<? extends R> iterator;
            boolean has;
            try {
                iterator = ((Iterable)this.mapper.apply(value)).iterator();
                has = iterator.hasNext();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                a.onError(ex);
                return;
            }
            if (!has) {
                a.onComplete();
                return;
            }
            this.it = iterator;
            if (this.outputFused) {
                a.onNext(null);
                a.onComplete();
                return;
            }
            while (!this.cancelled) {
                R v;
                try {
                    v = (R)iterator.next();
                }
                catch (final Throwable ex2) {
                    Exceptions.throwIfFatal(ex2);
                    a.onError(ex2);
                    return;
                }
                a.onNext(v);
                if (this.cancelled) {
                    return;
                }
                boolean b;
                try {
                    b = iterator.hasNext();
                }
                catch (final Throwable ex3) {
                    Exceptions.throwIfFatal(ex3);
                    a.onError(ex3);
                    return;
                }
                if (!b) {
                    a.onComplete();
                }
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        @Override
        public int requestFusion(final int mode) {
            if ((mode & 0x2) != 0x0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }
        
        @Override
        public void clear() {
            this.it = null;
        }
        
        @Override
        public boolean isEmpty() {
            return this.it == null;
        }
        
        @Nullable
        @Override
        public R poll() {
            final Iterator<? extends R> iterator = this.it;
            if (iterator != null) {
                final R v = Objects.requireNonNull((R)iterator.next(), "The iterator returned a null value");
                if (!iterator.hasNext()) {
                    this.it = null;
                }
                return v;
            }
            return null;
        }
    }
}
