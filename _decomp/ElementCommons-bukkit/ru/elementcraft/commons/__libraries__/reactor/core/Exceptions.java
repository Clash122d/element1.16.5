// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core;

import ru.elementcraft.commons.__libraries__.reactor.util.Loggers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;

public abstract class Exceptions
{
    private static final Logger LOGGER;
    public static final String BACKPRESSURE_ERROR_QUEUE_FULL = "Queue is full: Reactive Streams source doesn't respect backpressure";
    public static final Throwable TERMINATED;
    static final RejectedExecutionException REJECTED_EXECUTION;
    static final RejectedExecutionException NOT_TIME_CAPABLE_REJECTED_EXECUTION;
    
    public static <T> boolean addThrowable(final AtomicReferenceFieldUpdater<T, Throwable> field, final T instance, final Throwable exception) {
        while (true) {
            final Throwable current = field.get(instance);
            if (current == Exceptions.TERMINATED) {
                return false;
            }
            if (current instanceof CompositeException) {
                current.addSuppressed(exception);
                return true;
            }
            Throwable update;
            if (current == null) {
                update = exception;
            }
            else {
                update = multiple(current, exception);
            }
            if (field.compareAndSet(instance, current, update)) {
                return true;
            }
        }
    }
    
    public static Throwable wrapSource(final Throwable throwable) {
        return new SourceException(throwable);
    }
    
    public static RuntimeException multiple(final Throwable... throwables) {
        final CompositeException multiple = new CompositeException();
        if (throwables != null) {
            for (final Throwable t : throwables) {
                multiple.addSuppressed(t);
            }
        }
        return multiple;
    }
    
    public static RuntimeException multiple(final Iterable<Throwable> throwables) {
        final CompositeException multiple = new CompositeException();
        if (throwables != null) {
            for (final Throwable t : throwables) {
                multiple.addSuppressed(t);
            }
        }
        return multiple;
    }
    
    public static RuntimeException bubble(final Throwable t) {
        throwIfFatal(t);
        return new BubblingException(t);
    }
    
    public static IllegalStateException duplicateOnSubscribeException() {
        return new IllegalStateException("Spec. Rule 2.12 - Subscriber.onSubscribe MUST NOT be called more than once (based on object equality)");
    }
    
    public static UnsupportedOperationException errorCallbackNotImplemented(final Throwable cause) {
        Objects.requireNonNull(cause, "cause");
        return new ErrorCallbackNotImplemented(cause);
    }
    
    public static RuntimeException failWithCancel() {
        return new CancelException();
    }
    
    public static IllegalStateException failWithOverflow() {
        return new OverflowException("The receiver is overrun by more signals than expected (bounded queue...)");
    }
    
    public static IllegalStateException failWithOverflow(final String message) {
        return new OverflowException(message);
    }
    
    public static RejectedExecutionException failWithRejected() {
        return Exceptions.REJECTED_EXECUTION;
    }
    
    public static RejectedExecutionException failWithRejectedNotTimeCapable() {
        return Exceptions.NOT_TIME_CAPABLE_REJECTED_EXECUTION;
    }
    
    public static RejectedExecutionException failWithRejected(final Throwable cause) {
        if (cause instanceof ReactorRejectedExecutionException) {
            return (RejectedExecutionException)cause;
        }
        return new ReactorRejectedExecutionException("Scheduler unavailable", cause);
    }
    
    public static RejectedExecutionException failWithRejected(final String message) {
        return new ReactorRejectedExecutionException(message);
    }
    
    public static RuntimeException retryExhausted(final String message, @Nullable final Throwable cause) {
        return (cause == null) ? new RetryExhaustedException(message) : new RetryExhaustedException(message, cause);
    }
    
    public static boolean isOverflow(@Nullable final Throwable t) {
        return t instanceof OverflowException;
    }
    
    public static boolean isBubbling(@Nullable final Throwable t) {
        return t instanceof BubblingException;
    }
    
    public static boolean isCancel(@Nullable final Throwable t) {
        return t instanceof CancelException;
    }
    
    public static boolean isErrorCallbackNotImplemented(@Nullable final Throwable t) {
        return t instanceof ErrorCallbackNotImplemented;
    }
    
