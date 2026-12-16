// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observables.ConnectableObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Emitter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;

public final class ObservableInternalHelper
{
    private ObservableInternalHelper() {
        throw new IllegalStateException("No instances!");
    }
    
    public static <T, S> BiFunction<S, Emitter<T>, S> simpleGenerator(final Consumer<Emitter<T>> consumer) {
        return new SimpleGenerator<T, S>(consumer);
    }
    
    public static <T, S> BiFunction<S, Emitter<T>, S> simpleBiGenerator(final BiConsumer<S, Emitter<T>> consumer) {
        return new SimpleBiGenerator<T, S>(consumer);
    }
    
    public static <T, U> Function<T, ObservableSource<T>> itemDelay(final Function<? super T, ? extends ObservableSource<U>> itemDelay) {
        return new ItemDelayFunction<T, Object>(itemDelay);
    }
    
    public static <T> Consumer<T> observerOnNext(final Observer<T> observer) {
        return new ObserverOnNext<T>(observer);
    }
    
    public static <T> Consumer<Throwable> observerOnError(final Observer<T> observer) {
        return new ObserverOnError<Object>(observer);
    }
    
    public static <T> Action observerOnComplete(final Observer<T> observer) {
        return new ObserverOnComplete<Object>(observer);
    }
    
    public static <T, U, R> Function<T, ObservableSource<R>> flatMapWithCombiner(final Function<? super T, ? extends ObservableSource<? extends U>> mapper, final BiFunction<? super T, ? super U, ? extends R> combiner) {
        return new FlatMapWithCombinerOuter<T, R, Object>(combiner, mapper);
    }
    
    public static <T, U> Function<T, ObservableSource<U>> flatMapIntoIterable(final Function<? super T, ? extends Iterable<? extends U>> mapper) {
        return new FlatMapIntoIterable<T, U>(mapper);
    }
    
    public static <T> Supplier<ConnectableObservable<T>> replaySupplier(final Observable<T> parent) {
        return new ReplaySupplier<T>(parent);
    }
    
    public static <T> Supplier<ConnectableObservable<T>> replaySupplier(final Observable<T> parent, final int bufferSize, final boolean eagerTruncate) {
        return new BufferedReplaySupplier<T>(parent, bufferSize, eagerTruncate);
    }
    
    public static <T> Supplier<ConnectableObservable<T>> replaySupplier(final Observable<T> parent, final int bufferSize, final long time, final TimeUnit unit, final Scheduler scheduler, final boolean eagerTruncate) {
        return new BufferedTimedReplaySupplier<T>(parent, bufferSize, time, unit, scheduler, eagerTruncate);
    }
    
