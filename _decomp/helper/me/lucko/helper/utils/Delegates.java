// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils;

import me.lucko.helper.interfaces.Delegate;
import java.util.function.Function;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.function.BiConsumer;
import java.util.concurrent.Callable;
import java.util.function.Supplier;
import java.util.function.Consumer;

public final class Delegates
{
    public static <T> Consumer<T> runnableToConsumer(final Runnable runnable) {
        return new RunnableToConsumer<T>(runnable);
    }
    
    public static Supplier<Void> runnableToSupplier(final Runnable runnable) {
        return new RunnableToSupplier<Void>(runnable);
    }
    
    public static <T> Supplier<T> callableToSupplier(final Callable<T> callable) {
        return new CallableToSupplier<T>(callable);
    }
    
    public static <T, U> BiConsumer<T, U> consumerToBiConsumerFirst(final Consumer<T> consumer) {
        return new ConsumerToBiConsumerFirst<T, U>(consumer);
    }
    
    public static <T, U> BiConsumer<T, U> consumerToBiConsumerSecond(final Consumer<U> consumer) {
        return new ConsumerToBiConsumerSecond<T, U>(consumer);
    }
    
    public static <T, U> BiPredicate<T, U> predicateToBiPredicateFirst(final Predicate<T> predicate) {
        return new PredicateToBiPredicateFirst<T, U>(predicate);
    }
    
    public static <T, U> BiPredicate<T, U> predicateToBiPredicateSecond(final Predicate<U> predicate) {
        return new PredicateToBiPredicateSecond<T, U>(predicate);
    }
    
    public static <T, U> Function<T, U> consumerToFunction(final Consumer<T> consumer) {
        return new ConsumerToFunction<T, U>(consumer);
    }
    
    public static <T, U> Function<T, U> runnableToFunction(final Runnable runnable) {
        return new RunnableToFunction<T, U>(runnable);
    }
    
    private Delegates() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    private abstract static class AbstractDelegate<T> implements Delegate<T>
    {
        final T delegate;
        
        AbstractDelegate(final T delegate) {
            this.delegate = delegate;
        }
        
        @Override
        public T getDelegate() {
            return this.delegate;
        }
    }
    
    private static final class RunnableToConsumer<T> extends AbstractDelegate<Runnable> implements Consumer<T>
    {
        RunnableToConsumer(final Runnable delegate) {
            super(delegate);
        }
        
        @Override
        public void accept(final T t) {
            ((Runnable)this.delegate).run();
        }
    }
    
    private static final class CallableToSupplier<T> extends AbstractDelegate<Callable<T>> implements Supplier<T>
    {
        CallableToSupplier(final Callable<T> delegate) {
            super(delegate);
        }
        
        @Override
        public T get() {
            try {
                return ((Callable)this.delegate).call();
            }
            catch (final RuntimeException | Error e) {
                throw e;
            }
            catch (final Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }
    
    private static final class RunnableToSupplier<T> extends AbstractDelegate<Runnable> implements Supplier<T>
    {
        RunnableToSupplier(final Runnable delegate) {
            super(delegate);
        }
        
        @Override
        public T get() {
            ((Runnable)this.delegate).run();
            return null;
        }
    }
    
    private static final class ConsumerToBiConsumerFirst<T, U> extends AbstractDelegate<Consumer<T>> implements BiConsumer<T, U>
    {
        ConsumerToBiConsumerFirst(final Consumer<T> delegate) {
            super(delegate);
        }
        
        @Override
        public void accept(final T t, final U u) {
            ((Consumer)this.delegate).accept(t);
        }
    }
    
    private static final class ConsumerToBiConsumerSecond<T, U> extends AbstractDelegate<Consumer<U>> implements BiConsumer<T, U>
    {
        ConsumerToBiConsumerSecond(final Consumer<U> delegate) {
            super(delegate);
        }
        
        @Override
        public void accept(final T t, final U u) {
            ((Consumer)this.delegate).accept(u);
        }
    }
    
    private static final class PredicateToBiPredicateFirst<T, U> extends AbstractDelegate<Predicate<T>> implements BiPredicate<T, U>
    {
        PredicateToBiPredicateFirst(final Predicate<T> delegate) {
            super(delegate);
        }
        
        @Override
        public boolean test(final T t, final U u) {
            return ((Predicate)this.delegate).test(t);
        }
    }
    
    private static final class PredicateToBiPredicateSecond<T, U> extends AbstractDelegate<Predicate<U>> implements BiPredicate<T, U>
    {
        PredicateToBiPredicateSecond(final Predicate<U> delegate) {
            super(delegate);
        }
        
        @Override
        public boolean test(final T t, final U u) {
            return ((Predicate)this.delegate).test(u);
        }
    }
    
    private static final class ConsumerToFunction<T, R> extends AbstractDelegate<Consumer<T>> implements Function<T, R>
    {
        ConsumerToFunction(final Consumer<T> delegate) {
            super(delegate);
        }
        
        @Override
        public R apply(final T t) {
            ((Consumer)this.delegate).accept(t);
            return null;
        }
    }
    
    private static final class RunnableToFunction<T, R> extends AbstractDelegate<Runnable> implements Function<T, R>
    {
        RunnableToFunction(final Runnable delegate) {
            super(delegate);
        }
        
        @Override
        public R apply(final T t) {
            ((Runnable)this.delegate).run();
            return null;
        }
    }
}
