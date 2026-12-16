// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.Objects;
import java.time.Instant;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;

final class FluxTimed<T> extends InternalFluxOperator<T, Timed<T>>
{
    final Scheduler clock;
    
    FluxTimed(final Flux<? extends T> source, final Scheduler clock) {
        super(source);
        this.clock = clock;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super Timed<T>> actual) {
        return new TimedSubscriber<Object>((CoreSubscriber<? super Timed<? super T>>)actual, this.clock);
    }
    
    @Override
    public int getPrefetch() {
        return 0;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ImmutableTimed<T> implements Timed<T>
    {
        final long eventElapsedSinceSubscriptionNanos;
        final long eventElapsedNanos;
        final long eventTimestampEpochMillis;
        final T event;
        
        ImmutableTimed(final long eventElapsedSinceSubscriptionNanos, final long eventElapsedNanos, final long eventTimestampEpochMillis, final T event) {
            this.eventElapsedSinceSubscriptionNanos = eventElapsedSinceSubscriptionNanos;
            this.eventElapsedNanos = eventElapsedNanos;
            this.eventTimestampEpochMillis = eventTimestampEpochMillis;
            this.event = event;
        }
        
        @Override
        public T get() {
            return this.event;
        }
        
        @Override
        public Duration elapsed() {
            return Duration.ofNanos(this.eventElapsedNanos);
        }
        
        @Override
        public Duration elapsedSinceSubscription() {
            return Duration.ofNanos(this.eventElapsedSinceSubscriptionNanos);
        }
        
        @Override
        public Instant timestamp() {
            return Instant.ofEpochMilli(this.eventTimestampEpochMillis);
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final ImmutableTimed<?> timed = (ImmutableTimed<?>)o;
            return this.eventElapsedSinceSubscriptionNanos == timed.eventElapsedSinceSubscriptionNanos && this.eventElapsedNanos == timed.eventElapsedNanos && this.eventTimestampEpochMillis == timed.eventTimestampEpochMillis && this.event.equals(timed.event);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.eventElapsedSinceSubscriptionNanos, this.eventElapsedNanos, this.eventTimestampEpochMillis, this.event);
        }
        
        @Override
        public String toString() {
            return "Timed(" + this.event + "){eventElapsedNanos=" + this.eventElapsedNanos + ", eventElapsedSinceSubscriptionNanos=" + this.eventElapsedSinceSubscriptionNanos + ",  eventTimestampEpochMillis=" + this.eventTimestampEpochMillis + '}';
        }
    }
    
    static final class TimedSubscriber<T> implements InnerOperator<T, Timed<T>>
    {
        final CoreSubscriber<? super Timed<T>> actual;
        final Scheduler clock;
        long subscriptionNanos;
        long lastEventNanos;
        boolean done;
        Subscription s;
        
        TimedSubscriber(final CoreSubscriber<? super Timed<T>> actual, final Scheduler clock) {
            this.actual = actual;
            this.clock = clock;
        }
        
        @Override
        public CoreSubscriber<? super Timed<T>> actual() {
            return this.actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.subscriptionNanos = this.clock.now(TimeUnit.NANOSECONDS);
                this.lastEventNanos = this.subscriptionNanos;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.currentContext());
                return;
            }
            final long nowNanos = this.clock.now(TimeUnit.NANOSECONDS);
            final long timestamp = this.clock.now(TimeUnit.MILLISECONDS);
            final Timed<T> timed = new ImmutableTimed<T>(nowNanos - this.subscriptionNanos, nowNanos - this.lastEventNanos, timestamp, t);
            this.lastEventNanos = nowNanos;
            this.actual.onNext(timed);
        }
        
        @Override
        public void onError(final Throwable throwable) {
            if (this.done) {
                Operators.onErrorDropped(throwable, this.currentContext());
                return;
            }
            this.done = true;
            this.actual.onError(throwable);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.actual.onComplete();
        }
        
        @Override
        public void request(final long l) {
            if (Operators.validate(l)) {
                this.s.request(l);
            }
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
}
