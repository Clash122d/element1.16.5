// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableMapNotification<T, R> extends AbstractFlowableWithUpstream<T, R>
{
    final Function<? super T, ? extends R> onNextMapper;
    final Function<? super Throwable, ? extends R> onErrorMapper;
    final Supplier<? extends R> onCompleteSupplier;
    
    public FlowableMapNotification(final Flowable<T> source, final Function<? super T, ? extends R> onNextMapper, final Function<? super Throwable, ? extends R> onErrorMapper, final Supplier<? extends R> onCompleteSupplier) {
        super(source);
        this.onNextMapper = onNextMapper;
        this.onErrorMapper = onErrorMapper;
        this.onCompleteSupplier = onCompleteSupplier;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        this.source.subscribe(new MapNotificationSubscriber<Object, Object>(s, this.onNextMapper, this.onErrorMapper, this.onCompleteSupplier));
    }
    
    static final class MapNotificationSubscriber<T, R> extends SinglePostCompleteSubscriber<T, R>
    {
        private static final long serialVersionUID = 2757120512858778108L;
        final Function<? super T, ? extends R> onNextMapper;
        final Function<? super Throwable, ? extends R> onErrorMapper;
        final Supplier<? extends R> onCompleteSupplier;
        
        MapNotificationSubscriber(final Subscriber<? super R> actual, final Function<? super T, ? extends R> onNextMapper, final Function<? super Throwable, ? extends R> onErrorMapper, final Supplier<? extends R> onCompleteSupplier) {
            super(actual);
            this.onNextMapper = onNextMapper;
            this.onErrorMapper = onErrorMapper;
            this.onCompleteSupplier = onCompleteSupplier;
        }
        
        @Override
        public void onNext(final T t) {
            R p;
            try {
                p = Objects.requireNonNull((R)this.onNextMapper.apply(t), "The onNext publisher returned is null");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(e);
                return;
            }
            ++this.produced;
            this.downstream.onNext(p);
        }
        
        @Override
        public void onError(final Throwable t) {
            R p;
            try {
                p = Objects.requireNonNull((R)this.onErrorMapper.apply(t), "The onError publisher returned is null");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(new CompositeException(new Throwable[] { t, e }));
                return;
            }
            this.complete(p);
        }
        
        @Override
        public void onComplete() {
            R p;
            try {
                p = Objects.requireNonNull((R)this.onCompleteSupplier.get(), "The onComplete publisher returned is null");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(e);
                return;
            }
            this.complete(p);
        }
    }
}
