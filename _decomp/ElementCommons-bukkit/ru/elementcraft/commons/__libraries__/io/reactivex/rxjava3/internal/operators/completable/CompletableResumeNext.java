// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableResumeNext extends Completable
{
    final CompletableSource source;
    final Function<? super Throwable, ? extends CompletableSource> errorMapper;
    
    public CompletableResumeNext(final CompletableSource source, final Function<? super Throwable, ? extends CompletableSource> errorMapper) {
        this.source = source;
        this.errorMapper = errorMapper;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        final ResumeNextObserver parent = new ResumeNextObserver(observer, this.errorMapper);
        observer.onSubscribe(parent);
        this.source.subscribe(parent);
    }
    
    static final class ResumeNextObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable
    {
        private static final long serialVersionUID = 5018523762564524046L;
        final CompletableObserver downstream;
        final Function<? super Throwable, ? extends CompletableSource> errorMapper;
        boolean once;
        
        ResumeNextObserver(final CompletableObserver observer, final Function<? super Throwable, ? extends CompletableSource> errorMapper) {
            this.downstream = observer;
            this.errorMapper = errorMapper;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.replace(this, d);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.once) {
                this.downstream.onError(e);
                return;
            }
            this.once = true;
            CompletableSource c;
            try {
                c = Objects.requireNonNull((CompletableSource)this.errorMapper.apply(e), "The errorMapper returned a null CompletableSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(new CompositeException(new Throwable[] { e, ex }));
                return;
            }
            c.subscribe(this);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
        }
    }
}
