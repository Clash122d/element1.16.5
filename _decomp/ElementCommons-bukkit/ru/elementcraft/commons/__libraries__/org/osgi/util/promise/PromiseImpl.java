// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.util.promise;

import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.org.osgi.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.osgi.util.function.Predicate;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ConcurrentLinkedQueue;

final class PromiseImpl<T> implements Promise<T>
{
    private final ConcurrentLinkedQueue<Runnable> callbacks;
    private final CountDownLatch resolved;
    private T value;
    private Throwable fail;
    
    PromiseImpl() {
        this.callbacks = new ConcurrentLinkedQueue<Runnable>();
        this.resolved = new CountDownLatch(1);
    }
    
    PromiseImpl(final T v, final Throwable f) {
        this.value = v;
        this.fail = f;
        this.callbacks = new ConcurrentLinkedQueue<Runnable>();
        this.resolved = new CountDownLatch(0);
    }
    
    void resolve(final T v, final Throwable f) {
        synchronized (this.resolved) {
            if (this.resolved.getCount() == 0L) {
                throw new IllegalStateException("Already resolved");
            }
            this.value = v;
            this.fail = f;
            this.resolved.countDown();
        }
        this.notifyCallbacks();
    }
    
    private void notifyCallbacks() {
        if (this.resolved.getCount() != 0L) {
            return;
        }
        for (Runnable callback = this.callbacks.poll(); callback != null; callback = this.callbacks.poll()) {
            try {
                callback.run();
            }
            catch (final Throwable t) {
                Logger.logCallbackException(t);
            }
        }
    }
    
    public boolean isDone() {
        return this.resolved.getCount() == 0L;
    }
    
    public T getValue() throws InvocationTargetException, InterruptedException {
        this.resolved.await();
        if (this.fail == null) {
            return this.value;
        }
        throw new InvocationTargetException(this.fail);
    }
    
    public Throwable getFailure() throws InterruptedException {
        this.resolved.await();
        return this.fail;
    }
    
    public Promise<T> onResolve(final Runnable callback) {
        this.callbacks.offer(callback);
        this.notifyCallbacks();
        return this;
    }
    
    public <R> Promise<R> then(final Success<? super T, ? extends R> success, final Failure failure) {
        final PromiseImpl<R> chained = new PromiseImpl<R>();
        this.onResolve(chained.new Then(success, failure));
        return chained;
    }
    
    public <R> Promise<R> then(final Success<? super T, ? extends R> success) {
        return this.then(success, (Failure)null);
    }
    
    Promise<Void> resolveWith(final Promise<? extends T> with) {
        final PromiseImpl<Void> chained = new PromiseImpl<Void>();
        final ResolveWith resolveWith = chained.new ResolveWith();
        with.then((Success<? super T, ?>)resolveWith, (Failure)resolveWith);
        return chained;
    }
    
    public Promise<T> filter(final Predicate<? super T> predicate) {
        return this.then((Success<? super T, ? extends T>)new Filter((Predicate<? super Object>)predicate));
    }
    
    public <R> Promise<R> map(final Function<? super T, ? extends R> mapper) {
        return this.then((Success<? super T, ? extends R>)new Map<Object, R>(mapper));
    }
    
    public <R> Promise<R> flatMap(final Function<? super T, Promise<? extends R>> mapper) {
        return this.then((Success<? super T, ? extends R>)new FlatMap<Object, R>(mapper));
    }
    
    public Promise<T> recover(final Function<Promise<?>, ? extends T> recovery) {
        final PromiseImpl<T> chained = new PromiseImpl<T>();
        final Recover<T> recover = new Recover<T>(chained, recovery);
        this.then((Success<? super T, ?>)recover, (Failure)recover);
        return chained;
    }
    
    public Promise<T> recoverWith(final Function<Promise<?>, Promise<? extends T>> recovery) {
        final PromiseImpl<T> chained = new PromiseImpl<T>();
        final RecoverWith<T> recoverWith = new RecoverWith<T>(chained, recovery);
        this.then((Success<? super T, ?>)recoverWith, (Failure)recoverWith);
        return chained;
    }
    
