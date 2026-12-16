// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

final class SinksSpecs
{
    static final Sinks.RootSpec UNSAFE_ROOT_SPEC;
    static final DefaultSinksSpecs DEFAULT_SINKS;
    
    static {
        UNSAFE_ROOT_SPEC = new UnsafeSpecImpl();
        DEFAULT_SINKS = new DefaultSinksSpecs();
    }
    
    abstract static class AbstractSerializedSink
    {
        volatile int wip;
        static final AtomicIntegerFieldUpdater<AbstractSerializedSink> WIP;
        volatile Thread lockedAt;
        static final AtomicReferenceFieldUpdater<AbstractSerializedSink, Thread> LOCKED_AT;
        
        boolean tryAcquire(final Thread currentThread) {
            if (AbstractSerializedSink.WIP.get(this) == 0 && AbstractSerializedSink.WIP.compareAndSet(this, 0, 1)) {
                AbstractSerializedSink.LOCKED_AT.lazySet(this, currentThread);
            }
            else {
                if (AbstractSerializedSink.LOCKED_AT.get(this) != currentThread) {
                    return false;
                }
                AbstractSerializedSink.WIP.incrementAndGet(this);
            }
            return true;
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(AbstractSerializedSink.class, "wip");
            LOCKED_AT = AtomicReferenceFieldUpdater.newUpdater(AbstractSerializedSink.class, Thread.class, "lockedAt");
        }
    }
    
    static final class UnsafeSpecImpl implements Sinks.RootSpec, Sinks.ManySpec, Sinks.ManyWithUpstreamUnsafeSpec, Sinks.MulticastSpec, Sinks.MulticastReplaySpec
    {
        final Sinks.UnicastSpec unicastSpec;
        
        UnsafeSpecImpl() {
            this.unicastSpec = new UnicastSpecImpl(false);
        }
        
        @Override
        public <T> Sinks.Empty<T> empty() {
            return new SinkEmptyMulticast<T>();
        }
        
        @Override
        public <T> Sinks.One<T> one() {
            return new SinkOneMulticast<T>();
        }
        
        @Override
        public Sinks.ManySpec many() {
            return this;
        }
        
        @Override
        public Sinks.UnicastSpec unicast() {
            return this.unicastSpec;
        }
        
        @Override
        public Sinks.MulticastSpec multicast() {
            return this;
        }
        
        @Override
        public Sinks.MulticastReplaySpec replay() {
            return this;
        }
        
        @Override
        public Sinks.ManyWithUpstreamUnsafeSpec manyWithUpstream() {
            return this;
        }
        
        @Override
        public <T> Sinks.Many<T> onBackpressureBuffer() {
            return new SinkManyEmitterProcessor<T>(true, Queues.SMALL_BUFFER_SIZE);
        }
        
        @Override
        public <T> Sinks.Many<T> onBackpressureBuffer(final int bufferSize) {
            return new SinkManyEmitterProcessor<T>(true, bufferSize);
        }
        
        @Override
        public <T> Sinks.Many<T> onBackpressureBuffer(final int bufferSize, final boolean autoCancel) {
            return new SinkManyEmitterProcessor<T>(autoCancel, bufferSize);
        }
        
        @Override
        public <T> Sinks.Many<T> directAllOrNothing() {
            return new SinkManyBestEffort<T>(true);
        }
        
        @Override
        public <T> Sinks.Many<T> directBestEffort() {
            return new SinkManyBestEffort<T>(false);
        }
        
        @Override
        public <T> Sinks.Many<T> all() {
            return (Sinks.Many<T>)SinkManyReplayProcessor.create();
        }
        
        @Override
        public <T> Sinks.Many<T> all(final int batchSize) {
            return (Sinks.Many<T>)SinkManyReplayProcessor.create(batchSize);
        }
        
        @Override
        public <T> Sinks.Many<T> latest() {
            return (Sinks.Many<T>)SinkManyReplayProcessor.cacheLast();
        }
        
        @Override
        public <T> Sinks.Many<T> latestOrDefault(final T value) {
            return SinkManyReplayProcessor.cacheLastOrDefault(value);
        }
        
