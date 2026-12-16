// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.BoundedSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.ObjectHelper;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.CountDownLatch;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.LambdaSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingIgnoringReceiver;
import java.util.concurrent.BlockingQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingHelper;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.BlockingSubscriber;
import java.util.concurrent.LinkedBlockingQueue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public final class FlowableBlockingSubscribe
{
    private FlowableBlockingSubscribe() {
        throw new IllegalStateException("No instances!");
    }
    
    public static <T> void subscribe(final Publisher<? extends T> source, final Subscriber<? super T> subscriber) {
        final BlockingQueue<Object> queue = new LinkedBlockingQueue<Object>();
        final BlockingSubscriber<T> bs = new BlockingSubscriber<T>(queue);
        source.subscribe(bs);
        try {
            while (!bs.isCancelled()) {
                Object v = queue.poll();
                if (v == null) {
                    if (bs.isCancelled()) {
                        break;
                    }
                    BlockingHelper.verifyNonBlocking();
                    v = queue.take();
                }
                if (!bs.isCancelled()) {
                    if (v != BlockingSubscriber.TERMINATED) {
                        if (!NotificationLite.acceptFull(v, (Subscriber<? super Object>)subscriber)) {
                            continue;
                        }
                    }
                }
            }
        }
        catch (final InterruptedException e) {
            bs.cancel();
            subscriber.onError(e);
        }
    }
    
    public static <T> void subscribe(final Publisher<? extends T> source) {
        final BlockingIgnoringReceiver callback = new BlockingIgnoringReceiver();
        final LambdaSubscriber<T> ls = new LambdaSubscriber<T>(Functions.emptyConsumer(), callback, callback, Functions.REQUEST_MAX);
        source.subscribe(ls);
        BlockingHelper.awaitForComplete(callback, ls);
        final Throwable e = callback.error;
        if (e != null) {
            throw ExceptionHelper.wrapOrThrow(e);
        }
    }
    
    public static <T> void subscribe(final Publisher<? extends T> o, final Consumer<? super T> onNext, final Consumer<? super Throwable> onError, final Action onComplete) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        subscribe((Publisher<?>)o, (Subscriber<? super Object>)new LambdaSubscriber<Object>((Consumer<? super Object>)onNext, onError, onComplete, Functions.REQUEST_MAX));
    }
    
    public static <T> void subscribe(final Publisher<? extends T> o, final Consumer<? super T> onNext, final Consumer<? super Throwable> onError, final Action onComplete, final int bufferSize) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        ObjectHelper.verifyPositive(bufferSize, "number > 0 required");
        subscribe((Publisher<?>)o, (Subscriber<? super Object>)new BoundedSubscriber<Object>((Consumer<? super Object>)onNext, onError, onComplete, Functions.boundedConsumer(bufferSize), bufferSize));
    }
}
