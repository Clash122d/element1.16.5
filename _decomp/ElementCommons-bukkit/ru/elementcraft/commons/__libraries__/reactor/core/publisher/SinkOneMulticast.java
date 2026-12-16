// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;

final class SinkOneMulticast<O> extends SinkEmptyMulticast<O> implements InternalOneSink<O>
{
    static final Inner[] TERMINATED_VALUE;
    static final int STATE_VALUE = 1;
    @Nullable
    O value;
    
    @Override
    boolean isTerminated(final Inner<?>[] array) {
        return array == SinkOneMulticast.TERMINATED_VALUE || super.isTerminated(array);
    }
    
    @Override
    public Sinks.EmitResult tryEmitValue(@Nullable final O value) {
        Inner<O>[] prevSubscribers = this.subscribers;
        if (this.isTerminated(prevSubscribers)) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        if (value == null) {
            return this.tryEmitEmpty();
        }
        this.value = value;
        while (!SinkOneMulticast.SUBSCRIBERS.compareAndSet(this, prevSubscribers, SinkOneMulticast.TERMINATED_VALUE)) {
            prevSubscribers = this.subscribers;
            if (this.isTerminated(prevSubscribers)) {
                return Sinks.EmitResult.FAIL_TERMINATED;
            }
        }
        for (final Inner<O> as : prevSubscribers) {
            as.complete(value);
        }
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.TERMINATED) {
            return this.isTerminated(this.subscribers);
        }
        if (key == Scannable.Attr.ERROR) {
            return (this.subscribers == SinkOneMulticast.TERMINATED_ERROR) ? this.error : null;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super O> actual) {
        final CoreSubscriber<? super O> wrapped = Operators.restoreContextOnSubscriberIfAutoCPEnabled(this, (CoreSubscriber<? super Object>)actual);
        final NextInner<O> as = new NextInner<O>(wrapped, this);
        wrapped.onSubscribe(as);
        final int addState = this.add(as);
        if (addState == 0) {
            if (as.isCancelled()) {
                this.remove(as);
            }
        }
        else if (addState == -1) {
            wrapped.onError(this.error);
        }
        else if (addState == -2) {
            as.complete();
        }
        else {
            as.complete(this.value);
        }
    }
    
    @Override
    int add(final Inner<O> ps) {
        while (true) {
            final Inner<O>[] a = this.subscribers;
            if (a == SinkOneMulticast.TERMINATED_EMPTY) {
                return -2;
            }
            if (a == SinkOneMulticast.TERMINATED_ERROR) {
                return -1;
            }
            if (a == SinkOneMulticast.TERMINATED_VALUE) {
                return 1;
            }
            final int n = a.length;
            final Inner<O>[] b = new Inner[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = ps;
            if (SinkOneMulticast.SUBSCRIBERS.compareAndSet(this, a, b)) {
                return 0;
            }
        }
    }
    
    @Nullable
    @Override
    public O block(final Duration timeout) {
        if (timeout.isNegative()) {
            return super.block(Duration.ZERO);
        }
        return super.block(timeout);
    }
    
    static {
        TERMINATED_VALUE = new Inner[0];
    }
    
    static final class NextInner<T> extends Operators.MonoInnerProducerBase<T> implements Inner<T>
    {
        final SinkOneMulticast<T> parent;
        
        NextInner(final CoreSubscriber<? super T> actual, final SinkOneMulticast<T> parent) {
            super(actual);
            this.parent = parent;
        }
        
        @Override
        protected void doOnCancel() {
            this.parent.remove(this);
        }
        
        @Override
        public void error(final Throwable t) {
            if (!this.isCancelled()) {
                this.actual().onError(t);
            }
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
}
