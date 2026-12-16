// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.BiPredicate;
import java.util.function.BiFunction;

interface OnNextFailureStrategy extends BiFunction<Throwable, Object, Throwable>, BiPredicate<Throwable, Object>
{
    public static final String KEY_ON_NEXT_ERROR_STRATEGY = "ru.elementcraft.commons.__libraries__.reactor.onNextError.localStrategy";
    public static final OnNextFailureStrategy STOP = new OnNextFailureStrategy() {
        @Override
        public boolean test(final Throwable error, @Nullable final Object value) {
            return false;
        }
        
        @Override
        public Throwable process(final Throwable error, @Nullable final Object value, final Context context) {
            Exceptions.throwIfFatal(error);
            final Throwable iee = new IllegalStateException("STOP strategy cannot process errors");
            iee.addSuppressed(error);
            return iee;
        }
    };
    public static final OnNextFailureStrategy RESUME_DROP = new ResumeDropStrategy(null);
    
    @Nullable
    default Throwable apply(final Throwable throwable, @Nullable final Object o) {
        return this.process(throwable, o, Context.empty());
    }
    
    boolean test(final Throwable p0, @Nullable final Object p1);
    
    @Nullable
    Throwable process(final Throwable p0, @Nullable final Object p1, final Context p2);
    
    default OnNextFailureStrategy stop() {
        return OnNextFailureStrategy.STOP;
    }
    
    default OnNextFailureStrategy resumeDrop() {
        return OnNextFailureStrategy.RESUME_DROP;
    }
    
    default OnNextFailureStrategy resumeDropIf(final Predicate<Throwable> causePredicate) {
        return new ResumeDropStrategy(causePredicate);
    }
    
    default OnNextFailureStrategy resume(final BiConsumer<Throwable, Object> errorConsumer) {
        return new ResumeStrategy(null, errorConsumer);
    }
    
    default OnNextFailureStrategy resumeIf(final Predicate<Throwable> causePredicate, final BiConsumer<Throwable, Object> errorConsumer) {
        return new ResumeStrategy(causePredicate, errorConsumer);
    }
    
    public static final class ResumeStrategy implements OnNextFailureStrategy
    {
        final Predicate<Throwable> errorPredicate;
        final BiConsumer<Throwable, Object> errorConsumer;
        
        ResumeStrategy(@Nullable final Predicate<Throwable> errorPredicate, final BiConsumer<Throwable, Object> errorConsumer) {
            this.errorPredicate = errorPredicate;
            this.errorConsumer = errorConsumer;
        }
        
        @Override
        public boolean test(final Throwable error, @Nullable final Object value) {
            return this.errorPredicate == null || this.errorPredicate.test(error);
        }
        
        @Nullable
        @Override
        public Throwable process(final Throwable error, @Nullable final Object value, final Context context) {
            if (this.errorPredicate == null) {
                Exceptions.throwIfFatal(error);
            }
            else if (!this.errorPredicate.test(error)) {
                Exceptions.throwIfFatal(error);
                return error;
            }
            try {
                this.errorConsumer.accept(error, value);
                return null;
            }
            catch (final Throwable e) {
                return Exceptions.addSuppressed(e, error);
            }
        }
    }
    
    public static final class ResumeDropStrategy implements OnNextFailureStrategy
    {
        final Predicate<Throwable> errorPredicate;
        
        ResumeDropStrategy(@Nullable final Predicate<Throwable> errorPredicate) {
            this.errorPredicate = errorPredicate;
        }
        
        @Override
        public boolean test(final Throwable error, @Nullable final Object value) {
            return this.errorPredicate == null || this.errorPredicate.test(error);
        }
        
        @Nullable
        @Override
        public Throwable process(final Throwable error, @Nullable final Object value, final Context context) {
            if (this.errorPredicate == null) {
                Exceptions.throwIfFatal(error);
            }
            else if (!this.errorPredicate.test(error)) {
                Exceptions.throwIfFatal(error);
                return error;
            }
            try {
                if (value != null) {
                    Operators.onNextDropped(value, context);
                }
                Operators.onErrorDropped(error, context);
                return null;
            }
            catch (final Throwable e) {
                return Exceptions.addSuppressed(e, error);
            }
        }
    }
    
    public static final class LambdaOnNextErrorStrategy implements OnNextFailureStrategy
    {
        private final BiFunction<? super Throwable, Object, ? extends Throwable> delegateProcessor;
        private final BiPredicate<? super Throwable, Object> delegatePredicate;
        
        public LambdaOnNextErrorStrategy(final BiFunction<? super Throwable, Object, ? extends Throwable> delegateProcessor) {
            this.delegateProcessor = delegateProcessor;
            if (delegateProcessor instanceof BiPredicate) {
                this.delegatePredicate = (BiPredicate)delegateProcessor;
            }
            else {
                this.delegatePredicate = ((e, v) -> true);
            }
        }
        
        @Override
        public boolean test(final Throwable error, @Nullable final Object value) {
            return this.delegatePredicate.test(error, value);
        }
        
        @Nullable
        @Override
        public Throwable process(final Throwable error, @Nullable final Object value, final Context ignored) {
            return (Throwable)this.delegateProcessor.apply(error, value);
        }
    }
}