        @Override
        public <T> Sinks.Many<T> limit(final int historySize) {
            return (Sinks.Many<T>)SinkManyReplayProcessor.create(historySize);
        }
        
        @Override
        public <T> Sinks.Many<T> limit(final Duration maxAge) {
            return (Sinks.Many<T>)SinkManyReplayProcessor.createTimeout(maxAge);
        }
        
        @Override
        public <T> Sinks.Many<T> limit(final Duration maxAge, final Scheduler scheduler) {
            return (Sinks.Many<T>)SinkManyReplayProcessor.createTimeout(maxAge, scheduler);
        }
        
        @Override
        public <T> Sinks.Many<T> limit(final int historySize, final Duration maxAge) {
            return (Sinks.Many<T>)SinkManyReplayProcessor.createSizeAndTimeout(historySize, maxAge);
        }
        
        @Override
        public <T> Sinks.Many<T> limit(final int historySize, final Duration maxAge, final Scheduler scheduler) {
            return (Sinks.Many<T>)SinkManyReplayProcessor.createSizeAndTimeout(historySize, maxAge, scheduler);
        }
        
        @Override
        public <T> Sinks.ManyWithUpstream<T> multicastOnBackpressureBuffer() {
            return new SinkManyEmitterProcessor<T>(true, Queues.SMALL_BUFFER_SIZE);
        }
        
        @Override
        public <T> Sinks.ManyWithUpstream<T> multicastOnBackpressureBuffer(final int bufferSize, final boolean autoCancel) {
            return new SinkManyEmitterProcessor<T>(autoCancel, bufferSize);
        }
    }
    
    static final class DefaultSinksSpecs implements Sinks.ManySpec, Sinks.MulticastSpec, Sinks.MulticastReplaySpec
    {
        final Sinks.UnicastSpec unicastSpec;
        
        DefaultSinksSpecs() {
            this.unicastSpec = new UnicastSpecImpl(true);
        }
        
         <T, EMPTY extends Sinks.Empty<T> & ContextHolder> Sinks.Empty<T> wrapEmpty(final EMPTY original) {
            return new SinkEmptySerialized<T>(original, original);
        }
        
         <T, ONE extends Sinks.One<T> & ContextHolder> Sinks.One<T> wrapOne(final ONE original) {
            return new SinkOneSerialized<T>(original, original);
        }
        
         <T, MANY extends Sinks.Many<T> & ContextHolder> Sinks.Many<T> wrapMany(final MANY original) {
            return new SinkManySerialized<T>(original, original);
        }
        
        Sinks.ManySpec many() {
            return this;
        }
        
         <T> Sinks.Empty<T> empty() {
            return this.wrapEmpty(new SinkEmptyMulticast());
        }
        
         <T> Sinks.One<T> one() {
            return this.wrapOne(new SinkOneMulticast());
        }
        
        @Override
        public Sinks.UnicastSpec unicast() {
            return this.unicastSpec;
        }
        
        @Override
        public Sinks.MulticastSpec multicast() {
            return this;
        }
        
        @Override
        public Sinks.MulticastReplaySpec replay() {
            return this;
        }
        
        @Override
        public <T> Sinks.Many<T> onBackpressureBuffer() {
            return this.wrapMany(new SinkManyEmitterProcessor(true, Queues.SMALL_BUFFER_SIZE));
        }
        
        @Override
        public <T> Sinks.Many<T> onBackpressureBuffer(final int bufferSize) {
            return this.wrapMany(new SinkManyEmitterProcessor(true, bufferSize));
        }
        
        @Override
        public <T> Sinks.Many<T> onBackpressureBuffer(final int bufferSize, final boolean autoCancel) {
            return this.wrapMany(new SinkManyEmitterProcessor(autoCancel, bufferSize));
        }
        
        @Override
        public <T> Sinks.Many<T> directAllOrNothing() {
            final SinkManyBestEffort<T> original = SinkManyBestEffort.createAllOrNothing();
            return this.wrapMany(original);
        }
        
