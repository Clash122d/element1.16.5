// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.function.LongConsumer;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;

final class MonoCreate<T> extends Mono<T> implements SourceProducer<T>
{
    static final Disposable TERMINATED;
    static final Disposable CANCELLED;
    final Consumer<MonoSink<T>> callback;
    
    MonoCreate(final Consumer<MonoSink<T>> callback) {
        this.callback = callback;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final CoreSubscriber<? super T> wrapped = Operators.restoreContextOnSubscriberIfAutoCPEnabled(this, (CoreSubscriber<? super Object>)actual);
        final DefaultMonoSink<T> emitter = new DefaultMonoSink<T>(wrapped);
        wrapped.onSubscribe(emitter);
        try {
            this.callback.accept(emitter);
        }
        catch (final Throwable ex) {
            emitter.error(Operators.onOperatorError(ex, wrapped.currentContext()));
        }
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return super.scanUnsafe(key);
    }
    
    static {
        TERMINATED = OperatorDisposables.DISPOSED;
        CANCELLED = Disposables.disposed();
    }
    
    static final class DefaultMonoSink<T> extends AtomicBoolean implements MonoSink<T>, InnerProducer<T>
    {
        final CoreSubscriber<? super T> actual;
        volatile Disposable disposable;
        static final AtomicReferenceFieldUpdater<DefaultMonoSink, Disposable> DISPOSABLE;
        volatile int state;
        static final AtomicIntegerFieldUpdater<DefaultMonoSink> STATE;
        volatile LongConsumer requestConsumer;
        static final AtomicReferenceFieldUpdater<DefaultMonoSink, LongConsumer> REQUEST_CONSUMER;
        T value;
        static final int NO_REQUEST_HAS_VALUE = 1;
        static final int HAS_REQUEST_NO_VALUE = 2;
        static final int HAS_REQUEST_HAS_VALUE = 3;
        
        DefaultMonoSink(final CoreSubscriber<? super T> actual) {
            this.actual = actual;
        }
        
        @Deprecated
        @Override
        public Context currentContext() {
            return this.actual.currentContext();
        }
        
