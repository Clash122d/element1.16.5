// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class MaybeFlattenStreamAsObservable<T, R> extends Observable<R>
{
    final Maybe<T> source;
    final Function<? super T, ? extends Stream<? extends R>> mapper;
    
    public MaybeFlattenStreamAsObservable(final Maybe<T> source, final Function<? super T, ? extends Stream<? extends R>> mapper) {
        this.source = source;
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(@NonNull final Observer<? super R> s) {
        this.source.subscribe(new FlattenStreamMultiObserver<Object, Object>(s, this.mapper));
    }
    
    static final class FlattenStreamMultiObserver<T, R> extends BasicIntQueueDisposable<R> implements MaybeObserver<T>, SingleObserver<T>
    {
        private static final long serialVersionUID = 7363336003027148283L;
        final Observer<? super R> downstream;
        final Function<? super T, ? extends Stream<? extends R>> mapper;
        Disposable upstream;
        volatile Iterator<? extends R> iterator;
        AutoCloseable close;
        boolean once;
        volatile boolean disposed;
        boolean outputFused;
        
        FlattenStreamMultiObserver(final Observer<? super R> downstream, final Function<? super T, ? extends Stream<? extends R>> mapper) {
            this.downstream = downstream;
            this.mapper = mapper;
        }
        
        @Override
        public void onSubscribe(@NonNull final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(@NonNull final T t) {
            try {
                final Stream<? extends R> stream = Objects.requireNonNull((Stream<? extends R>)this.mapper.apply(t), "The mapper returned a null Stream");
                final Iterator<? extends R> iterator = stream.iterator();
                final AutoCloseable c = stream;
                if (!iterator.hasNext()) {
                    this.downstream.onComplete();
                    this.close(c);
                    return;
                }
                this.iterator = iterator;
                this.close = stream;
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(ex);
                return;
            }
            this.drain();
        }
        
        @Override
        public void onError(@NonNull final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void dispose() {
            this.disposed = true;
            this.upstream.dispose();
            if (!this.outputFused) {
                this.drain();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
        
        @Override
        public int requestFusion(final int mode) {
            if ((mode & 0x2) != 0x0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }
        
        @Nullable
        @Override
        public R poll() throws Throwable {
            final Iterator<? extends R> it = this.iterator;
            if (it != null) {
                if (this.once) {
                    if (!it.hasNext()) {
                        this.clear();
                        return null;
                    }
                }
                else {
                    this.once = true;
                }
                return (R)it.next();
            }
            return null;
        }
        
        @Override
        public boolean isEmpty() {
            final Iterator<? extends R> it = this.iterator;
            if (it != null) {
                if (!this.once) {
                    return false;
                }
                if (it.hasNext()) {
                    return false;
                }
                this.clear();
            }
            return true;
        }
        
        @Override
        public void clear() {
            this.iterator = null;
            final AutoCloseable close = this.close;
            this.close = null;
            this.close(close);
        }
        
        void close(final AutoCloseable c) {
            try {
                if (c != null) {
                    c.close();
                }
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                RxJavaPlugins.onError(ex);
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Observer<? super R> downstream = this.downstream;
            final Iterator<? extends R> it = this.iterator;
            while (true) {
                if (this.disposed) {
                    this.clear();
                }
                else if (this.outputFused) {
                    downstream.onNext(null);
                    downstream.onComplete();
                }
                else {
                    R item;
                    try {
                        item = (R)it.next();
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        downstream.onError(ex);
                        this.disposed = true;
                        continue;
                    }
                    if (this.disposed) {
                        continue;
                    }
                    downstream.onNext(item);
                    if (this.disposed) {
                        continue;
                    }
                    boolean has;
                    try {
                        has = it.hasNext();
                    }
                    catch (final Throwable ex2) {
                        Exceptions.throwIfFatal(ex2);
                        downstream.onError(ex2);
                        this.disposed = true;
                        continue;
                    }
                    if (this.disposed) {
                        continue;
                    }
                    if (!has) {
                        downstream.onComplete();
                        this.disposed = true;
                        continue;
                    }
                    continue;
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    break;
                }
            }
        }
    }
}
