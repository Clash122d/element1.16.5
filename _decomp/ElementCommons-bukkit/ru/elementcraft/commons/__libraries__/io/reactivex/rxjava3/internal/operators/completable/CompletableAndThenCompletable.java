// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableAndThenCompletable extends Completable
{
    final CompletableSource source;
    final CompletableSource next;
    
    public CompletableAndThenCompletable(final CompletableSource source, final CompletableSource next) {
        this.source = source;
        this.next = next;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        this.source.subscribe(new SourceObserver(observer, this.next));
    }
    
    static final class SourceObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable
    {
        private static final long serialVersionUID = -4101678820158072998L;
        final CompletableObserver actualObserver;
        final CompletableSource next;
        
        SourceObserver(final CompletableObserver actualObserver, final CompletableSource next) {
            this.actualObserver = actualObserver;
            this.next = next;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.setOnce(this, d)) {
                this.actualObserver.onSubscribe(this);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            this.actualObserver.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.next.subscribe(new NextObserver(this, this.actualObserver));
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
    }
    
    static final class NextObserver implements CompletableObserver
    {
        final AtomicReference<Disposable> parent;
        final CompletableObserver downstream;
        
        NextObserver(final AtomicReference<Disposable> parent, final CompletableObserver downstream) {
            this.parent = parent;
            this.downstream = downstream;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.replace(this.parent, d);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
    }
}