        @Override
        public ContextView contextView() {
            return this.actual.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.state == 3 || this.state == 1 || this.disposable == MonoCreate.TERMINATED;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.disposable == MonoCreate.CANCELLED;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.ASYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void success() {
            if (this.isDisposed()) {
                return;
            }
            if (DefaultMonoSink.STATE.getAndSet(this, 3) != 3) {
                try {
                    this.actual.onComplete();
                }
                finally {
                    this.disposeResource(false);
                }
            }
        }
        
        @Override
        public void success(@Nullable final T value) {
            if (value == null) {
                this.success();
                return;
            }
            final Disposable d = this.disposable;
            if (d == MonoCreate.CANCELLED) {
                Operators.onDiscard(value, this.actual.currentContext());
                return;
            }
            if (d == MonoCreate.TERMINATED) {
                Operators.onNextDropped(value, this.actual.currentContext());
                return;
            }
            while (true) {
                final int s = this.state;
                if (s == 3 || s == 1) {
                    Operators.onNextDropped(value, this.actual.currentContext());
                    return;
                }
                if (s == 2) {
                    if (DefaultMonoSink.STATE.compareAndSet(this, s, 3)) {
                        try {
                            this.actual.onNext(value);
                            this.actual.onComplete();
                        }
                        catch (final Throwable t) {
                            this.actual.onError(t);
                        }
                        finally {
                            this.disposeResource(false);
                        }
                    }
                    else {
                        Operators.onNextDropped(value, this.actual.currentContext());
                    }
                    return;
                }
                this.value = value;
                if (DefaultMonoSink.STATE.compareAndSet(this, s, 1)) {
                    return;
                }
            }
        }
        
        @Override
        public void error(final Throwable e) {
            if (this.isDisposed()) {
                Operators.onOperatorError(e, this.actual.currentContext());
                return;
            }
            if (DefaultMonoSink.STATE.getAndSet(this, 3) != 3) {
                try {
                    this.actual.onError(e);
                }
                finally {
                    this.disposeResource(false);
                }
            }
            else {
                Operators.onOperatorError(e, this.actual.currentContext());
            }
        }
        
        @Override
        public MonoSink<T> onRequest(final LongConsumer consumer) {
            Objects.requireNonNull(consumer, "onRequest");
            if (!DefaultMonoSink.REQUEST_CONSUMER.compareAndSet(this, null, consumer)) {
                throw new IllegalStateException("A consumer has already been assigned to consume requests");
            }
            final int s = this.state;
            if (s == 2 || s == 3) {
                consumer.accept(Long.MAX_VALUE);
            }
            return this;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public MonoSink<T> onCancel(final Disposable d) {
            Objects.requireNonNull(d, "onCancel");
            final FluxCreate.SinkDisposable sd = new FluxCreate.SinkDisposable(null, d);
            if (!DefaultMonoSink.DISPOSABLE.compareAndSet(this, null, sd)) {
                final Disposable c = this.disposable;
                if (c == MonoCreate.CANCELLED) {
                    d.dispose();
                }
                else if (c instanceof FluxCreate.SinkDisposable) {
                    final FluxCreate.SinkDisposable current = (FluxCreate.SinkDisposable)c;
                    if (current.onCancel == null) {
                        current.onCancel = d;
                    }
                    else {
                        d.dispose();
                    }
                }
            }
            return this;
        }
        
        @Override
        public MonoSink<T> onDispose(final Disposable d) {
            Objects.requireNonNull(d, "onDispose");
            final FluxCreate.SinkDisposable sd = new FluxCreate.SinkDisposable(d, null);
            if (!DefaultMonoSink.DISPOSABLE.compareAndSet(this, null, sd)) {
                final Disposable c = this.disposable;
                if (this.isDisposed()) {
                    d.dispose();
                }
                else if (c instanceof FluxCreate.SinkDisposable) {
                    final FluxCreate.SinkDisposable current = (FluxCreate.SinkDisposable)c;
                    if (current.disposable == null) {
                        current.disposable = d;
                    }
                    else {
                        d.dispose();
                    }
                }
            }
            return this;
        }
        
        @Override
        public void request(final long n) {
            if (!Operators.validate(n)) {
                return;
            }
            final LongConsumer consumer = this.requestConsumer;
            if (consumer != null) {
                consumer.accept(n);
            }
            while (true) {
                final int s = this.state;
                if (s == 2 || s == 3) {
                    return;
                }
                if (s == 1) {
                    if (DefaultMonoSink.STATE.compareAndSet(this, s, 3)) {
                        try {
                            this.actual.onNext(this.value);
                            this.actual.onComplete();
                        }
                        finally {
                            this.disposeResource(false);
                        }
                    }
                    return;
                }
                if (DefaultMonoSink.STATE.compareAndSet(this, s, 2)) {
                    return;
                }
            }
        }
        
        @Override
        public void cancel() {
            if (DefaultMonoSink.STATE.getAndSet(this, 3) != 3) {
                final T old = this.value;
                this.value = null;
                Operators.onDiscard(old, this.actual.currentContext());
                this.disposeResource(true);
            }
        }
        
        void disposeResource(final boolean isCancel) {
            final Disposable target = isCancel ? MonoCreate.CANCELLED : MonoCreate.TERMINATED;
            Disposable d = this.disposable;
            if (d != MonoCreate.TERMINATED && d != MonoCreate.CANCELLED) {
                d = DefaultMonoSink.DISPOSABLE.getAndSet(this, target);
                if (d != null && d != MonoCreate.TERMINATED && d != MonoCreate.CANCELLED) {
                    if (isCancel && d instanceof FluxCreate.SinkDisposable) {
                        ((FluxCreate.SinkDisposable)d).cancel();
                    }
                    d.dispose();
                }
            }
        }
        
        @Override
        public String toString() {
            return "MonoSink";
        }
        
        boolean isDisposed() {
            final Disposable d = this.disposable;
            return d == MonoCreate.CANCELLED || d == MonoCreate.TERMINATED;
        }
        
        static {
            DISPOSABLE = AtomicReferenceFieldUpdater.newUpdater(DefaultMonoSink.class, Disposable.class, "disposable");
            STATE = AtomicIntegerFieldUpdater.newUpdater(DefaultMonoSink.class, "state");
            REQUEST_CONSUMER = AtomicReferenceFieldUpdater.newUpdater(DefaultMonoSink.class, LongConsumer.class, "requestConsumer");
        }
    }
}
