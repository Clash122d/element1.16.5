// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.handling.ExceptionController;
import java.util.function.Function;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public abstract class ArgumentParseResult<T>
{
    private ArgumentParseResult() {
    }
    
    public static <T> ArgumentParseResult<T> failure(final Throwable failure) {
        return new ParseFailure<T>(failure);
    }
    
    @API(status = API.Status.STABLE)
    public static <T> CompletableFuture<ArgumentParseResult<T>> failureFuture(final Throwable failure) {
        return new ParseFailure<T>(failure).asFuture();
    }
    
    public static <T> ArgumentParseResult<T> success(final T value) {
        return new ParseSuccess<T>((Object)value);
    }
    
    @API(status = API.Status.STABLE)
    public static <T> CompletableFuture<ArgumentParseResult<T>> successFuture(final T value) {
        return success(value).asFuture();
    }
    
    @API(status = API.Status.STABLE)
    public abstract Optional<T> parsedValue();
    
    @API(status = API.Status.STABLE)
    public abstract Optional<Throwable> failure();
    
    @API(status = API.Status.STABLE)
    public final CompletableFuture<ArgumentParseResult<T>> asFuture() {
        return CompletableFuture.completedFuture(this);
    }
    
    public abstract <O> CompletableFuture<ArgumentParseResult<O>> flatMapSuccessFuture(final Function<T, CompletableFuture<ArgumentParseResult<O>>> mapper);
    
    public abstract <O> CompletableFuture<ArgumentParseResult<O>> mapSuccessFuture(final Function<T, CompletableFuture<O>> mapper);
    
    public abstract <O> ArgumentParseResult<O> flatMapSuccess(final Function<T, ArgumentParseResult<O>> mapper);
    
    public abstract <O> ArgumentParseResult<O> mapSuccess(final Function<T, O> mapper);
    
    private static final class ParseSuccess<T> extends ArgumentParseResult<T>
    {
        private final T value;
        
        private ParseSuccess(final T value) {
            super(null);
            this.value = value;
        }
        
        @Override
        public Optional<T> parsedValue() {
            return Optional.of(this.value);
        }
        
        @Override
        public Optional<Throwable> failure() {
            return Optional.empty();
        }
        
        @Override
        public <O> CompletableFuture<ArgumentParseResult<O>> flatMapSuccessFuture(final Function<T, CompletableFuture<ArgumentParseResult<O>>> mapper) {
            return mapper.apply(this.value);
        }
        
        @Override
        public <O> CompletableFuture<ArgumentParseResult<O>> mapSuccessFuture(final Function<T, CompletableFuture<O>> mapper) {
            return mapper.apply(this.value).thenApply((Function)ArgumentParseResult::success);
        }
        
        @Override
        public <O> ArgumentParseResult<O> flatMapSuccess(final Function<T, ArgumentParseResult<O>> mapper) {
            return mapper.apply(this.value);
        }
        
        @Override
        public <O> ArgumentParseResult<O> mapSuccess(final Function<T, O> mapper) {
            return ArgumentParseResult.success(mapper.apply(this.value));
        }
    }
    
    private static final class ParseFailure<T> extends ArgumentParseResult<T>
    {
        private final Throwable failure;
        
        private ParseFailure(final Throwable failure) {
            super(null);
            this.failure = ExceptionController.unwrapCompletionException(failure);
        }
        
        @Override
        public Optional<T> parsedValue() {
            return Optional.empty();
        }
        
        @Override
        public Optional<Throwable> failure() {
            return Optional.of(this.failure);
        }
        
        @Override
        public <O> CompletableFuture<ArgumentParseResult<O>> flatMapSuccessFuture(final Function<T, CompletableFuture<ArgumentParseResult<O>>> mapper) {
            return CompletableFuture.completedFuture(this.self());
        }
        
        @Override
        public <O> CompletableFuture<ArgumentParseResult<O>> mapSuccessFuture(final Function<T, CompletableFuture<O>> mapper) {
            return CompletableFuture.completedFuture(this.self());
        }
        
        @Override
        public <O> ArgumentParseResult<O> flatMapSuccess(final Function<T, ArgumentParseResult<O>> mapper) {
            return this.self();
        }
        
        @Override
        public <O> ArgumentParseResult<O> mapSuccess(final Function<T, O> mapper) {
            return this.self();
        }
        
        private <O> ArgumentParseResult<O> self() {
            return (ArgumentParseResult<O>)this;
        }
    }
}