    public static boolean isMultiple(@Nullable final Throwable t) {
        return t instanceof CompositeException;
    }
    
    public static boolean isRetryExhausted(@Nullable final Throwable t) {
        return t instanceof RetryExhaustedException;
    }
    
    public static boolean isTraceback(@Nullable final Throwable t) {
        return t != null && "ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxOnAssembly.OnAssemblyException".equals(t.getClass().getCanonicalName());
    }
    
    public static IllegalArgumentException nullOrNegativeRequestException(final long elements) {
        return new IllegalArgumentException("Spec. Rule 3.9 - Cannot request a non strictly positive number: " + elements);
    }
    
    public static RuntimeException propagate(final Throwable t) {
        throwIfFatal(t);
        if (t instanceof RuntimeException) {
            return (RuntimeException)t;
        }
        return new ReactiveException(t);
    }
    
    @Nullable
    public static <T> Throwable terminate(final AtomicReferenceFieldUpdater<T, Throwable> field, final T instance) {
        Throwable current = field.get(instance);
        if (current != Exceptions.TERMINATED) {
            current = field.getAndSet(instance, Exceptions.TERMINATED);
        }
        return current;
    }
    
    public static boolean isJvmFatal(@Nullable final Throwable t) {
        return t instanceof VirtualMachineError || t instanceof ThreadDeath || t instanceof LinkageError;
    }
    
    public static boolean isFatal(@Nullable final Throwable t) {
        return isFatalButNotJvmFatal(t) || isJvmFatal(t);
    }
    
    static boolean isFatalButNotJvmFatal(@Nullable final Throwable t) {
        return t instanceof BubblingException || t instanceof ErrorCallbackNotImplemented;
    }
    
    public static void throwIfFatal(@Nullable final Throwable t) {
        if (t == null) {
            return;
        }
        if (isFatalButNotJvmFatal(t)) {
            Exceptions.LOGGER.warn("throwIfFatal detected a fatal exception, which is thrown and logged below:", t);
            throw (RuntimeException)t;
        }
        if (isJvmFatal(t)) {
            Exceptions.LOGGER.warn("throwIfFatal detected a jvm fatal exception, which is thrown and logged below:", t);
            throw (Error)t;
        }
    }
    
    public static void throwIfJvmFatal(@Nullable final Throwable t) {
        if (t == null) {
            return;
        }
        if (!isJvmFatal(t)) {
            return;
        }
        Exceptions.LOGGER.warn("throwIfJvmFatal detected a jvm fatal exception, which is thrown and logged below:", t);
        assert t instanceof Error;
        throw (Error)t;
    }
    
    public static Throwable unwrap(final Throwable t) {
        Throwable _t;
        for (_t = t; _t instanceof ReactiveException; _t = _t.getCause()) {}
        return (_t == null) ? t : _t;
    }
    
    public static List<Throwable> unwrapMultiple(@Nullable final Throwable potentialMultiple) {
        if (potentialMultiple == null) {
            return Collections.emptyList();
        }
        if (isMultiple(potentialMultiple)) {
            return Arrays.asList(potentialMultiple.getSuppressed());
        }
        return Collections.singletonList(potentialMultiple);
    }
    
    public static List<Throwable> unwrapMultipleExcludingTracebacks(@Nullable final Throwable potentialMultiple) {
        if (potentialMultiple == null) {
            return Collections.emptyList();
        }
        if (isMultiple(potentialMultiple)) {
            final Throwable[] suppressed = potentialMultiple.getSuppressed();
            final List<Throwable> filtered = new ArrayList<Throwable>(suppressed.length);
            for (final Throwable t : suppressed) {
                if (!isTraceback(t)) {
                    filtered.add(t);
                }
            }
            return filtered;
        }
        return Collections.singletonList(potentialMultiple);
    }
    
