// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.BasicFuseableConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.BasicFuseableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;

public final class FlowableDoAfterNext<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Consumer<? super T> onAfterNext;
    
    public FlowableDoAfterNext(final Flowable<T> source, final Consumer<? super T> onAfterNext) {
        super(source);
        this.onAfterNext = onAfterNext;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        if (s instanceof ConditionalSubscriber) {
            this.source.subscribe((FlowableSubscriber<? super T>)new DoAfterConditionalSubscriber((ConditionalSubscriber)s, (Consumer<? super Object>)this.onAfterNext));
        }
        else {
            this.source.subscribe((FlowableSubscriber<? super T>)new DoAfterSubscriber((Subscriber<? super Object>)s, (Consumer<? super Object>)this.onAfterNext));
        }
    }
    
    static final class DoAfterSubscriber<T> extends BasicFuseableSubscriber<T, T>
    {
        final Consumer<? super T> onAfterNext;
        
        DoAfterSubscriber(final Subscriber<? super T> actual, final Consumer<? super T> onAfterNext) {
            super(actual);
            this.onAfterNext = onAfterNext;
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            this.downstream.onNext((Object)t);
            if (this.sourceMode == 0) {
                try {
                    this.onAfterNext.accept(t);
                }
                catch (final Throwable ex) {
                    this.fail(ex);
                }
            }
        }
        
        @Override
        public int requestFusion(final int mode) {
            return this.transitiveBoundaryFusion(mode);
        }
        
        @Nullable
        @Override
        public T poll() throws Throwable {
            final T v = (T)this.qs.poll();
            if (v != null) {
                this.onAfterNext.accept(v);
            }
            return v;
        }
    }
    
    static final class DoAfterConditionalSubscriber<T> extends BasicFuseableConditionalSubscriber<T, T>
    {
        final Consumer<? super T> onAfterNext;
        
        DoAfterConditionalSubscriber(final ConditionalSubscriber<? super T> actual, final Consumer<? super T> onAfterNext) {
            super(actual);
            this.onAfterNext = onAfterNext;
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext((Object)t);
            if (this.sourceMode == 0) {
                try {
                    this.onAfterNext.accept(t);
                }
                catch (final Throwable ex) {
                    this.fail(ex);
                }
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            final boolean b = this.downstream.tryOnNext((Object)t);
            try {
                this.onAfterNext.accept(t);
            }
            catch (final Throwable ex) {
                this.fail(ex);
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
            final T v = (T)this.qs.poll();
            if (v != null) {
                this.onAfterNext.accept(v);
            }
            return v;
        }
    }
}
