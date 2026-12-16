// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Schedulers;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.concurrent.CountDownLatch;

abstract class BlockingSingleSubscriber<T> extends CountDownLatch implements InnerConsumer<T>, Disposable
{
    T value;
    Throwable error;
    Subscription s;
    final Context context;
    volatile boolean cancelled;
    
    BlockingSingleSubscriber(final Context context) {
        super(1);
        this.context = context;
    }
    
    @Override
    public final void onSubscribe(final Subscription s) {
        this.s = s;
        if (!this.cancelled) {
            s.request(Long.MAX_VALUE);
        }
    }
    
    @Override
    public final void onComplete() {
        this.countDown();
    }
    
    @Override
    public Context currentContext() {
        return this.context;
    }
    
    @Override
    public final void dispose() {
        this.cancelled = true;
        final Subscription s = this.s;
        if (s != null) {
            this.s = null;
            s.cancel();
        }
    }
    
    @Nullable
    final T blockingGet() {
        if (Schedulers.isInNonBlockingThread()) {
            throw new IllegalStateException("block()/blockFirst()/blockLast() are blocking, which is not supported in thread " + Thread.currentThread().getName());
        }
        if (this.getCount() != 0L) {
            try {
                this.await();
            }
            catch (final InterruptedException ex) {
                this.dispose();
                Thread.currentThread().interrupt();
                throw Exceptions.propagate(ex);
            }
        }
        final Throwable e = this.error;
        if (e != null) {
            final RuntimeException re = Exceptions.propagate(e);
            re.addSuppressed(new Exception("#block terminated with an error"));
            throw re;
        }
        return this.value;
    }
    
    @Nullable
    final T blockingGet(final long timeout, final TimeUnit unit) {
        if (Schedulers.isInNonBlockingThread()) {
            throw new IllegalStateException("block()/blockFirst()/blockLast() are blocking, which is not supported in thread " + Thread.currentThread().getName());
        }
        if (this.getCount() != 0L) {
            try {
                if (!this.await(timeout, unit)) {
                    this.dispose();
                    throw new IllegalStateException("Timeout on blocking read for " + timeout + " " + unit);
                }
            }
            catch (final InterruptedException ex) {
                this.dispose();
                final RuntimeException re = Exceptions.propagate(ex);
                re.addSuppressed(new Exception("#block has been interrupted"));
                Thread.currentThread().interrupt();
                throw re;
            }
        }
        final Throwable e = this.error;
        if (e != null) {
            final RuntimeException re = Exceptions.propagate(e);
            re.addSuppressed(new Exception("#block terminated with an error"));
            throw re;
        }
        return this.value;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.TERMINATED) {
            return this.getCount() == 0L;
        }
        if (key == Scannable.Attr.PARENT) {
            return this.s;
        }
        if (key == Scannable.Attr.CANCELLED) {
            return this.cancelled;
        }
        if (key == Scannable.Attr.ERROR) {
            return this.error;
        }
        if (key == Scannable.Attr.PREFETCH) {
            return Integer.MAX_VALUE;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }
    
    @Override
    public boolean isDisposed() {
        return this.cancelled || this.getCount() == 0L;
    }
}
