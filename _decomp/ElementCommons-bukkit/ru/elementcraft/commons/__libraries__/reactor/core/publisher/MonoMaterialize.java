// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class MonoMaterialize<T> extends InternalMonoOperator<T, Signal<T>>
{
    MonoMaterialize(final Mono<T> source) {
        super(source);
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super Signal<T>> actual) {
        return new MaterializeSubscriber<Object>((CoreSubscriber<? super Signal<? super T>>)actual);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class MaterializeSubscriber<T> implements InnerOperator<T, Signal<T>>
    {
        final CoreSubscriber<? super Signal<T>> actual;
        boolean alreadyReceivedSignalFromSource;
        Subscription s;
        volatile boolean requested;
        @Nullable
        volatile Signal<T> signalToReplayUponFirstRequest;
        
        MaterializeSubscriber(final CoreSubscriber<? super Signal<T>> actual) {
            this.actual = actual;
        }
        
        @Override
        public CoreSubscriber<? super Signal<T>> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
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
            if (this.alreadyReceivedSignalFromSource || !this.requested) {
                Operators.onNextDropped(t, this.currentContext());
                return;
            }
            this.alreadyReceivedSignalFromSource = true;
            final Signal<T> signal = Signal.next(t, this.currentContext());
            this.actual.onNext(signal);
            this.actual.onComplete();
        }
        
        @Override
        public void onError(final Throwable throwable) {
            if (this.alreadyReceivedSignalFromSource) {
                Operators.onErrorDropped(throwable, this.currentContext());
                return;
            }
            this.alreadyReceivedSignalFromSource = true;
            this.signalToReplayUponFirstRequest = Signal.error(throwable, this.currentContext());
            this.drain();
        }
        
        @Override
        public void onComplete() {
            if (this.alreadyReceivedSignalFromSource) {
                return;
            }
            this.alreadyReceivedSignalFromSource = true;
            this.signalToReplayUponFirstRequest = Signal.complete(this.currentContext());
            this.drain();
        }
        
        boolean drain() {
            final Signal<T> signal = this.signalToReplayUponFirstRequest;
            if (signal != null && this.requested) {
                this.actual.onNext(signal);
                this.actual.onComplete();
                this.signalToReplayUponFirstRequest = null;
                return true;
            }
            return false;
        }
        
        @Override
        public void request(final long l) {
            if (!this.requested && Operators.validate(l)) {
                this.requested = true;
                if (this.drain()) {
                    return;
                }
                this.s.request(l);
            }
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
        }
    }
}
