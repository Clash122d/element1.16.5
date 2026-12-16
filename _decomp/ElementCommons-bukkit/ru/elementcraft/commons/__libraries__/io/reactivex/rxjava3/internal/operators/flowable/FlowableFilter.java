// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.BasicFuseableConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.BasicFuseableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;

public final class FlowableFilter<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Predicate<? super T> predicate;
    
    public FlowableFilter(final Flowable<T> source, final Predicate<? super T> predicate) {
        super(source);
        this.predicate = predicate;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        if (s instanceof ConditionalSubscriber) {
            this.source.subscribe((FlowableSubscriber<? super T>)new FilterConditionalSubscriber((ConditionalSubscriber)s, (Predicate<? super Object>)this.predicate));
        }
        else {
            this.source.subscribe((FlowableSubscriber<? super T>)new FilterSubscriber((Subscriber<? super Object>)s, (Predicate<? super Object>)this.predicate));
        }
    }
    
    static final class FilterSubscriber<T> extends BasicFuseableSubscriber<T, T> implements ConditionalSubscriber<T>
    {
        final Predicate<? super T> filter;
        
        FilterSubscriber(final Subscriber<? super T> actual, final Predicate<? super T> filter) {
            super(actual);
            this.filter = filter;
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.tryOnNext(t)) {
                this.upstream.request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                return false;
            }
            if (this.sourceMode != 0) {
                this.downstream.onNext(null);
                return true;
            }
            boolean b;
            try {
                b = this.filter.test(t);
            }
            catch (final Throwable e) {
                this.fail(e);
                return true;
            }
            if (b) {
                this.downstream.onNext((Object)t);
            }
            return b;
        }
        
        @Override
        public int requestFusion(final int mode) {
            return this.transitiveBoundaryFusion(mode);
        }
        
        @Nullable
        @Override
        public T poll() throws Throwable {
            final QueueSubscription<T> qs = (QueueSubscription<T>)this.qs;
            final Predicate<? super T> f = this.filter;
            while (true) {
                final T t = qs.poll();
                if (t == null) {
                    return null;
                }
                if (f.test(t)) {
                    return t;
                }
                if (this.sourceMode != 2) {
                    continue;
                }
                qs.request(1L);
            }
        }
    }
    
    static final class FilterConditionalSubscriber<T> extends BasicFuseableConditionalSubscriber<T, T>
    {
        final Predicate<? super T> filter;
        
        FilterConditionalSubscriber(final ConditionalSubscriber<? super T> actual, final Predicate<? super T> filter) {
            super(actual);
            this.filter = filter;
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.tryOnNext(t)) {
                this.upstream.request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                return false;
            }
            if (this.sourceMode != 0) {
                return this.downstream.tryOnNext(null);
            }
            boolean b;
            try {
                b = this.filter.test(t);
            }
            catch (final Throwable e) {
                this.fail(e);
                return true;
            }
            return b && this.downstream.tryOnNext((Object)t);
        }
        
        @Override
        public int requestFusion(final int mode) {
            return this.transitiveBoundaryFusion(mode);
        }
        
        @Nullable
        @Override
        public T poll() throws Throwable {
            final QueueSubscription<T> qs = (QueueSubscription<T>)this.qs;
            final Predicate<? super T> f = this.filter;
            while (true) {
                final T t = qs.poll();
                if (t == null) {
                    return null;
                }
                if (f.test(t)) {
                    return t;
                }
                if (this.sourceMode != 2) {
                    continue;
                }
                qs.request(1L);
            }
        }
    }
}
