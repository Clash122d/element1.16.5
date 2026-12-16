// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.retry;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.time.Duration;

public final class RetrySpec extends Retry
{
    static final Duration MAX_BACKOFF;
    static final Consumer<RetrySignal> NO_OP_CONSUMER;
    static final BiFunction<RetrySignal, Mono<Void>, Mono<Void>> NO_OP_BIFUNCTION;
    static final BiFunction<RetrySpec, RetrySignal, Throwable> RETRY_EXCEPTION_GENERATOR;
    public final long maxAttempts;
    public final Predicate<Throwable> errorFilter;
    public final boolean isTransientErrors;
    final Consumer<RetrySignal> doPreRetry;
    final Consumer<RetrySignal> doPostRetry;
    final BiFunction<RetrySignal, Mono<Void>, Mono<Void>> asyncPreRetry;
    final BiFunction<RetrySignal, Mono<Void>, Mono<Void>> asyncPostRetry;
    final BiFunction<RetrySpec, RetrySignal, Throwable> retryExhaustedGenerator;
    
    RetrySpec(final ContextView retryContext, final long max, final Predicate<? super Throwable> aThrowablePredicate, final boolean isTransientErrors, final Consumer<RetrySignal> doPreRetry, final Consumer<RetrySignal> doPostRetry, final BiFunction<RetrySignal, Mono<Void>, Mono<Void>> asyncPreRetry, final BiFunction<RetrySignal, Mono<Void>, Mono<Void>> asyncPostRetry, final BiFunction<RetrySpec, RetrySignal, Throwable> retryExhaustedGenerator) {
        super(retryContext);
        this.maxAttempts = max;
        this.errorFilter = aThrowablePredicate::test;
        this.isTransientErrors = isTransientErrors;
        this.doPreRetry = doPreRetry;
        this.doPostRetry = doPostRetry;
        this.asyncPreRetry = asyncPreRetry;
        this.asyncPostRetry = asyncPostRetry;
        this.retryExhaustedGenerator = retryExhaustedGenerator;
    }
    