    public static <T> Supplier<ConnectableObservable<T>> replaySupplier(final Observable<T> parent, final long time, final TimeUnit unit, final Scheduler scheduler, final boolean eagerTruncate) {
        return new TimedReplayCallable<T>(parent, time, unit, scheduler, eagerTruncate);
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
    
    static final class ItemDelayFunction<T, U> implements Function<T, ObservableSource<T>>
    {
        final Function<? super T, ? extends ObservableSource<U>> itemDelay;
        
        ItemDelayFunction(final Function<? super T, ? extends ObservableSource<U>> itemDelay) {
            this.itemDelay = itemDelay;
        }
        
        @Override
        public ObservableSource<T> apply(final T v) throws Throwable {
            final ObservableSource<U> o = Objects.requireNonNull((ObservableSource<U>)this.itemDelay.apply(v), "The itemDelay returned a null ObservableSource");
            return new ObservableTake((ObservableSource<Object>)o, 1L).map((Function<? super Object, ? extends T>)Functions.justFunction(v)).defaultIfEmpty(v);
        }
    }
    
    static final class ObserverOnNext<T> implements Consumer<T>
    {
        final Observer<T> observer;
        
        ObserverOnNext(final Observer<T> observer) {
            this.observer = observer;
        }
        
        @Override
        public void accept(final T v) {
            this.observer.onNext(v);
        }
    }
    
    static final class ObserverOnError<T> implements Consumer<Throwable>
    {
        final Observer<T> observer;
        
        ObserverOnError(final Observer<T> observer) {
            this.observer = observer;
        }
        
        @Override
        public void accept(final Throwable v) {
            this.observer.onError(v);
        }
    }
    
    static final class ObserverOnComplete<T> implements Action
    {
        final Observer<T> observer;
        
        ObserverOnComplete(final Observer<T> observer) {
            this.observer = observer;
        }
        
        @Override
        public void run() {
            this.observer.onComplete();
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
    
    static final class FlatMapWithCombinerOuter<T, R, U> implements Function<T, ObservableSource<R>>
    {
        private final BiFunction<? super T, ? super U, ? extends R> combiner;
        private final Function<? super T, ? extends ObservableSource<? extends U>> mapper;
        
        FlatMapWithCombinerOuter(final BiFunction<? super T, ? super U, ? extends R> combiner, final Function<? super T, ? extends ObservableSource<? extends U>> mapper) {
            this.combiner = combiner;
            this.mapper = mapper;
        }
        
        @Override
        public ObservableSource<R> apply(final T t) throws Throwable {
            final ObservableSource<U> u = Objects.requireNonNull((ObservableSource<U>)this.mapper.apply(t), "The mapper returned a null ObservableSource");
            return (ObservableSource<R>)new ObservableMap((ObservableSource<Object>)u, new FlatMapWithCombinerInner<Object, Object, Object>((BiFunction<?, ? super Object, ?>)this.combiner, t));
        }
    }
    
    static final class FlatMapIntoIterable<T, U> implements Function<T, ObservableSource<U>>
    {
        private final Function<? super T, ? extends Iterable<? extends U>> mapper;
        
        FlatMapIntoIterable(final Function<? super T, ? extends Iterable<? extends U>> mapper) {
            this.mapper = mapper;
        }
        
        @Override
        public ObservableSource<U> apply(final T t) throws Throwable {
            return new ObservableFromIterable<U>(Objects.requireNonNull((Iterable<? extends U>)this.mapper.apply(t), "The mapper returned a null Iterable"));
        }
    }
    
    enum MapToInt implements Function<Object, Object>
    {
        INSTANCE;
        
        @Override
        public Object apply(final Object t) {
            return 0;
        }
    }
    
    static final class ReplaySupplier<T> implements Supplier<ConnectableObservable<T>>
    {
        private final Observable<T> parent;
        
        ReplaySupplier(final Observable<T> parent) {
            this.parent = parent;
        }
        
        @Override
        public ConnectableObservable<T> get() {
            return this.parent.replay();
        }
    }
    
    static final class BufferedReplaySupplier<T> implements Supplier<ConnectableObservable<T>>
    {
        final Observable<T> parent;
        final int bufferSize;
        final boolean eagerTruncate;
        
        BufferedReplaySupplier(final Observable<T> parent, final int bufferSize, final boolean eagerTruncate) {
            this.parent = parent;
            this.bufferSize = bufferSize;
            this.eagerTruncate = eagerTruncate;
        }
        
        @Override
        public ConnectableObservable<T> get() {
            return this.parent.replay(this.bufferSize, this.eagerTruncate);
        }
    }
    
    static final class BufferedTimedReplaySupplier<T> implements Supplier<ConnectableObservable<T>>
    {
        final Observable<T> parent;
        final int bufferSize;
        final long time;
        final TimeUnit unit;
        final Scheduler scheduler;
        final boolean eagerTruncate;
        
        BufferedTimedReplaySupplier(final Observable<T> parent, final int bufferSize, final long time, final TimeUnit unit, final Scheduler scheduler, final boolean eagerTruncate) {
            this.parent = parent;
            this.bufferSize = bufferSize;
            this.time = time;
            this.unit = unit;
            this.scheduler = scheduler;
            this.eagerTruncate = eagerTruncate;
        }
        
        @Override
        public ConnectableObservable<T> get() {
            return this.parent.replay(this.bufferSize, this.time, this.unit, this.scheduler, this.eagerTruncate);
        }
    }
    
    static final class TimedReplayCallable<T> implements Supplier<ConnectableObservable<T>>
    {
        final Observable<T> parent;
        final long time;
        final TimeUnit unit;
        final Scheduler scheduler;
        final boolean eagerTruncate;
        
        TimedReplayCallable(final Observable<T> parent, final long time, final TimeUnit unit, final Scheduler scheduler, final boolean eagerTruncate) {
            this.parent = parent;
            this.time = time;
            this.unit = unit;
            this.scheduler = scheduler;
            this.eagerTruncate = eagerTruncate;
        }
        
        @Override
        public ConnectableObservable<T> get() {
            return this.parent.replay(this.time, this.unit, this.scheduler, this.eagerTruncate);
        }
    }
}