        @Override
        public <T> Sinks.Many<T> directBestEffort() {
            final SinkManyBestEffort<T> original = SinkManyBestEffort.createBestEffort();
            return this.wrapMany(original);
        }
        
        @Override
        public <T> Sinks.Many<T> all() {
            final SinkManyReplayProcessor<T> original = SinkManyReplayProcessor.create();
            return this.wrapMany(original);
        }
        
        @Override
        public <T> Sinks.Many<T> all(final int batchSize) {
            final SinkManyReplayProcessor<T> original = SinkManyReplayProcessor.create(batchSize, true);
            return this.wrapMany(original);
        }
        
        @Override
        public <T> Sinks.Many<T> latest() {
            final SinkManyReplayProcessor<T> original = SinkManyReplayProcessor.cacheLast();
            return this.wrapMany(original);
        }
        
        @Override
        public <T> Sinks.Many<T> latestOrDefault(final T value) {
            final SinkManyReplayProcessor<T> original = SinkManyReplayProcessor.cacheLastOrDefault(value);
            return this.wrapMany(original);
        }
        
        @Override
        public <T> Sinks.Many<T> limit(final int historySize) {
            if (historySize <= 0) {
                throw new IllegalArgumentException("historySize must be > 0");
            }
            final SinkManyReplayProcessor<T> original = SinkManyReplayProcessor.create(historySize);
            return this.wrapMany(original);
        }
        
        @Override
        public <T> Sinks.Many<T> limit(final Duration maxAge) {
            final SinkManyReplayProcessor<T> original = SinkManyReplayProcessor.createTimeout(maxAge);
            return this.wrapMany(original);
        }
        
        @Override
        public <T> Sinks.Many<T> limit(final Duration maxAge, final Scheduler scheduler) {
            final SinkManyReplayProcessor<T> original = SinkManyReplayProcessor.createTimeout(maxAge, scheduler);
            return this.wrapMany(original);
        }
        
        @Override
        public <T> Sinks.Many<T> limit(final int historySize, final Duration maxAge) {
            if (historySize <= 0) {
                throw new IllegalArgumentException("historySize must be > 0");
            }
            final SinkManyReplayProcessor<T> original = SinkManyReplayProcessor.createSizeAndTimeout(historySize, maxAge);
            return this.wrapMany(original);
        }
        
        @Override
        public <T> Sinks.Many<T> limit(final int historySize, final Duration maxAge, final Scheduler scheduler) {
            if (historySize <= 0) {
                throw new IllegalArgumentException("historySize must be > 0");
            }
            final SinkManyReplayProcessor<T> original = SinkManyReplayProcessor.createSizeAndTimeout(historySize, maxAge, scheduler);
            return this.wrapMany(original);
        }
    }
    
    static final class UnicastSpecImpl implements Sinks.UnicastSpec
    {
        final boolean serialized;
        
        UnicastSpecImpl(final boolean serialized) {
            this.serialized = serialized;
        }
        
         <T, MANY extends Sinks.Many<T> & ContextHolder> Sinks.Many<T> wrapMany(final MANY original) {
            if (this.serialized) {
                return new SinkManySerialized<T>(original, original);
            }
            return original;
        }
        
        @Override
        public <T> Sinks.Many<T> onBackpressureBuffer() {
            final SinkManyUnicast<T> original = SinkManyUnicast.create();
            return this.wrapMany(original);
        }
        
        @Override
        public <T> Sinks.Many<T> onBackpressureBuffer(final Queue<T> queue) {
            final SinkManyUnicast<T> original = SinkManyUnicast.create(queue);
            return this.wrapMany(original);
        }
        
        @Override
        public <T> Sinks.Many<T> onBackpressureBuffer(final Queue<T> queue, final Disposable endCallback) {
            final SinkManyUnicast<T> original = SinkManyUnicast.create(queue, endCallback);
            return this.wrapMany(original);
        }
        
        @Override
        public <T> Sinks.Many<T> onBackpressureError() {
            final SinkManyUnicastNoBackpressure<T> original = SinkManyUnicastNoBackpressure.create();
            return this.wrapMany(original);
        }
    }
}