    public RetrySpec withRetryContext(final ContextView retryContext) {
        return new RetrySpec(retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.doPreRetry, this.doPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetrySpec maxAttempts(final long maxAttempts) {
        return new RetrySpec(this.retryContext, maxAttempts, this.errorFilter, this.isTransientErrors, this.doPreRetry, this.doPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetrySpec filter(final Predicate<? super Throwable> errorFilter) {
        return new RetrySpec(this.retryContext, this.maxAttempts, Objects.requireNonNull(errorFilter, "errorFilter"), this.isTransientErrors, this.doPreRetry, this.doPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetrySpec modifyErrorFilter(final Function<Predicate<Throwable>, Predicate<? super Throwable>> predicateAdjuster) {
        Objects.requireNonNull(predicateAdjuster, "predicateAdjuster");
        final Predicate<? super Throwable> newPredicate = Objects.requireNonNull(predicateAdjuster.apply(this.errorFilter), "predicateAdjuster must return a new predicate");
        return new RetrySpec(this.retryContext, this.maxAttempts, newPredicate, this.isTransientErrors, this.doPreRetry, this.doPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetrySpec doBeforeRetry(final Consumer<RetrySignal> doBeforeRetry) {
        return new RetrySpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.doPreRetry.andThen(doBeforeRetry), this.doPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetrySpec doAfterRetry(final Consumer<RetrySignal> doAfterRetry) {
        return new RetrySpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.doPreRetry, this.doPostRetry.andThen(doAfterRetry), this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetrySpec doBeforeRetryAsync(final Function<RetrySignal, Mono<Void>> doAsyncBeforeRetry) {
        return new RetrySpec(this.retryContext, this.maxAttempts, (Predicate<? super Throwable>)this.errorFilter, this.isTransientErrors, this.doPreRetry, this.doPostRetry, (rs, m) -> this.asyncPreRetry.apply(rs, m).then(doAsyncBeforeRetry.apply(rs)), this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    public RetrySpec doAfterRetryAsync(final Function<RetrySignal, Mono<Void>> doAsyncAfterRetry) {
        return new RetrySpec(this.retryContext, this.maxAttempts, (Predicate<? super Throwable>)this.errorFilter, this.isTransientErrors, this.doPreRetry, this.doPostRetry, this.asyncPreRetry, (rs, m) -> this.asyncPostRetry.apply(rs, m).then(doAsyncAfterRetry.apply(rs)), this.retryExhaustedGenerator);
    }
    
    public RetrySpec onRetryExhaustedThrow(final BiFunction<RetrySpec, RetrySignal, Throwable> retryExhaustedGenerator) {
        return new RetrySpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.doPreRetry, this.doPostRetry, this.asyncPreRetry, this.asyncPostRetry, Objects.requireNonNull(retryExhaustedGenerator, "retryExhaustedGenerator"));
    }
    
    public RetrySpec transientErrors(final boolean isTransientErrors) {
        return new RetrySpec(this.retryContext, this.maxAttempts, this.errorFilter, isTransientErrors, this.doPreRetry, this.doPostRetry, this.asyncPreRetry, this.asyncPostRetry, this.retryExhaustedGenerator);
    }
    
    @Override
    public Flux<Long> generateCompanion(final Flux<RetrySignal> flux) {
        return Flux.deferContextual(cv -> flux.contextWrite(cv).concatMap(retryWhenState -> {
            final RetrySignal copy = retryWhenState.copy();
            final Throwable currentFailure = copy.failure();
            final long iteration = this.isTransientErrors ? copy.totalRetriesInARow() : copy.totalRetries();
            if (currentFailure == null) {
                return Mono.error(new IllegalStateException("RetryWhenState#failure() not expected to be null"));
            }
            else if (!this.errorFilter.test(currentFailure)) {
                return Mono.error(currentFailure);
            }
            else if (iteration >= this.maxAttempts) {
                return Mono.error(this.retryExhaustedGenerator.apply(this, copy));
            }
            else {
                return applyHooks(copy, (Mono<Object>)Mono.just((T)iteration), this.doPreRetry, this.doPostRetry, this.asyncPreRetry, this.asyncPostRetry, cv);
            }
        }).onErrorStop());
    }
    
    static <T> Mono<T> applyHooks(final RetrySignal copyOfSignal, final Mono<T> originalCompanion, final Consumer<RetrySignal> doPreRetry, final Consumer<RetrySignal> doPostRetry, final BiFunction<RetrySignal, Mono<Void>, Mono<Void>> asyncPreRetry, final BiFunction<RetrySignal, Mono<Void>, Mono<Void>> asyncPostRetry, final ContextView cv) {
        if (doPreRetry != RetrySpec.NO_OP_CONSUMER) {
            try {
                doPreRetry.accept(copyOfSignal);
            }
            catch (final Throwable e) {
                return Mono.error(e);
            }
        }
        Mono<Void> postRetrySyncMono;
        if (doPostRetry != RetrySpec.NO_OP_CONSUMER) {
            postRetrySyncMono = Mono.fromRunnable(() -> doPostRetry.accept(copyOfSignal));
        }
        else {
            postRetrySyncMono = Mono.empty();
        }
        final Mono<Void> preRetryMono = (asyncPreRetry == RetrySpec.NO_OP_BIFUNCTION) ? Mono.empty() : asyncPreRetry.apply(copyOfSignal, Mono.empty());
        final Mono<Void> postRetryMono = (asyncPostRetry != RetrySpec.NO_OP_BIFUNCTION) ? asyncPostRetry.apply(copyOfSignal, postRetrySyncMono) : postRetrySyncMono;
        return preRetryMono.then(originalCompanion).flatMap((Function<? super T, ? extends Mono<? extends T>>)postRetryMono::thenReturn).contextWrite(cv);
    }
    
    static {
        MAX_BACKOFF = Duration.ofMillis(Long.MAX_VALUE);
        NO_OP_CONSUMER = (rs -> {});
        NO_OP_BIFUNCTION = ((rs, m) -> m);
        RETRY_EXCEPTION_GENERATOR = ((builder, rs) -> {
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
