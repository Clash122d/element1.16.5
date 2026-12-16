// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableFromStream<T> extends Observable<T>
{
    final Stream<T> stream;
    
    public ObservableFromStream(final Stream<T> stream) {
        this.stream = stream;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        subscribeStream(observer, this.stream);
    }
    
    public static <T> void subscribeStream(final Observer<? super T> observer, final Stream<T> stream) {
        Iterator<T> iterator;
        try {
            iterator = stream.iterator();
            if (!iterator.hasNext()) {
                EmptyDisposable.complete(observer);
                closeSafely(stream);
                return;
            }
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptyDisposable.error(ex, observer);
            closeSafely(stream);
            return;
        }
        final StreamDisposable<T> disposable = new StreamDisposable<T>(observer, iterator, stream);
        observer.onSubscribe(disposable);
        disposable.run();
    }
    
    static void closeSafely(final AutoCloseable c) {
        try {
            c.close();
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            RxJavaPlugins.onError(ex);
        }
    }
    
    static final class StreamDisposable<T> implements QueueDisposable<T>
    {
        final Observer<? super T> downstream;
        Iterator<T> iterator;
        AutoCloseable closeable;
        volatile boolean disposed;
        boolean once;
        boolean outputFused;
        
        StreamDisposable(final Observer<? super T> downstream, final Iterator<T> iterator, final AutoCloseable closeable) {
            this.downstream = downstream;
            this.iterator = iterator;
            this.closeable = closeable;
        }
        
        @Override
        public void dispose() {
            this.disposed = true;
            this.run();
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
        
        @Override
        public int requestFusion(final int mode) {
            if ((mode & 0x1) != 0x0) {
                this.outputFused = true;
                return 1;
            }
            return 0;
        }
        
        @Override
        public boolean offer(@NonNull final T value) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean offer(@NonNull final T v1, @NonNull final T v2) {
            throw new UnsupportedOperationException();
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.iterator == null) {
                return null;
            }
            if (!this.once) {
                this.once = true;
            }
            else if (!this.iterator.hasNext()) {
                this.clear();
                return null;
            }
            return Objects.requireNonNull(this.iterator.next(), "The Stream's Iterator.next() returned a null value");
        }
        
        @Override
        public boolean isEmpty() {
            final Iterator<T> it = this.iterator;
            if (it != null) {
                if (!this.once || it.hasNext()) {
                    return false;
                }
                this.clear();
            }
            return true;
        }
        
        @Override
        public void clear() {
            this.iterator = null;
            final AutoCloseable c = this.closeable;
            this.closeable = null;
            if (c != null) {
                ObservableFromStream.closeSafely(c);
            }
        }
        
        public void run() {
            if (this.outputFused) {
                return;
            }
            final Iterator<T> iterator = this.iterator;
            final Observer<? super T> downstream = this.downstream;
            while (!this.disposed) {
                T next;
                try {
                    next = Objects.requireNonNull(iterator.next(), "The Stream's Iterator.next returned a null value");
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
                downstream.onNext(next);
                if (this.disposed) {
                    continue;
                }
                try {
                    if (iterator.hasNext()) {
                        continue;
                    }
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    downstream.onError(ex);
                    this.disposed = true;
                    continue;
                }
                downstream.onComplete();
                this.disposed = true;
            }
            this.clear();
        }
    }
}
