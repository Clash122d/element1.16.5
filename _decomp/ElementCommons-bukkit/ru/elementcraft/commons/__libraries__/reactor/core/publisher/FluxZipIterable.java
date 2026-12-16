// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.BiFunction;

final class FluxZipIterable<T, U, R> extends InternalFluxOperator<T, R>
{
    final Iterable<? extends U> other;
    final BiFunction<? super T, ? super U, ? extends R> zipper;
    
    FluxZipIterable(final Flux<? extends T> source, final Iterable<? extends U> other, final BiFunction<? super T, ? super U, ? extends R> zipper) {
        super(source);
        this.other = Objects.requireNonNull(other, "other");
        this.zipper = Objects.requireNonNull(zipper, "zipper");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        final Iterator<? extends U> it = Objects.requireNonNull(this.other.iterator(), "The other iterable produced a null iterator");
        final boolean b = it.hasNext();
        if (!b) {
            Operators.complete(actual);
            return null;
        }
        return new ZipSubscriber<Object, Object, Object>(actual, it, this.zipper);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ZipSubscriber<T, U, R> implements InnerOperator<T, R>
    {
        final CoreSubscriber<? super R> actual;
        final Iterator<? extends U> it;
        final BiFunction<? super T, ? super U, ? extends R> zipper;
        Subscription s;
        boolean done;
        
        ZipSubscriber(final CoreSubscriber<? super R> actual, final Iterator<? extends U> it, final BiFunction<? super T, ? super U, ? extends R> zipper) {
            this.actual = actual;
            this.it = it;
            this.zipper = zipper;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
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
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            U u;
            try {
                u = (U)this.it.next();
            }
            catch (final Throwable e) {
                this.done = true;
                this.actual.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
                return;
            }
            R r;
            try {
                r = Objects.requireNonNull((R)this.zipper.apply((Object)t, (Object)u), "The zipper returned a null value");
            }
            catch (final Throwable e2) {
                this.done = true;
                this.actual.onError(Operators.onOperatorError(this.s, e2, t, this.actual.currentContext()));
                return;
            }
            this.actual.onNext(r);
            boolean b;
            try {
                b = this.it.hasNext();
            }
            catch (final Throwable e3) {
                this.done = true;
                this.actual.onError(Operators.onOperatorError(this.s, e3, t, this.actual.currentContext()));
                return;
            }
            if (!b) {
                this.done = true;
                this.s.cancel();
                this.actual.onComplete();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.actual.onComplete();
        }
        
        @Override
        public CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
        }
    }
}
