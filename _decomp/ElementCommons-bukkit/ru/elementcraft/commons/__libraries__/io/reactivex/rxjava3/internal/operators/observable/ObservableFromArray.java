// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BasicQueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableFromArray<T> extends Observable<T>
{
    final T[] array;
    
    public ObservableFromArray(final T[] array) {
        this.array = array;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        final FromArrayDisposable<T> d = new FromArrayDisposable<T>(observer, this.array);
        observer.onSubscribe(d);
        if (d.fusionMode) {
            return;
        }
        d.run();
    }
    
    static final class FromArrayDisposable<T> extends BasicQueueDisposable<T>
    {
        final Observer<? super T> downstream;
        final T[] array;
        int index;
        boolean fusionMode;
        volatile boolean disposed;
        
        FromArrayDisposable(final Observer<? super T> actual, final T[] array) {
            this.downstream = actual;
            this.array = array;
        }
        
        @Override
        public int requestFusion(final int mode) {
            if ((mode & 0x1) != 0x0) {
                this.fusionMode = true;
                return 1;
            }
            return 0;
        }
        
        @Nullable
        @Override
        public T poll() {
            final int i = this.index;
            final T[] a = this.array;
            if (i != a.length) {
                this.index = i + 1;
                return Objects.requireNonNull(a[i], "The array element is null");
            }
            return null;
        }
        
        @Override
        public boolean isEmpty() {
            return this.index == this.array.length;
        }
        
        @Override
        public void clear() {
            this.index = this.array.length;
        }
        
        @Override
        public void dispose() {
            this.disposed = true;
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
        
        void run() {
            final T[] a = this.array;
            for (int n = a.length, i = 0; i < n && !this.isDisposed(); ++i) {
                final T value = a[i];
                if (value == null) {
                    this.downstream.onError(new NullPointerException("The element at index " + i + " is null"));
                    return;
                }
                this.downstream.onNext(value);
            }
            if (!this.isDisposed()) {
                this.downstream.onComplete();
            }
        }
    }
}
