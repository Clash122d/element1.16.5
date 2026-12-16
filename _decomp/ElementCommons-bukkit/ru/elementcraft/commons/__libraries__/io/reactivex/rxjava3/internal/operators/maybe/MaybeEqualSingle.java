// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class MaybeEqualSingle<T> extends Single<Boolean>
{
    final MaybeSource<? extends T> source1;
    final MaybeSource<? extends T> source2;
    final BiPredicate<? super T, ? super T> isEqual;
    
    public MaybeEqualSingle(final MaybeSource<? extends T> source1, final MaybeSource<? extends T> source2, final BiPredicate<? super T, ? super T> isEqual) {
        this.source1 = source1;
        this.source2 = source2;
        this.isEqual = isEqual;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super Boolean> observer) {
        final EqualCoordinator<T> parent = new EqualCoordinator<T>(observer, this.isEqual);
        observer.onSubscribe(parent);
        parent.subscribe(this.source1, this.source2);
    }
    
    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable
    {
        final SingleObserver<? super Boolean> downstream;
        final EqualObserver<T> observer1;
        final EqualObserver<T> observer2;
        final BiPredicate<? super T, ? super T> isEqual;
        
        EqualCoordinator(final SingleObserver<? super Boolean> actual, final BiPredicate<? super T, ? super T> isEqual) {
            super(2);
            this.downstream = actual;
            this.isEqual = isEqual;
            this.observer1 = new EqualObserver<T>(this);
            this.observer2 = new EqualObserver<T>(this);
        }
        
        void subscribe(final MaybeSource<? extends T> source1, final MaybeSource<? extends T> source2) {
            source1.subscribe(this.observer1);
            source2.subscribe(this.observer2);
        }
        
        @Override
        public void dispose() {
            this.observer1.dispose();
            this.observer2.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.observer1.get());
        }
        
        void done() {
            if (this.decrementAndGet() == 0) {
                final Object o1 = this.observer1.value;
                final Object o2 = this.observer2.value;
                if (o1 != null && o2 != null) {
                    boolean b;
                    try {
                        b = this.isEqual.test((Object)o1, (Object)o2);
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.downstream.onError(ex);
                        return;
                    }
                    this.downstream.onSuccess(b);
                }
                else {
                    this.downstream.onSuccess(o1 == null && o2 == null);
                }
            }
        }
        
        void error(final EqualObserver<T> sender, final Throwable ex) {
            if (this.getAndSet(0) > 0) {
                if (sender == this.observer1) {
                    this.observer2.dispose();
                }
                else {
                    this.observer1.dispose();
                }
                this.downstream.onError(ex);
            }
            else {
                RxJavaPlugins.onError(ex);
            }
        }
    }
    
    static final class EqualObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>
    {
        private static final long serialVersionUID = -3031974433025990931L;
        final EqualCoordinator<T> parent;
        Object value;
        
        EqualObserver(final EqualCoordinator<T> parent) {
            this.parent = parent;
        }
        
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onSuccess(final T value) {
            this.value = value;
            this.parent.done();
        }
        
        @Override
        public void onError(final Throwable e) {
            this.parent.error(this, e);
        }
        
        @Override
        public void onComplete() {
            this.parent.done();
        }
    }
}
