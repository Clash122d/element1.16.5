// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Notification;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class MaybeDematerialize<T, R> extends AbstractMaybeWithUpstream<T, R>
{
    final Function<? super T, Notification<R>> selector;
    
    public MaybeDematerialize(final Maybe<T> source, final Function<? super T, Notification<R>> selector) {
        super(source);
        this.selector = selector;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super R> observer) {
        this.source.subscribe(new DematerializeObserver<Object, Object>(observer, (Function<? super T, Notification<?>>)this.selector));
    }
    
    static final class DematerializeObserver<T, R> implements MaybeObserver<T>, Disposable
    {
        final MaybeObserver<? super R> downstream;
        final Function<? super T, Notification<R>> selector;
        Disposable upstream;
        
        DematerializeObserver(final MaybeObserver<? super R> downstream, final Function<? super T, Notification<R>> selector) {
            this.downstream = downstream;
            this.selector = selector;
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
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(final T t) {
            Notification<R> notification;
            try {
                notification = Objects.requireNonNull(this.selector.apply(t), "The selector returned a null Notification");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(ex);
                return;
            }
            if (notification.isOnNext()) {
                this.downstream.onSuccess(notification.getValue());
            }
            else if (notification.isOnComplete()) {
                this.downstream.onComplete();
            }
            else {
                this.downstream.onError(notification.getError());
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
    }
}