    public Promise<T> fallbackTo(final Promise<? extends T> fallback) {
        final PromiseImpl<T> chained = new PromiseImpl<T>();
        final FallbackTo<T> fallbackTo = new FallbackTo<T>(chained, fallback);
        this.then((Success<? super T, ?>)fallbackTo, (Failure)fallbackTo);
        return chained;
    }
    
    static <V> V requireNonNull(final V value) {
        if (value != null) {
            return value;
        }
        throw new NullPointerException();
    }
    
    private final class Then<R> implements Runnable
    {
        private final PromiseImpl<R> chained;
        private final Success<T, ? extends R> success;
        private final Failure failure;
        
        Then(final PromiseImpl<R> chained, final Success<? super T, ? extends R> success, final Failure failure) {
            this.chained = chained;
            this.success = (Success<T, ? extends R>)success;
            this.failure = failure;
        }
        
        public void run() {
            final boolean interrupted = Thread.interrupted();
            Throwable f;
            try {
                f = PromiseImpl.this.getFailure();
            }
            catch (final Throwable e) {
                f = e;
            }
            finally {
                if (interrupted) {
                    Thread.currentThread().interrupt();
                }
            }
            if (f != null) {
                if (this.failure != null) {
                    try {
                        this.failure.fail(PromiseImpl.this);
                    }
                    catch (final Throwable e) {
                        f = e;
                    }
                }
                this.chained.resolve(null, f);
                return;
            }
            Promise<? extends R> returned = null;
            if (this.success != null) {
                try {
                    returned = this.success.call(PromiseImpl.this);
                }
                catch (final Throwable e2) {
                    this.chained.resolve(null, e2);
                    return;
                }
            }
            if (returned == null) {
                this.chained.resolve(null, null);
            }
            else {
                returned.onResolve(new Chain<Object>(this.chained, returned));
            }
        }
    }
    
    private static final class Chain<R> implements Runnable
    {
        private final PromiseImpl<R> chained;
        private final Promise<? extends R> promise;
        private final Throwable failure;
        
        Chain(final PromiseImpl<R> chained, final Promise<? extends R> promise) {
            this.chained = chained;
            this.promise = promise;
            this.failure = null;
        }
        
        Chain(final PromiseImpl<R> chained, final Promise<? extends R> promise, final Throwable failure) {
            this.chained = chained;
            this.promise = promise;
            this.failure = failure;
        }
        
        public void run() {
            R value = null;
            final boolean interrupted = Thread.interrupted();
            Throwable f;
            try {
                f = this.promise.getFailure();
                if (f == null) {
                    value = (R)this.promise.getValue();
                }
                else if (this.failure != null) {
                    f = this.failure;
                }
            }
            catch (final Throwable e) {
                f = e;
            }
            finally {
                if (interrupted) {
                    Thread.currentThread().interrupt();
                }
            }
            this.chained.resolve(value, f);
        }
    }
    
    private final class ResolveWith implements Success<T, Void>, Failure
    {
        private final PromiseImpl<Void> chained;
        
        ResolveWith(final PromiseImpl<Void> chained) {
            this.chained = chained;
        }
        
        public Promise<Void> call(final Promise<T> with) throws Exception {
            try {
                PromiseImpl.this.resolve(with.getValue(), null);
            }
            catch (final Throwable e) {
                this.chained.resolve(null, e);
                return null;
            }
            this.chained.resolve(null, null);
            return null;
        }
        
        public void fail(final Promise<?> with) throws Exception {
            try {
                PromiseImpl.this.resolve(null, with.getFailure());
            }
            catch (final Throwable e) {
                this.chained.resolve(null, e);
                return;
            }
            this.chained.resolve(null, null);
        }
    }
    
    private static final class Filter<T> implements Success<T, T>
    {
        private final Predicate<? super T> predicate;
        
        Filter(final Predicate<? super T> predicate) {
            this.predicate = PromiseImpl.requireNonNull(predicate);
        }
        
        public Promise<T> call(final Promise<T> resolved) throws Exception {
            if (this.predicate.test(resolved.getValue())) {
                return resolved;
            }
            throw new NoSuchElementException();
        }
    }
    
    private static final class Map<T, R> implements Success<T, R>
    {
        private final Function<? super T, ? extends R> mapper;
        
        Map(final Function<? super T, ? extends R> mapper) {
            this.mapper = PromiseImpl.requireNonNull(mapper);
        }
        
