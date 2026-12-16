// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableMapNotification<T, R> extends AbstractObservableWithUpstream<T, ObservableSource<? extends R>>
{
    final Function<? super T, ? extends ObservableSource<? extends R>> onNextMapper;
    final Function<? super Throwable, ? extends ObservableSource<? extends R>> onErrorMapper;
    final Supplier<? extends ObservableSource<? extends R>> onCompleteSupplier;
    
    public ObservableMapNotification(final ObservableSource<T> source, final Function<? super T, ? extends ObservableSource<? extends R>> onNextMapper, final Function<? super Throwable, ? extends ObservableSource<? extends R>> onErrorMapper, final Supplier<? extends ObservableSource<? extends R>> onCompleteSupplier) {
        super(source);
        this.onNextMapper = onNextMapper;
        this.onErrorMapper = onErrorMapper;
        this.onCompleteSupplier = onCompleteSupplier;
    }
    
    public void subscribeActual(final Observer<? super ObservableSource<? extends R>> t) {
        this.source.subscribe(new MapNotificationObserver<Object, Object>((Observer<? super ObservableSource<?>>)t, this.onNextMapper, this.onErrorMapper, this.onCompleteSupplier));
    }
    
    static final class MapNotificationObserver<T, R> implements Observer<T>, Disposable
    {
        final Observer<? super ObservableSource<? extends R>> downstream;
        final Function<? super T, ? extends ObservableSource<? extends R>> onNextMapper;
        final Function<? super Throwable, ? extends ObservableSource<? extends R>> onErrorMapper;
        final Supplier<? extends ObservableSource<? extends R>> onCompleteSupplier;
        Disposable upstream;
        
        MapNotificationObserver(final Observer<? super ObservableSource<? extends R>> actual, final Function<? super T, ? extends ObservableSource<? extends R>> onNextMapper, final Function<? super Throwable, ? extends ObservableSource<? extends R>> onErrorMapper, final Supplier<? extends ObservableSource<? extends R>> onCompleteSupplier) {
            this.downstream = actual;
            this.onNextMapper = onNextMapper;
            this.onErrorMapper = onErrorMapper;
            this.onCompleteSupplier = onCompleteSupplier;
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
            ObservableSource<? extends R> p;
            try {
                p = Objects.requireNonNull((ObservableSource<? extends R>)this.onNextMapper.apply(t), "The onNext ObservableSource returned is null");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(e);
                return;
            }
            this.downstream.onNext(p);
        }
        
        @Override
        public void onError(final Throwable t) {
            ObservableSource<? extends R> p;
            try {
                p = Objects.requireNonNull((ObservableSource<? extends R>)this.onErrorMapper.apply(t), "The onError ObservableSource returned is null");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(new CompositeException(new Throwable[] { t, e }));
                return;
            }
            this.downstream.onNext(p);
            this.downstream.onComplete();
        }
        
        @Override
        public void onComplete() {
            ObservableSource<? extends R> p;
            try {
                p = Objects.requireNonNull((ObservableSource<? extends R>)this.onCompleteSupplier.get(), "The onComplete ObservableSource returned is null");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(e);
                return;
            }
            this.downstream.onNext(p);
            this.downstream.onComplete();
        }
    }
}
