// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;

final class MonoSingle<T> extends MonoFromFluxOperator<T, T>
{
    final T defaultValue;
    final boolean completeOnEmpty;
    
    MonoSingle(final Flux<? extends T> source) {
        super(source);
        this.defaultValue = null;
        this.completeOnEmpty = false;
    }
    
    MonoSingle(final Flux<? extends T> source, @Nullable final T defaultValue, final boolean completeOnEmpty) {
        super(source);
        this.defaultValue = (completeOnEmpty ? defaultValue : Objects.requireNonNull(defaultValue, "defaultValue"));
        this.completeOnEmpty = completeOnEmpty;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return new SingleSubscriber<Object>(actual, this.defaultValue, this.completeOnEmpty);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class SingleSubscriber<T> extends Operators.MonoInnerProducerBase<T> implements InnerConsumer<T>
    {
        @Nullable
        final T defaultValue;
        final boolean completeOnEmpty;
        Subscription s;
        int count;
        boolean done;
        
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
        public Context currentContext() {
            return this.actual().currentContext();
        }
        
        SingleSubscriber(final CoreSubscriber<? super T> actual, @Nullable final T defaultValue, final boolean completeOnEmpty) {
            super(actual);
            this.defaultValue = defaultValue;
            this.completeOnEmpty = completeOnEmpty;
        }
        
        public void doOnRequest(final long n) {
            this.s.request(Long.MAX_VALUE);
        }
        
        public void doOnCancel() {
            this.s.cancel();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual().onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.isCancelled()) {
                this.discard(t);
                return;
            }
            if (this.done) {
                Operators.onNextDropped(t, this.actual().currentContext());
                return;
            }
            if (++this.count > 1) {
                this.discard(t);
                this.cancel();
                this.onError(new IndexOutOfBoundsException("Source emitted more than one item"));
            }
            else {
                this.setValue(t);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual().currentContext());
                return;
            }
            this.done = true;
            this.discardTheValue();
            this.actual().onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final int c = this.count;
            if (c == 0) {
                if (this.completeOnEmpty) {
                    this.actual().onComplete();
                    return;
                }
                final T t = this.defaultValue;
                if (t != null) {
                    this.complete(t);
                }
                else {
                    this.actual().onError(Operators.onOperatorError(this, new NoSuchElementException("Source was empty"), this.actual().currentContext()));
                }
            }
            else if (c == 1) {
                this.complete();
            }
        }
    }
}