        public Promise<R> call(final Promise<T> resolved) throws Exception {
            return new PromiseImpl<R>((R)this.mapper.apply(resolved.getValue()), null);
        }
    }
    
    private static final class FlatMap<T, R> implements Success<T, R>
    {
        private final Function<? super T, Promise<? extends R>> mapper;
        
        FlatMap(final Function<? super T, Promise<? extends R>> mapper) {
            this.mapper = PromiseImpl.requireNonNull(mapper);
        }
        
        public Promise<R> call(final Promise<T> resolved) throws Exception {
            return (Promise)this.mapper.apply(resolved.getValue());
        }
    }
    
    private static final class Recover<T> implements Success<T, Void>, Failure
    {
        private final PromiseImpl<T> chained;
        private final Function<Promise<?>, ? extends T> recovery;
        
        Recover(final PromiseImpl<T> chained, final Function<Promise<?>, ? extends T> recovery) {
            this.chained = chained;
            this.recovery = PromiseImpl.requireNonNull(recovery);
        }
        
        public Promise<Void> call(final Promise<T> resolved) throws Exception {
            T value;
            try {
                value = resolved.getValue();
            }
            catch (final Throwable e) {
                this.chained.resolve(null, e);
                return null;
            }
            this.chained.resolve(value, null);
            return null;
        }
        
        public void fail(final Promise<?> resolved) throws Exception {
            T recovered;
            Throwable failure;
            try {
                recovered = (T)this.recovery.apply(resolved);
                failure = resolved.getFailure();
            }
            catch (final Throwable e) {
                this.chained.resolve(null, e);
                return;
            }
            if (recovered == null) {
                this.chained.resolve(null, failure);
            }
            else {
                this.chained.resolve(recovered, null);
            }
        }
    }
    
    private static final class RecoverWith<T> implements Success<T, Void>, Failure
    {
        private final PromiseImpl<T> chained;
        private final Function<Promise<?>, Promise<? extends T>> recovery;
        
        RecoverWith(final PromiseImpl<T> chained, final Function<Promise<?>, Promise<? extends T>> recovery) {
            this.chained = chained;
            this.recovery = PromiseImpl.requireNonNull(recovery);
        }
        
        public Promise<Void> call(final Promise<T> resolved) throws Exception {
            T value;
            try {
                value = resolved.getValue();
            }
            catch (final Throwable e) {
                this.chained.resolve(null, e);
                return null;
            }
            this.chained.resolve(value, null);
            return null;
        }
        
        public void fail(final Promise<?> resolved) throws Exception {
            Promise<? extends T> recovered;
            Throwable failure;
            try {
                recovered = this.recovery.apply(resolved);
                failure = resolved.getFailure();
            }
            catch (final Throwable e) {
                this.chained.resolve(null, e);
                return;
            }
            if (recovered == null) {
                this.chained.resolve(null, failure);
            }
            else {
                recovered.onResolve(new Chain<Object>(this.chained, recovered));
            }
        }
    }
    
    private static final class FallbackTo<T> implements Success<T, Void>, Failure
    {
        private final PromiseImpl<T> chained;
        private final Promise<? extends T> fallback;
        
        FallbackTo(final PromiseImpl<T> chained, final Promise<? extends T> fallback) {
            this.chained = chained;
            this.fallback = PromiseImpl.requireNonNull(fallback);
        }
        
        public Promise<Void> call(final Promise<T> resolved) throws Exception {
            T value;
            try {
                value = resolved.getValue();
            }
            catch (final Throwable e) {
                this.chained.resolve(null, e);
                return null;
            }
            this.chained.resolve(value, null);
            return null;
        }
        
        public void fail(final Promise<?> resolved) throws Exception {
            Throwable failure;
            try {
                failure = resolved.getFailure();
            }
            catch (final Throwable e) {
                this.chained.resolve(null, e);
                return;
            }
            this.fallback.onResolve(new Chain<Object>(this.chained, this.fallback, failure));
        }
    }
    
    private static final class Logger
    {
        private static final java.util.logging.Logger LOGGER;
        
        static void logCallbackException(final Throwable t) {
            Logger.LOGGER.log(Level.WARNING, "Exception from Promise callback", t);
        }
        
        static {
            LOGGER = java.util.logging.Logger.getLogger(PromiseImpl.class.getName());
        }
    }
}
