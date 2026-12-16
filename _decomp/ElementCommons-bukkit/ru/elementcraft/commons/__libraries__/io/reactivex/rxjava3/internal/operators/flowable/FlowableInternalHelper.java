// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.flowables.ConnectableFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Emitter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;

public final class FlowableInternalHelper
{
    private FlowableInternalHelper() {
        throw new IllegalStateException("No instances!");
    }
    
    public static <T, S> BiFunction<S, Emitter<T>, S> simpleGenerator(final Consumer<Emitter<T>> consumer) {
        return new SimpleGenerator<T, S>(consumer);
    }
    
    public static <T, S> BiFunction<S, Emitter<T>, S> simpleBiGenerator(final BiConsumer<S, Emitter<T>> consumer) {
        return new SimpleBiGenerator<T, S>(consumer);
    }
    
    public static <T, U> Function<T, Publisher<T>> itemDelay(final Function<? super T, ? extends Publisher<U>> itemDelay) {
        return new ItemDelayFunction<T, Object>(itemDelay);
    }
    
    public static <T> Consumer<T> subscriberOnNext(final Subscriber<T> subscriber) {
        return new SubscriberOnNext<T>(subscriber);
    }
    
    public static <T> Consumer<Throwable> subscriberOnError(final Subscriber<T> subscriber) {
        return new SubscriberOnError<Object>(subscriber);
    }
    
    public static <T> Action subscriberOnComplete(final Subscriber<T> subscriber) {
        return new SubscriberOnComplete<Object>(subscriber);
    }
    
    public static <T, U, R> Function<T, Publisher<R>> flatMapWithCombiner(final Function<? super T, ? extends Publisher<? extends U>> mapper, final BiFunction<? super T, ? super U, ? extends R> combiner) {
        return new FlatMapWithCombinerOuter<T, R, Object>(combiner, mapper);
    }
    
    public static <T, U> Function<T, Publisher<U>> flatMapIntoIterable(final Function<? super T, ? extends Iterable<? extends U>> mapper) {
        return new FlatMapIntoIterable<T, U>(mapper);
    }
    
    public static <T> Supplier<ConnectableFlowable<T>> replaySupplier(final Flowable<T> parent) {
        return new ReplaySupplier<T>(parent);
    }
    
    public static <T> Supplier<ConnectableFlowable<T>> replaySupplier(final Flowable<T> parent, final int bufferSize, final boolean eagerTruncate) {
        return new BufferedReplaySupplier<T>(parent, bufferSize, eagerTruncate);
    }
    
    public static <T> Supplier<ConnectableFlowable<T>> replaySupplier(final Flowable<T> parent, final int bufferSize, final long time, final TimeUnit unit, final Scheduler scheduler, final boolean eagerTruncate) {
        return new BufferedTimedReplay<T>(parent, bufferSize, time, unit, scheduler, eagerTruncate);
    }
    
    public static <T> Supplier<ConnectableFlowable<T>> replaySupplier(final Flowable<T> parent, final long time, final TimeUnit unit, final Scheduler scheduler, final boolean eagerTruncate) {
        return new TimedReplay<T>(parent, time, unit, scheduler, eagerTruncate);
    }
    
    static final class SimpleGenerator<T, S> implements BiFunction<S, Emitter<T>, S>
    {
        final Consumer<Emitter<T>> consumer;
        
        SimpleGenerator(final Consumer<Emitter<T>> consumer) {
            this.consumer = consumer;
        }
        
        @Override
        public S apply(final S t1, final Emitter<T> t2) throws Throwable {
            this.consumer.accept(t2);
            return t1;
        }
    }
    
    static final class SimpleBiGenerator<T, S> implements BiFunction<S, Emitter<T>, S>
    {
        final BiConsumer<S, Emitter<T>> consumer;
        
        SimpleBiGenerator(final BiConsumer<S, Emitter<T>> consumer) {
            this.consumer = consumer;
        }
        
        @Override
        public S apply(final S t1, final Emitter<T> t2) throws Throwable {
            this.consumer.accept(t1, t2);
            return t1;
        }
    }
    
    static final class ItemDelayFunction<T, U> implements Function<T, Publisher<T>>
    {
        final Function<? super T, ? extends Publisher<U>> itemDelay;
        
        ItemDelayFunction(final Function<? super T, ? extends Publisher<U>> itemDelay) {
            this.itemDelay = itemDelay;
        }
        
        @Override
        public Publisher<T> apply(final T v) throws Throwable {
            final Publisher<U> p = Objects.requireNonNull((Publisher<U>)this.itemDelay.apply(v), "The itemDelay returned a null Publisher");
            return new FlowableTakePublisher<Object>((Publisher<Object>)p, 1L).map((Function<? super Object, ? extends T>)Functions.justFunction(v)).defaultIfEmpty(v);
        }
    }
    
    static final class SubscriberOnNext<T> implements Consumer<T>
    {
        final Subscriber<T> subscriber;
        
        SubscriberOnNext(final Subscriber<T> subscriber) {
            this.subscriber = subscriber;
        }
        
        @Override
        public void accept(final T v) {
            this.subscriber.onNext(v);
        }
    }
    
    static final class SubscriberOnError<T> implements Consumer<Throwable>
    {
        final Subscriber<T> subscriber;
        
