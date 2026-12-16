// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Queue;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.time.Duration;

public final class Sinks
{
    private Sinks() {
    }
    
    public static <T> Empty<T> empty() {
        return SinksSpecs.DEFAULT_SINKS.empty();
    }
    
    public static <T> One<T> one() {
        return SinksSpecs.DEFAULT_SINKS.one();
    }
    
    public static ManySpec many() {
        return SinksSpecs.DEFAULT_SINKS.many();
    }
    
    public static RootSpec unsafe() {
        return SinksSpecs.UNSAFE_ROOT_SPEC;
    }
    
    public enum EmitResult
    {
        OK, 
        FAIL_TERMINATED, 
        FAIL_OVERFLOW, 
        FAIL_CANCELLED, 
        FAIL_NON_SERIALIZED, 
        FAIL_ZERO_SUBSCRIBER;
        
        public boolean isSuccess() {
            return this == EmitResult.OK;
        }
        
        public boolean isFailure() {
            return this != EmitResult.OK;
        }
        
        public void orThrow() {
            if (this == EmitResult.OK) {
                return;
            }
            throw new EmissionException(this);
        }
        
        public void orThrowWithCause(final Throwable cause) {
            if (this == EmitResult.OK) {
                return;
            }
            throw new EmissionException(cause, this);
        }
    }
    
    public static final class EmissionException extends IllegalStateException
    {
        final EmitResult reason;
        
        public EmissionException(final EmitResult reason) {
            this(reason, "Sink emission failed with " + reason);
        }
        
        public EmissionException(final Throwable cause, final EmitResult reason) {
            super("Sink emission failed with " + reason, cause);
            this.reason = reason;
        }
        
        public EmissionException(final EmitResult reason, final String message) {
            super(message);
            this.reason = reason;
        }
        
        public EmitResult getReason() {
            return this.reason;
        }
    }
    
    static class OptimisticEmitFailureHandler implements EmitFailureHandler
    {
        private final long deadline;
        
        OptimisticEmitFailureHandler(final Duration duration) {
            this.deadline = System.nanoTime() + duration.toNanos();
        }
        
        @Override
        public boolean onEmitFailure(final SignalType signalType, final EmitResult emitResult) {
            return emitResult.equals(EmitResult.FAIL_NON_SERIALIZED) && System.nanoTime() < this.deadline;
        }
    }
    
    public interface EmitFailureHandler
    {
        public static final EmitFailureHandler FAIL_FAST = (signalType, emission) -> false;
        
        default EmitFailureHandler busyLooping(final Duration duration) {
            return new OptimisticEmitFailureHandler(duration);
        }
        
        boolean onEmitFailure(final SignalType p0, final EmitResult p1);
    }
    
    public interface One<T> extends Empty<T>
    {
        EmitResult tryEmitValue(@Nullable final T p0);
        
        void emitValue(@Nullable final T p0, final EmitFailureHandler p1);
    }
    
    public interface Empty<T> extends Scannable
    {
        EmitResult tryEmitEmpty();
        
        EmitResult tryEmitError(final Throwable p0);
        
        void emitEmpty(final EmitFailureHandler p0);
        
        void emitError(final Throwable p0, final EmitFailureHandler p1);
        
        int currentSubscriberCount();
        
        Mono<T> asMono();
    }
    
    public interface ManyWithUpstream<T> extends Many<T>
    {
        Disposable subscribeTo(final Publisher<? extends T> p0);
    }
    
    public interface Many<T> extends Scannable
    {
        EmitResult tryEmitNext(final T p0);
        
        EmitResult tryEmitComplete();
        
        EmitResult tryEmitError(final Throwable p0);
        
        void emitNext(final T p0, final EmitFailureHandler p1);
        
        void emitComplete(final EmitFailureHandler p0);
        
        void emitError(final Throwable p0, final EmitFailureHandler p1);
        
        int currentSubscriberCount();
        
        Flux<T> asFlux();
    }
    
    public interface MulticastReplaySpec
    {
         <T> Many<T> all();
        
         <T> Many<T> all(final int p0);
        
         <T> Many<T> latest();
        
         <T> Many<T> latestOrDefault(final T p0);
        
         <T> Many<T> limit(final int p0);
        
         <T> Many<T> limit(final Duration p0);
        
         <T> Many<T> limit(final Duration p0, final Scheduler p1);
        
         <T> Many<T> limit(final int p0, final Duration p1);
        
         <T> Many<T> limit(final int p0, final Duration p1, final Scheduler p2);
    }
    
    public interface MulticastSpec
    {
         <T> Many<T> onBackpressureBuffer();
        
         <T> Many<T> onBackpressureBuffer(final int p0);
        
         <T> Many<T> onBackpressureBuffer(final int p0, final boolean p1);
        
         <T> Many<T> directAllOrNothing();
        
         <T> Many<T> directBestEffort();
    }
    
    public interface UnicastSpec
    {
         <T> Many<T> onBackpressureBuffer();
        
         <T> Many<T> onBackpressureBuffer(final Queue<T> p0);
        
         <T> Many<T> onBackpressureBuffer(final Queue<T> p0, final Disposable p1);
        
         <T> Many<T> onBackpressureError();
    }
    
    public interface ManyWithUpstreamUnsafeSpec
    {
         <T> ManyWithUpstream<T> multicastOnBackpressureBuffer();
        
         <T> ManyWithUpstream<T> multicastOnBackpressureBuffer(final int p0, final boolean p1);
    }
    
    public interface ManySpec
    {
        UnicastSpec unicast();
        
        MulticastSpec multicast();
        
        MulticastReplaySpec replay();
    }
    
    public interface RootSpec
    {
         <T> Empty<T> empty();
        
         <T> One<T> one();
        
        ManySpec many();
        
        ManyWithUpstreamUnsafeSpec manyWithUpstream();
    }
}
