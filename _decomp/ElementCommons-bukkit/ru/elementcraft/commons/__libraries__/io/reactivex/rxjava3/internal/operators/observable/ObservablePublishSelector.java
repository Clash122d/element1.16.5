// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects.PublishSubject;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class ObservablePublishSelector<T, R> extends AbstractObservableWithUpstream<T, R>
{
    final Function<? super Observable<T>, ? extends ObservableSource<R>> selector;
    
    public ObservablePublishSelector(final ObservableSource<T> source, final Function<? super Observable<T>, ? extends ObservableSource<R>> selector) {
        super(source);
        this.selector = selector;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super R> observer) {
        final PublishSubject<T> subject = PublishSubject.create();
        ObservableSource<? extends R> target;
        try {
            target = Objects.requireNonNull((ObservableSource<? extends R>)this.selector.apply(subject), "The selector returned a null ObservableSource");
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptyDisposable.error(ex, observer);
            return;
        }
        final TargetObserver<R> o = new TargetObserver<R>(observer);
        target.subscribe(o);
        this.source.subscribe(new SourceObserver<Object>(subject, o));
    }
    
    static final class SourceObserver<T> implements Observer<T>
    {
        final PublishSubject<T> subject;
        final AtomicReference<Disposable> target;
        
        SourceObserver(final PublishSubject<T> subject, final AtomicReference<Disposable> target) {
            this.subject = subject;
            this.target = target;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this.target, d);
        }
        
        @Override
        public void onNext(final T value) {
            this.subject.onNext(value);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.subject.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.subject.onComplete();
        }
    }
    
    static final class TargetObserver<R> extends AtomicReference<Disposable> implements Observer<R>, Disposable
    {
        private static final long serialVersionUID = 854110278590336484L;
        final Observer<? super R> downstream;
        Disposable upstream;
        
        TargetObserver(final Observer<? super R> downstream) {
            this.downstream = downstream;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final R value) {
            this.downstream.onNext(value);
        }
        
        @Override
        public void onError(final Throwable e) {
            DisposableHelper.dispose(this);
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            DisposableHelper.dispose(this);
            this.downstream.onComplete();
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
            DisposableHelper.dispose(this);
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
    }
}
