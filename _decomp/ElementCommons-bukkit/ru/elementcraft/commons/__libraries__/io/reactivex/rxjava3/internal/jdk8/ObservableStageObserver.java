// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.concurrent.CompletableFuture;

abstract class ObservableStageObserver<T> extends CompletableFuture<T> implements Observer<T>
{
    final AtomicReference<Disposable> upstream;
    T value;
    
    ObservableStageObserver() {
        this.upstream = new AtomicReference<Disposable>();
    }
    
    @Override
    public final void onSubscribe(@NonNull final Disposable d) {
        DisposableHelper.setOnce(this.upstream, d);
    }
    
    @Override
    public final void onError(final Throwable t) {
        this.clear();
        if (!this.completeExceptionally(t)) {
            RxJavaPlugins.onError(t);
        }
    }
    
    protected final void disposeUpstream() {
        DisposableHelper.dispose(this.upstream);
    }
    
    protected final void clear() {
        this.value = null;
        this.upstream.lazySet(DisposableHelper.DISPOSED);
    }
    
    @Override
    public final boolean cancel(final boolean mayInterruptIfRunning) {
        this.disposeUpstream();
        return super.cancel(mayInterruptIfRunning);
    }
    
    @Override
    public final boolean complete(final T value) {
        this.disposeUpstream();
        return super.complete(value);
    }
    
    @Override
    public final boolean completeExceptionally(final Throwable ex) {
        this.disposeUpstream();
        return super.completeExceptionally(ex);
    }
}
