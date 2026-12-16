// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Notification;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class ObservableDematerialize<T, R> extends AbstractObservableWithUpstream<T, R>
{
    final Function<? super T, ? extends Notification<R>> selector;
    
    public ObservableDematerialize(final ObservableSource<T> source, final Function<? super T, ? extends Notification<R>> selector) {
        super(source);
        this.selector = selector;
    }
    
    public void subscribeActual(final Observer<? super R> observer) {
        this.source.subscribe(new DematerializeObserver<Object, Object>(observer, this.selector));
    }
    
    static final class DematerializeObserver<T, R> implements Observer<T>, Disposable
    {
        final Observer<? super R> downstream;
        final Function<? super T, ? extends Notification<R>> selector;
        boolean done;
        Disposable upstream;
        
        DematerializeObserver(final Observer<? super R> downstream, final Function<? super T, ? extends Notification<R>> selector) {
            this.downstream = downstream;
            this.selector = selector;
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
        public void onNext(final T item) {
            if (this.done) {
                if (item instanceof Notification) {
                    final Notification<?> notification = (Notification<?>)item;
                    if (notification.isOnError()) {
                        RxJavaPlugins.onError(notification.getError());
                    }
                }
                return;
            }
            Notification<R> notification2;
            try {
                notification2 = Objects.requireNonNull((Notification<R>)this.selector.apply(item), "The selector returned a null Notification");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.dispose();
                this.onError(ex);
                return;
            }
            if (notification2.isOnError()) {
                this.upstream.dispose();
                this.onError(notification2.getError());
            }
            else if (notification2.isOnComplete()) {
                this.upstream.dispose();
                this.onComplete();
            }
            else {
                this.downstream.onNext(notification2.getValue());
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
        }
    }
}
