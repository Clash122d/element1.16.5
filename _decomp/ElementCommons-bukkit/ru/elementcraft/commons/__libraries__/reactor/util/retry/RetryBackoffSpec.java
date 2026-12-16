// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.retry;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.concurrent.ThreadLocalRandom;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Schedulers;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.function.Consumer;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import java.util.function.Supplier;
import java.time.Duration;
import java.util.function.BiFunction;

public final class RetryBackoffSpec extends Retry
{
    static final BiFunction<RetryBackoffSpec, RetrySignal, Throwable> BACKOFF_EXCEPTION_GENERATOR;
    public final Duration minBackoff;
    public final Duration maxBackoff;
    public final double jitterFactor;
    public final Supplier<Scheduler> backoffSchedulerSupplier;
    public final long maxAttempts;
    public final Predicate<Throwable> errorFilter;
    public final boolean isTransientErrors;
    final Consumer<RetrySignal> syncPreRetry;
    final Consumer<RetrySignal> syncPostRetry;
    final BiFunction<RetrySignal, Mono<Void>, Mono<Void>> asyncPreRetry;
    final BiFunction<RetrySignal, Mono<Void>, Mono<Void>> asyncPostRetry;
    final BiFunction<RetryBackoffSpec, RetrySignal, Throwable> retryExhaustedGenerator;
    
    RetryBackoffSpec(final ContextView retryContext, final long max, final Predicate<? super Throwable> aThrowablePredicate, final boolean isTransientErrors, final Duration minBackoff, final Duration maxBackoff, final double jitterFactor, final Supplier<Scheduler> backoffSchedulerSupplier, final Consumer<RetrySignal> doPreRetry, final Consumer<RetrySignal> doPostRetry, final BiFunction<RetrySignal, Mono<Void>, Mono<Void>> asyncPreRetry, final BiFunction<RetrySignal, Mono<Void>, Mono<Void>> asyncPostRetry, final BiFunction<RetryBackoffSpec, RetrySignal, Throwable> retryExhaustedGenerator) {
        super(retryContext);
        this.maxAttempts = max;
        this.errorFilter = aThrowablePredicate::test;
        this.isTransientErrors = isTransientErrors;
        this.minBackoff = minBackoff;
        this.maxBackoff = maxBackoff;
        this.jitterFactor = jitterFactor;
        this.backoffSchedulerSupplier = backoffSchedulerSupplier;
        this.syncPreRetry = doPreRetry;
        this.syncPostRetry = doPostRetry;
        this.asyncPreRetry = asyncPreRetry;
        this.asyncPostRetry = asyncPostRetry;
        this.retryExhaustedGenerator = retryExhaustedGenerator;
    }
    
