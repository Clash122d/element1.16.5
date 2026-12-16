// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.LambdaObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingIgnoringReceiver;
import java.util.concurrent.BlockingQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BlockingObserver;
import java.util.concurrent.LinkedBlockingQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableBlockingSubscribe
{
    private ObservableBlockingSubscribe() {
        throw new IllegalStateException("No instances!");
    }
    
    public static <T> void subscribe(final ObservableSource<? extends T> o, final Observer<? super T> observer) {
        final BlockingQueue<Object> queue = new LinkedBlockingQueue<Object>();
        final BlockingObserver<T> bs = new BlockingObserver<T>(queue);
        observer.onSubscribe(bs);
        o.subscribe(bs);
        while (!bs.isDisposed()) {
            Object v = queue.poll();
            if (v == null) {
                try {
                    v = queue.take();
                }
                catch (final InterruptedException ex) {
                    bs.dispose();
                    observer.onError(ex);
                    return;
                }
            }
            if (!bs.isDisposed() && v != BlockingObserver.TERMINATED) {
                if (!NotificationLite.acceptFull(v, (Observer<? super Object>)observer)) {
                    continue;
                }
            }
        }
    }
    
    public static <T> void subscribe(final ObservableSource<? extends T> o) {
        final BlockingIgnoringReceiver callback = new BlockingIgnoringReceiver();
        final LambdaObserver<T> ls = new LambdaObserver<T>(Functions.emptyConsumer(), callback, callback, Functions.emptyConsumer());
        o.subscribe(ls);
        BlockingHelper.awaitForComplete(callback, ls);
        final Throwable e = callback.error;
        if (e != null) {
            throw ExceptionHelper.wrapOrThrow(e);
        }
    }
    
    public static <T> void subscribe(final ObservableSource<? extends T> o, final Consumer<? super T> onNext, final Consumer<? super Throwable> onError, final Action onComplete) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        subscribe((ObservableSource<?>)o, (Observer<? super Object>)new LambdaObserver<Object>((Consumer<? super Object>)onNext, onError, onComplete, Functions.emptyConsumer()));
    }
}
