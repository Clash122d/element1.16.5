// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.BiPredicate;
import java.util.function.Supplier;
import java.util.function.Function;

final class FluxDistinct<T, K, C> extends InternalFluxOperator<T, T>
{
    final Function<? super T, ? extends K> keyExtractor;
    final Supplier<C> collectionSupplier;
    final BiPredicate<C, K> distinctPredicate;
    final Consumer<C> cleanupCallback;
    
    FluxDistinct(final Flux<? extends T> source, final Function<? super T, ? extends K> keyExtractor, final Supplier<C> collectionSupplier, final BiPredicate<C, K> distinctPredicate, final Consumer<C> cleanupCallback) {
        super(source);
        this.keyExtractor = Objects.requireNonNull(keyExtractor, "keyExtractor");
        this.collectionSupplier = Objects.requireNonNull(collectionSupplier, "collectionSupplier");
        this.distinctPredicate = Objects.requireNonNull(distinctPredicate, "distinctPredicate");
        this.cleanupCallback = Objects.requireNonNull(cleanupCallback, "cleanupCallback");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final C collection = Objects.requireNonNull(this.collectionSupplier.get(), "The collectionSupplier returned a null collection");
        if (actual instanceof Fuseable.ConditionalSubscriber) {
            return new DistinctConditionalSubscriber<Object, Object, Object>((Fuseable.ConditionalSubscriber)actual, collection, this.keyExtractor, this.distinctPredicate, this.cleanupCallback);
        }
        return new DistinctSubscriber<Object, Object, Object>(actual, collection, this.keyExtractor, this.distinctPredicate, this.cleanupCallback);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class DistinctSubscriber<T, K, C> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final Context ctx;
        final C collection;
        final Function<? super T, ? extends K> keyExtractor;
        final BiPredicate<C, K> distinctPredicate;
        final Consumer<C> cleanupCallback;
        Subscription s;
        boolean done;
        
        DistinctSubscriber(final CoreSubscriber<? super T> actual, final C collection, final Function<? super T, ? extends K> keyExtractor, final BiPredicate<C, K> distinctPredicate, final Consumer<C> cleanupCallback) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.collection = collection;
            this.keyExtractor = keyExtractor;
            this.distinctPredicate = distinctPredicate;
            this.cleanupCallback = cleanupCallback;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.tryOnNext(t)) {
                this.s.request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.ctx);
                return true;
            }
            K k;
            try {
                k = Objects.requireNonNull((K)this.keyExtractor.apply(t), "The distinct extractor returned a null value.");
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.ctx));
                Operators.onDiscard(t, this.ctx);
                return true;
            }
            boolean b;
            try {
                b = this.distinctPredicate.test(this.collection, k);
            }
            catch (final Throwable e2) {
                this.onError(Operators.onOperatorError(this.s, e2, t, this.ctx));
                Operators.onDiscard(t, this.ctx);
                return true;
            }
            if (b) {
                this.actual.onNext(t);
                return true;
            }
            Operators.onDiscard(t, this.ctx);
            return false;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.ctx);
                return;
            }
            this.done = true;
            this.cleanupCallback.accept(this.collection);
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.cleanupCallback.accept(this.collection);
            this.actual.onComplete();
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            if (this.collection != null) {
                this.cleanupCallback.accept(this.collection);
            }
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
    
    static final class DistinctConditionalSubscriber<T, K, C> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T>
    {
        final Fuseable.ConditionalSubscriber<? super T> actual;
        final Context ctx;
        final C collection;
        final Function<? super T, ? extends K> keyExtractor;
        final BiPredicate<C, K> distinctPredicate;
        final Consumer<C> cleanupCallback;
        Subscription s;
        boolean done;
        
        DistinctConditionalSubscriber(final Fuseable.ConditionalSubscriber<? super T> actual, final C collection, final Function<? super T, ? extends K> keyExtractor, final BiPredicate<C, K> distinctPredicate, final Consumer<C> cleanupCallback) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.collection = collection;
            this.keyExtractor = keyExtractor;
            this.distinctPredicate = distinctPredicate;
            this.cleanupCallback = cleanupCallback;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.ctx);
                return;
            }
            K k;
            try {
                k = Objects.requireNonNull((K)this.keyExtractor.apply(t), "The distinct extractor returned a null value.");
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.ctx));
                Operators.onDiscard(t, this.ctx);
                return;
            }
            boolean b;
            try {
                b = this.distinctPredicate.test(this.collection, k);
            }
            catch (final Throwable e2) {
                this.onError(Operators.onOperatorError(this.s, e2, t, this.ctx));
                Operators.onDiscard(t, this.ctx);
                return;
            }
            if (b) {
                this.actual.onNext(t);
            }
            else {
                Operators.onDiscard(t, this.ctx);
                this.s.request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.ctx);
                return true;
            }
            K k;
            try {
                k = Objects.requireNonNull((K)this.keyExtractor.apply(t), "The distinct extractor returned a null value.");
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.ctx));
                Operators.onDiscard(t, this.ctx);
                return true;
            }
            boolean b;
            try {
                b = this.distinctPredicate.test(this.collection, k);
            }
            catch (final Throwable e2) {
                this.onError(Operators.onOperatorError(this.s, e2, t, this.ctx));
                Operators.onDiscard(t, this.ctx);
                return true;
            }
            if (b) {
                return this.actual.tryOnNext(t);
            }
            Operators.onDiscard(t, this.ctx);
            return false;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.ctx);
                return;
            }
            this.done = true;
            this.cleanupCallback.accept(this.collection);
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.cleanupCallback.accept(this.collection);
            this.actual.onComplete();
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            if (this.collection != null) {
                this.cleanupCallback.accept(this.collection);
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
    
    static final class DistinctFuseableSubscriber<T, K, C> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T>, Fuseable.QueueSubscription<T>
    {
        final CoreSubscriber<? super T> actual;
        final Context ctx;
        final C collection;
        final Function<? super T, ? extends K> keyExtractor;
        final BiPredicate<C, K> distinctPredicate;
        final Consumer<C> cleanupCallback;
        Fuseable.QueueSubscription<T> qs;
        boolean done;
        int sourceMode;
        
        DistinctFuseableSubscriber(final CoreSubscriber<? super T> actual, final C collection, final Function<? super T, ? extends K> keyExtractor, final BiPredicate<C, K> predicate, final Consumer<C> callback) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.collection = collection;
            this.keyExtractor = keyExtractor;
            this.distinctPredicate = predicate;
            this.cleanupCallback = callback;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.qs, s)) {
                this.qs = (Fuseable.QueueSubscription)s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.tryOnNext(t)) {
                this.qs.request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.sourceMode == 2) {
                this.actual.onNext(null);
                return true;
            }
            if (this.done) {
                Operators.onNextDropped(t, this.ctx);
                return true;
            }
            K k;
            try {
                k = Objects.requireNonNull((K)this.keyExtractor.apply(t), "The distinct extractor returned a null value.");
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.qs, e, t, this.ctx));
                Operators.onDiscard(t, this.ctx);
                return true;
            }
            boolean b;
            try {
                b = this.distinctPredicate.test(this.collection, k);
            }
            catch (final Throwable e2) {
                this.onError(Operators.onOperatorError(this.qs, e2, t, this.ctx));
                Operators.onDiscard(t, this.ctx);
                return true;
            }
            if (b) {
                this.actual.onNext(t);
                return true;
            }
            Operators.onDiscard(t, this.ctx);
            return false;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.ctx);
                return;
            }
            this.done = true;
            this.cleanupCallback.accept(this.collection);
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.cleanupCallback.accept(this.collection);
            this.actual.onComplete();
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            this.qs.request(n);
        }
        
        @Override
        public void cancel() {
            this.qs.cancel();
            if (this.collection != null) {
                this.cleanupCallback.accept(this.collection);
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            final int m = this.qs.requestFusion(requestedMode);
            return this.sourceMode = m;
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.qs;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.sourceMode == 2) {
                long dropped = 0L;
                while (true) {
                    final T v = this.qs.poll();
                    if (v == null) {
                        break;
                    }
                    try {
                        final K r = Objects.requireNonNull((K)this.keyExtractor.apply(v), "The keyExtractor returned a null collection");
                        if (this.distinctPredicate.test(this.collection, r)) {
                            if (dropped != 0L) {
                                this.request(dropped);
                            }
                            return v;
                        }
                        Operators.onDiscard(v, this.ctx);
                        ++dropped;
                    }
                    catch (final Throwable error) {
                        Operators.onDiscard(v, this.ctx);
                        throw error;
                    }
                }
                return null;
            }
            while (true) {
                final T v2 = this.qs.poll();
                if (v2 == null) {
                    break;
                }
                try {
                    final K r2 = Objects.requireNonNull((K)this.keyExtractor.apply(v2), "The keyExtractor returned a null collection");
                    if (this.distinctPredicate.test(this.collection, r2)) {
                        return v2;
                    }
                    Operators.onDiscard(v2, this.ctx);
                }
                catch (final Throwable error2) {
                    Operators.onDiscard(v2, this.ctx);
                    throw error2;
                }
            }
            return null;
        }
        
        @Override
        public boolean isEmpty() {
            return this.qs.isEmpty();
        }
        
        @Override
        public void clear() {
            this.qs.clear();
            this.cleanupCallback.accept(this.collection);
        }
        
        @Override
        public int size() {
            return this.qs.size();
        }
    }
}
