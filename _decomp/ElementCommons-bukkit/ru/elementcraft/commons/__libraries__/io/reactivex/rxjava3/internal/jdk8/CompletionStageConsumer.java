// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import java.util.concurrent.CompletableFuture;

public final class CompletionStageConsumer<T> extends CompletableFuture<T> implements MaybeObserver<T>, SingleObserver<T>, CompletableObserver
{
    final AtomicReference<Disposable> upstream;
    final boolean hasDefault;
    final T defaultItem;
    
    public CompletionStageConsumer(final boolean hasDefault, final T defaultItem) {
        this.hasDefault = hasDefault;
        this.defaultItem = defaultItem;
        this.upstream = new AtomicReference<Disposable>();
    }
    
    @Override
    public void onSubscribe(@NonNull final Disposable d) {
        DisposableHelper.setOnce(this.upstream, d);
    }
    
    @Override
    public void onSuccess(@NonNull final T t) {
        this.clear();
        this.complete(t);
    }
    
    @Override
    public void onError(final Throwable t) {
        this.clear();
        if (!this.completeExceptionally(t)) {
            RxJavaPlugins.onError(t);
        }
    }
    
    @Override
    public void onComplete() {
        if (this.hasDefault) {
            this.complete(this.defaultItem);
        }
        else {
            this.completeExceptionally(new NoSuchElementException("The source was empty"));
        }
    }
    
    void cancelUpstream() {
        DisposableHelper.dispose(this.upstream);
    }
    
    void clear() {
        this.upstream.lazySet(DisposableHelper.DISPOSED);
    }
    
    @Override
    public boolean cancel(final boolean mayInterruptIfRunning) {
        this.cancelUpstream();
        return super.cancel(mayInterruptIfRunning);
    }
    
    @Override
    public boolean complete(final T value) {
        this.cancelUpstream();
        return super.complete(value);
    }
    
    @Override
    public boolean completeExceptionally(final Throwable ex) {
        this.cancelUpstream();
        return super.completeExceptionally(ex);
    }
}
