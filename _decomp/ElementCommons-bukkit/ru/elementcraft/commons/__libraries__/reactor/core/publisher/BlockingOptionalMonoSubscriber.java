// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Schedulers;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.concurrent.CountDownLatch;

final class BlockingOptionalMonoSubscriber<T> extends CountDownLatch implements InnerConsumer<T>, Disposable
{
    T value;
    Throwable error;
    Subscription s;
    volatile boolean cancelled;
    final Context context;
    
    BlockingOptionalMonoSubscriber(final Context context) {
        super(1);
        this.context = context;
    }
    
    @Override
    public void onNext(final T t) {
        if (this.value == null) {
            this.value = t;
            this.countDown();
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        if (this.value == null) {
            this.error = t;
        }
        this.countDown();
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
    
    final Optional<T> blockingGet() {
        if (Schedulers.isInNonBlockingThread()) {
            throw new IllegalStateException("blockOptional() is blocking, which is not supported in thread " + Thread.currentThread().getName());
        }
        if (this.getCount() != 0L) {
            try {
                this.await();
            }
            catch (final InterruptedException ex) {
                this.dispose();
                final RuntimeException re = Exceptions.propagate(ex);
                re.addSuppressed(new Exception("#blockOptional() has been interrupted"));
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
        return Optional.ofNullable(this.value);
    }
    
    final Optional<T> blockingGet(final long timeout, final TimeUnit unit) {
        if (Schedulers.isInNonBlockingThread()) {
            throw new IllegalStateException("blockOptional() is blocking, which is not supported in thread " + Thread.currentThread().getName());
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
                re.addSuppressed(new Exception("#blockOptional(timeout) has been interrupted"));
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
        return Optional.ofNullable(this.value);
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
    
    @Override
    public String stepName() {
        return "blockOptional";
    }
}