    public static final RuntimeException addSuppressed(final RuntimeException original, final Throwable suppressed) {
        if (original == suppressed) {
            return original;
        }
        if (original == Exceptions.REJECTED_EXECUTION || original == Exceptions.NOT_TIME_CAPABLE_REJECTED_EXECUTION) {
            final RejectedExecutionException ree = new RejectedExecutionException(original.getMessage());
            ree.addSuppressed(suppressed);
            return ree;
        }
        original.addSuppressed(suppressed);
        return original;
    }
    
    public static final Throwable addSuppressed(final Throwable original, final Throwable suppressed) {
        if (original == suppressed) {
            return original;
        }
        if (original == Exceptions.TERMINATED) {
            return original;
        }
        if (original == Exceptions.REJECTED_EXECUTION || original == Exceptions.NOT_TIME_CAPABLE_REJECTED_EXECUTION) {
            final RejectedExecutionException ree = new RejectedExecutionException(original.getMessage());
            ree.addSuppressed(suppressed);
            return ree;
        }
        original.addSuppressed(suppressed);
        return original;
    }
    
    Exceptions() {
    }
    
    static {
        LOGGER = Loggers.getLogger(Exceptions.class);
        TERMINATED = new StaticThrowable("Operator has been terminated");
        REJECTED_EXECUTION = new StaticRejectedExecutionException("Scheduler unavailable");
        NOT_TIME_CAPABLE_REJECTED_EXECUTION = new StaticRejectedExecutionException("Scheduler is not capable of time-based scheduling");
    }
    
    static class CompositeException extends ReactiveException
    {
        private static final long serialVersionUID = 8070744939537687606L;
        
        CompositeException() {
            super("Multiple exceptions");
        }
    }
    
    static class BubblingException extends ReactiveException
    {
        private static final long serialVersionUID = 2491425277432776142L;
        
        BubblingException(final String message) {
            super(message);
        }
        
        BubblingException(final Throwable cause) {
            super(cause);
        }
    }
    
    static class ReactiveException extends RuntimeException
    {
        private static final long serialVersionUID = 2491425227432776143L;
        
        ReactiveException(final Throwable cause) {
            super(cause);
        }
        
        ReactiveException(final String message) {
            super(message);
        }
        
        @Override
        public synchronized Throwable fillInStackTrace() {
            return (this.getCause() != null) ? this.getCause().fillInStackTrace() : super.fillInStackTrace();
        }
    }
    
    public static class SourceException extends ReactiveException
    {
        private static final long serialVersionUID = 5747581575202629465L;
        
        SourceException(final Throwable cause) {
            super(cause);
        }
    }
    
    static final class ErrorCallbackNotImplemented extends UnsupportedOperationException
    {
        private static final long serialVersionUID = 2491425227432776143L;
        
        ErrorCallbackNotImplemented(final Throwable cause) {
            super(cause);
        }
        
        @Override
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }
    
    static final class CancelException extends BubblingException
    {
        private static final long serialVersionUID = 2491425227432776144L;
        
        CancelException() {
            super("The subscriber has denied dispatching");
        }
    }
    
    static final class OverflowException extends IllegalStateException
    {
        OverflowException(final String s) {
            super(s);
        }
    }
    
    static final class RetryExhaustedException extends IllegalStateException
    {
        RetryExhaustedException(final String message) {
            super(message);
        }
        
        RetryExhaustedException(final String message, final Throwable cause) {
            super(message, cause);
        }
    }
    
    static class ReactorRejectedExecutionException extends RejectedExecutionException
    {
        ReactorRejectedExecutionException(final String message, final Throwable cause) {
            super(message, cause);
        }
        
        ReactorRejectedExecutionException(final String message) {
            super(message);
        }
    }
    
    static final class StaticRejectedExecutionException extends RejectedExecutionException
    {
        StaticRejectedExecutionException(final String message, final Throwable cause) {
            super(message, cause);
        }
        
        StaticRejectedExecutionException(final String message) {
            super(message);
        }
        
        @Override
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }
    
    static final class StaticThrowable extends Error
    {
        StaticThrowable(final String message) {
            super(message, null, false, false);
        }
        
        StaticThrowable(final String message, final Throwable cause) {
            super(message, cause, false, false);
        }
        
        StaticThrowable(final Throwable cause) {
            super(cause.toString(), cause, false, false);
        }
    }
}
