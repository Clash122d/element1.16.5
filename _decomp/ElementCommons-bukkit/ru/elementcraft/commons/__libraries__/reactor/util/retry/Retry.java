// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.retry;

import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Schedulers;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;

public abstract class Retry
{
    public final ContextView retryContext;
    
    public Retry() {
        this(Context.empty());
    }
    
    protected Retry(final ContextView retryContext) {
        this.retryContext = retryContext;
    }
    
    public abstract Publisher<?> generateCompanion(final Flux<RetrySignal> p0);
    
    public ContextView retryContext() {
        return this.retryContext;
    }
    
    public static RetryBackoffSpec backoff(final long maxAttempts, final Duration minBackoff) {
        return new RetryBackoffSpec(Context.empty(), maxAttempts, t -> true, false, minBackoff, RetrySpec.MAX_BACKOFF, 0.5, Schedulers::parallel, RetrySpec.NO_OP_CONSUMER, RetrySpec.NO_OP_CONSUMER, RetrySpec.NO_OP_BIFUNCTION, RetrySpec.NO_OP_BIFUNCTION, RetryBackoffSpec.BACKOFF_EXCEPTION_GENERATOR);
    }
    
    public static RetryBackoffSpec fixedDelay(final long maxAttempts, final Duration fixedDelay) {
        return new RetryBackoffSpec(Context.empty(), maxAttempts, t -> true, false, fixedDelay, fixedDelay, 0.0, Schedulers::parallel, RetrySpec.NO_OP_CONSUMER, RetrySpec.NO_OP_CONSUMER, RetrySpec.NO_OP_BIFUNCTION, RetrySpec.NO_OP_BIFUNCTION, RetryBackoffSpec.BACKOFF_EXCEPTION_GENERATOR);
    }
    
    public static RetrySpec max(final long max) {
        return new RetrySpec(Context.empty(), max, t -> true, false, RetrySpec.NO_OP_CONSUMER, RetrySpec.NO_OP_CONSUMER, RetrySpec.NO_OP_BIFUNCTION, RetrySpec.NO_OP_BIFUNCTION, RetrySpec.RETRY_EXCEPTION_GENERATOR);
    }
    
    public static RetrySpec maxInARow(final long maxInARow) {
        return new RetrySpec(Context.empty(), maxInARow, t -> true, true, RetrySpec.NO_OP_CONSUMER, RetrySpec.NO_OP_CONSUMER, RetrySpec.NO_OP_BIFUNCTION, RetrySpec.NO_OP_BIFUNCTION, RetrySpec.RETRY_EXCEPTION_GENERATOR);
    }
    
    public static RetrySpec indefinitely() {
        return new RetrySpec(Context.empty(), Long.MAX_VALUE, t -> true, false, RetrySpec.NO_OP_CONSUMER, RetrySpec.NO_OP_CONSUMER, RetrySpec.NO_OP_BIFUNCTION, RetrySpec.NO_OP_BIFUNCTION, RetrySpec.RETRY_EXCEPTION_GENERATOR);
    }
    
    public static final Retry from(final Function<Flux<RetrySignal>, ? extends Publisher<?>> function) {
        return new Retry(Context.empty()) {
            @Override
            public Publisher<?> generateCompanion(final Flux<RetrySignal> retrySignalCompanion) {
                return function.apply(retrySignalCompanion);
            }
        };
    }
    
    public static final Retry withThrowable(final Function<Flux<Throwable>, ? extends Publisher<?>> function) {
        return new Retry(Context.empty()) {
            @Override
            public Publisher<?> generateCompanion(final Flux<RetrySignal> retrySignals) {
                return function.apply(retrySignals.map((Function<? super RetrySignal, ?>)RetrySignal::failure));
            }
        };
    }
    
    public interface RetrySignal
    {
        long totalRetries();
        
        long totalRetriesInARow();
        
        Throwable failure();
        
        default ContextView retryContextView() {
            return Context.empty();
        }
        
        default RetrySignal copy() {
            return new ImmutableRetrySignal(this.totalRetries(), this.totalRetriesInARow(), this.failure(), this.retryContextView());
        }
    }
}