    public RetryBackoffSpec withRetryContext(final ContextView retryContext) {
        return new RetryBackoffSpec(retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.syncPreRetry, this.syncPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetryBackoffSpec maxAttempts(final long maxAttempts) {
        return new RetryBackoffSpec(this.retryContext, maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.syncPreRetry, this.syncPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetryBackoffSpec filter(final Predicate<? super Throwable> errorFilter) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, Objects.requireNonNull(errorFilter, "errorFilter"), this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.syncPreRetry, this.syncPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetryBackoffSpec modifyErrorFilter(final Function<Predicate<Throwable>, Predicate<? super Throwable>> predicateAdjuster) {
        Objects.requireNonNull(predicateAdjuster, "predicateAdjuster");
        final Predicate<? super Throwable> newPredicate = Objects.requireNonNull(predicateAdjuster.apply(this.errorFilter), "predicateAdjuster must return a new predicate");
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, newPredicate, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.syncPreRetry, this.syncPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetryBackoffSpec doBeforeRetry(final Consumer<RetrySignal> doBeforeRetry) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.syncPreRetry.andThen(doBeforeRetry), this.syncPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetryBackoffSpec doAfterRetry(final Consumer<RetrySignal> doAfterRetry) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.syncPreRetry, this.syncPostRetry.andThen(doAfterRetry), this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetryBackoffSpec doBeforeRetryAsync(final Function<RetrySignal, Mono<Void>> doAsyncBeforeRetry) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, (Predicate<? super Throwable>)this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.syncPreRetry, this.syncPostRetry, (rs, m) -> this.asyncPreRetry.apply(rs, m).then(doAsyncBeforeRetry.apply(rs)), this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetryBackoffSpec doAfterRetryAsync(final Function<RetrySignal, Mono<Void>> doAsyncAfterRetry) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, (Predicate<? super Throwable>)this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.syncPreRetry, this.syncPostRetry, this.asyncPreRetry, (rs, m) -> this.asyncPostRetry.apply(rs, m).then(doAsyncAfterRetry.apply(rs)), this.retryExhaustedGenerator);
    }
    
    public RetryBackoffSpec onRetryExhaustedThrow(final BiFunction<RetryBackoffSpec, RetrySignal, Throwable> retryExhaustedGenerator) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.syncPreRetry, this.syncPostRetry, this.asyncPreRetry, this.asyncPostRetry, Objects.requireNonNull(retryExhaustedGenerator, "retryExhaustedGenerator"));
    }
    
    public RetryBackoffSpec transientErrors(final boolean isTransientErrors) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.syncPreRetry, this.syncPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetryBackoffSpec minBackoff(final Duration minBackoff) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.syncPreRetry, this.syncPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetryBackoffSpec maxBackoff(final Duration maxBackoff) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.syncPreRetry, this.syncPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetryBackoffSpec jitter(final double jitterFactor) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, jitterFactor, this.backoffSchedulerSupplier, this.syncPreRetry, this.syncPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetryBackoffSpec scheduler(@Nullable final Scheduler backoffScheduler) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, (backoffScheduler == null) ? Schedulers::parallel : (() -> backoffScheduler), this.syncPreRetry, this.syncPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    protected void validateArguments() {
        if (this.jitterFactor < 0.0 || this.jitterFactor > 1.0) {
            throw new IllegalArgumentException("jitterFactor must be between 0 and 1 (default 0.5)");
        }
    }
    
    @Override
    public Flux<Long> generateCompanion(final Flux<RetrySignal> t) {
        this.validateArguments();
        return Flux.deferContextual(cv -> t.contextWrite(cv).concatMap(retryWhenState -> {
            final RetrySignal copy = retryWhenState.copy();
            final Throwable currentFailure = copy.failure();
            final long iteration = this.isTransientErrors ? copy.totalRetriesInARow() : copy.totalRetries();
            if (currentFailure == null) {
                return Mono.error(new IllegalStateException("Retry.RetrySignal#failure() not expected to be null"));
            }
            else if (!this.errorFilter.test(currentFailure)) {
                return Mono.error(currentFailure);
            }
            else if (iteration >= this.maxAttempts) {
                return Mono.error(this.retryExhaustedGenerator.apply(this, copy));
            }
            else {
                Duration nextBackoff;
                try {
                    nextBackoff = this.minBackoff.multipliedBy((long)Math.pow(2.0, (double)iteration));
                    if (nextBackoff.compareTo(this.maxBackoff) > 0) {
                        nextBackoff = this.maxBackoff;
                    }
                }
                catch (final ArithmeticException overflow) {
                    nextBackoff = this.maxBackoff;
                }
                if (nextBackoff.isZero()) {
                    return RetrySpec.applyHooks(copy, (Mono<Object>)Mono.just((T)iteration), this.syncPreRetry, this.syncPostRetry, this.asyncPreRetry, this.asyncPostRetry, cv);
                }
                else {
                    final ThreadLocalRandom random = ThreadLocalRandom.current();
                    long jitterOffset;
                    try {
                        jitterOffset = nextBackoff.multipliedBy((long)(100.0 * this.jitterFactor)).dividedBy(100L).toMillis();
                    }
                    catch (final ArithmeticException ae) {
                        jitterOffset = Math.round(9.223372036854776E18 * this.jitterFactor);
                    }
                    final long lowBound = Math.max(this.minBackoff.minus(nextBackoff).toMillis(), -jitterOffset);
                    final long highBound = Math.min(this.maxBackoff.minus(nextBackoff).toMillis(), jitterOffset);
                    long jitter;
                    if (highBound == lowBound) {
                        if (highBound == 0L) {
                            jitter = 0L;
                        }
                        else {
                            jitter = random.nextLong(highBound);
                        }
                    }
                    else {
                        jitter = random.nextLong(lowBound, highBound);
                    }
                    final Duration effectiveBackoff = nextBackoff.plusMillis(jitter);
                    return (Mono<Object>)RetrySpec.applyHooks(copy, Mono.delay(effectiveBackoff, this.backoffSchedulerSupplier.get()), this.syncPreRetry, this.syncPostRetry, this.asyncPreRetry, this.asyncPostRetry, cv);
                }
            }
        }).onErrorStop());
    }
    
    static {
        BACKOFF_EXCEPTION_GENERATOR = ((builder, rs) -> {
            new StringBuilder().append("Retries exhausted: ");
            String str;
            if (builder.isTransientErrors) {
                str = rs.totalRetriesInARow() + "/" + builder.maxAttempts + " in a row (" + rs.totalRetries() + " total)";
            }
            else {
                str = rs.totalRetries() + "/" + builder.maxAttempts;
            }
            final StringBuilder sb;
            return Exceptions.retryExhausted(sb.append(str).toString(), rs.failure());
        });
    }
}