        SubscriberOnError(final Subscriber<T> subscriber) {
            this.subscriber = subscriber;
        }
        
        @Override
        public void accept(final Throwable v) {
            this.subscriber.onError(v);
        }
    }
    
    static final class SubscriberOnComplete<T> implements Action
    {
        final Subscriber<T> subscriber;
        
        SubscriberOnComplete(final Subscriber<T> subscriber) {
            this.subscriber = subscriber;
        }
        
        @Override
        public void run() {
            this.subscriber.onComplete();
        }
    }
    
    static final class FlatMapWithCombinerInner<U, R, T> implements Function<U, R>
    {
        private final BiFunction<? super T, ? super U, ? extends R> combiner;
        private final T t;
        
        FlatMapWithCombinerInner(final BiFunction<? super T, ? super U, ? extends R> combiner, final T t) {
            this.combiner = combiner;
            this.t = t;
        }
        
        @Override
        public R apply(final U w) throws Throwable {
            return (R)this.combiner.apply((Object)this.t, (Object)w);
        }
    }
    
    static final class FlatMapWithCombinerOuter<T, R, U> implements Function<T, Publisher<R>>
    {
        private final BiFunction<? super T, ? super U, ? extends R> combiner;
        private final Function<? super T, ? extends Publisher<? extends U>> mapper;
        
        FlatMapWithCombinerOuter(final BiFunction<? super T, ? super U, ? extends R> combiner, final Function<? super T, ? extends Publisher<? extends U>> mapper) {
            this.combiner = combiner;
            this.mapper = mapper;
        }
        
        @Override
        public Publisher<R> apply(final T t) throws Throwable {
            final Publisher<U> u = Objects.requireNonNull((Publisher<U>)this.mapper.apply(t), "The mapper returned a null Publisher");
            return (Publisher<R>)new FlowableMapPublisher((Publisher<Object>)u, new FlatMapWithCombinerInner<Object, Object, Object>((BiFunction<?, ? super Object, ?>)this.combiner, t));
        }
    }
    
    static final class FlatMapIntoIterable<T, U> implements Function<T, Publisher<U>>
    {
        private final Function<? super T, ? extends Iterable<? extends U>> mapper;
        
        FlatMapIntoIterable(final Function<? super T, ? extends Iterable<? extends U>> mapper) {
            this.mapper = mapper;
        }
        
        @Override
        public Publisher<U> apply(final T t) throws Throwable {
            return new FlowableFromIterable<U>(Objects.requireNonNull((Iterable<? extends U>)this.mapper.apply(t), "The mapper returned a null Iterable"));
        }
    }
    
    public enum RequestMax implements Consumer<Subscription>
    {
        INSTANCE;
        
        @Override
        public void accept(final Subscription t) {
            t.request(Long.MAX_VALUE);
        }
    }
    
    static final class ReplaySupplier<T> implements Supplier<ConnectableFlowable<T>>
    {
        final Flowable<T> parent;
        
        ReplaySupplier(final Flowable<T> parent) {
            this.parent = parent;
        }
        
        @Override
        public ConnectableFlowable<T> get() {
            return this.parent.replay();
        }
    }
    
    static final class BufferedReplaySupplier<T> implements Supplier<ConnectableFlowable<T>>
    {
        final Flowable<T> parent;
        final int bufferSize;
        final boolean eagerTruncate;
        
        BufferedReplaySupplier(final Flowable<T> parent, final int bufferSize, final boolean eagerTruncate) {
            this.parent = parent;
            this.bufferSize = bufferSize;
            this.eagerTruncate = eagerTruncate;
        }
        
        @Override
        public ConnectableFlowable<T> get() {
            return this.parent.replay(this.bufferSize, this.eagerTruncate);
        }
    }
    
    static final class BufferedTimedReplay<T> implements Supplier<ConnectableFlowable<T>>
    {
        final Flowable<T> parent;
        final int bufferSize;
        final long time;
        final TimeUnit unit;
        final Scheduler scheduler;
        final boolean eagerTruncate;
        
        BufferedTimedReplay(final Flowable<T> parent, final int bufferSize, final long time, final TimeUnit unit, final Scheduler scheduler, final boolean eagerTruncate) {
            this.parent = parent;
            this.bufferSize = bufferSize;
            this.time = time;
            this.unit = unit;
            this.scheduler = scheduler;
            this.eagerTruncate = eagerTruncate;
        }
        
        @Override
        public ConnectableFlowable<T> get() {
            return this.parent.replay(this.bufferSize, this.time, this.unit, this.scheduler, this.eagerTruncate);
        }
    }
    
    static final class TimedReplay<T> implements Supplier<ConnectableFlowable<T>>
    {
        private final Flowable<T> parent;
        private final long time;
        private final TimeUnit unit;
        private final Scheduler scheduler;
        final boolean eagerTruncate;
        
        TimedReplay(final Flowable<T> parent, final long time, final TimeUnit unit, final Scheduler scheduler, final boolean eagerTruncate) {
            this.parent = parent;
            this.time = time;
            this.unit = unit;
            this.scheduler = scheduler;
            this.eagerTruncate = eagerTruncate;
        }
        
        @Override
        public ConnectableFlowable<T> get() {
            return this.parent.replay(this.time, this.unit, this.scheduler, this.eagerTruncate);
        }
    }
}
