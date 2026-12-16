// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.concurrent.Callable;

final class MonoRunnable<T> extends Mono<T> implements Callable<Void>, SourceProducer<T>
{
    final Runnable run;
    
    MonoRunnable(final Runnable run) {
        this.run = Objects.requireNonNull(run, "run");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final MonoRunnableEagerSubscription s = new MonoRunnableEagerSubscription();
        actual.onSubscribe(s);
        if (s.isCancelled()) {
            return;
        }
        try {
            this.run.run();
            actual.onComplete();
        }
        catch (final Throwable ex) {
            actual.onError(Operators.onOperatorError(ex, actual.currentContext()));
        }
    }
    
    @Nullable
    @Override
    public T block(final Duration m) {
        this.run.run();
        return null;
    }
    
    @Nullable
    @Override
    public T block() {
        this.run.run();
        return null;
    }
    
    @Nullable
    @Override
    public Void call() throws Exception {
        this.run.run();
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class MonoRunnableEagerSubscription extends AtomicBoolean implements Subscription
    {
        @Override
        public void request(final long n) {
        }
        
        @Override
        public void cancel() {
            this.set(true);
        }
        
        public boolean isCancelled() {
            return this.get();
        }
    }
}
