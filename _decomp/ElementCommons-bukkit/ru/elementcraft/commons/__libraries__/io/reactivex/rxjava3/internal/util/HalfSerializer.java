// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;

public final class HalfSerializer
{
    private HalfSerializer() {
        throw new IllegalStateException("No instances!");
    }
    
    public static <T> boolean onNext(final Subscriber<? super T> subscriber, final T value, final AtomicInteger wip, final AtomicThrowable errors) {
        if (wip.get() == 0 && wip.compareAndSet(0, 1)) {
            subscriber.onNext(value);
            if (wip.decrementAndGet() == 0) {
                return true;
            }
            errors.tryTerminateConsumer(subscriber);
        }
        return false;
    }
    
    public static void onError(final Subscriber<?> subscriber, final Throwable ex, final AtomicInteger wip, final AtomicThrowable errors) {
        if (errors.tryAddThrowableOrReport(ex) && wip.getAndIncrement() == 0) {
            errors.tryTerminateConsumer(subscriber);
        }
    }
    
    public static void onComplete(final Subscriber<?> subscriber, final AtomicInteger wip, final AtomicThrowable errors) {
        if (wip.getAndIncrement() == 0) {
            errors.tryTerminateConsumer(subscriber);
        }
    }
    
    public static <T> void onNext(final Observer<? super T> observer, final T value, final AtomicInteger wip, final AtomicThrowable errors) {
        if (wip.get() == 0 && wip.compareAndSet(0, 1)) {
            observer.onNext(value);
            if (wip.decrementAndGet() != 0) {
                errors.tryTerminateConsumer(observer);
            }
        }
    }
    
    public static void onError(final Observer<?> observer, final Throwable ex, final AtomicInteger wip, final AtomicThrowable errors) {
        if (errors.tryAddThrowableOrReport(ex) && wip.getAndIncrement() == 0) {
            errors.tryTerminateConsumer(observer);
        }
    }
    
    public static void onComplete(final Observer<?> observer, final AtomicInteger wip, final AtomicThrowable errors) {
        if (wip.getAndIncrement() == 0) {
            errors.tryTerminateConsumer(observer);
        }
    }
}
