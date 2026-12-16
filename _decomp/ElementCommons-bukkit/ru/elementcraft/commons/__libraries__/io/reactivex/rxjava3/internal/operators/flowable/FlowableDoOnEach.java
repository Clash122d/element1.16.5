// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.BasicFuseableConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.BasicFuseableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;

public final class FlowableDoOnEach<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Consumer<? super T> onNext;
    final Consumer<? super Throwable> onError;
    final Action onComplete;
    final Action onAfterTerminate;
    
    public FlowableDoOnEach(final Flowable<T> source, final Consumer<? super T> onNext, final Consumer<? super Throwable> onError, final Action onComplete, final Action onAfterTerminate) {
        super(source);
        this.onNext = onNext;
        this.onError = onError;
        this.onComplete = onComplete;
        this.onAfterTerminate = onAfterTerminate;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        if (s instanceof ConditionalSubscriber) {
            this.source.subscribe((FlowableSubscriber<? super T>)new DoOnEachConditionalSubscriber((ConditionalSubscriber)s, (Consumer<? super Object>)this.onNext, this.onError, this.onComplete, this.onAfterTerminate));
        }
        else {
            this.source.subscribe((FlowableSubscriber<? super T>)new DoOnEachSubscriber((Subscriber<? super Object>)s, (Consumer<? super Object>)this.onNext, this.onError, this.onComplete, this.onAfterTerminate));
        }
    }
    
    static final class DoOnEachSubscriber<T> extends BasicFuseableSubscriber<T, T>
    {
        final Consumer<? super T> onNext;
        final Consumer<? super Throwable> onError;
        final Action onComplete;
        final Action onAfterTerminate;
        
        DoOnEachSubscriber(final Subscriber<? super T> actual, final Consumer<? super T> onNext, final Consumer<? super Throwable> onError, final Action onComplete, final Action onAfterTerminate) {
            super(actual);
            this.onNext = onNext;
            this.onError = onError;
            this.onComplete = onComplete;
            this.onAfterTerminate = onAfterTerminate;
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            if (this.sourceMode != 0) {
                this.downstream.onNext(null);
                return;
            }
            try {
                this.onNext.accept(t);
            }
            catch (final Throwable e) {
                this.fail(e);
                return;
            }
            this.downstream.onNext((Object)t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            boolean relay = true;
            try {
                this.onError.accept(t);
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(new CompositeException(new Throwable[] { t, e }));
                relay = false;
            }
            if (relay) {
                this.downstream.onError(t);
            }
            try {
                this.onAfterTerminate.run();
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            try {
                this.onComplete.run();
            }
            catch (final Throwable e) {
                this.fail(e);
                return;
            }
            this.done = true;
            this.downstream.onComplete();
            try {
                this.onAfterTerminate.run();
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public int requestFusion(final int mode) {
            return this.transitiveBoundaryFusion(mode);
        }
        
        @Nullable
        @Override
        public T poll() throws Throwable {
            T v;
            try {
                v = (T)this.qs.poll();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                try {
                    this.onError.accept(ex);
                }
                catch (final Throwable exc) {
                    Exceptions.throwIfFatal(exc);
                    throw new CompositeException(new Throwable[] { ex, exc });
                }
                throw ExceptionHelper.throwIfThrowable(ex);
            }
            if (v != null) {
                try {
                    this.onNext.accept(v);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    try {
                        this.onError.accept(ex);
                    }
                    catch (final Throwable exc) {
                        Exceptions.throwIfFatal(exc);
                        throw new CompositeException(new Throwable[] { ex, exc });
                    }
                    throw ExceptionHelper.throwIfThrowable(ex);
                }
                finally {
                    this.onAfterTerminate.run();
                }
            }
            else if (this.sourceMode == 1) {
                this.onComplete.run();
                this.onAfterTerminate.run();
            }
            return v;
        }
    }
    
    static final class DoOnEachConditionalSubscriber<T> extends BasicFuseableConditionalSubscriber<T, T>
    {
        final Consumer<? super T> onNext;
        final Consumer<? super Throwable> onError;
        final Action onComplete;
        final Action onAfterTerminate;
        
        DoOnEachConditionalSubscriber(final ConditionalSubscriber<? super T> actual, final Consumer<? super T> onNext, final Consumer<? super Throwable> onError, final Action onComplete, final Action onAfterTerminate) {
            super(actual);
            this.onNext = onNext;
            this.onError = onError;
            this.onComplete = onComplete;
            this.onAfterTerminate = onAfterTerminate;
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            if (this.sourceMode != 0) {
                this.downstream.onNext(null);
                return;
            }
            try {
                this.onNext.accept(t);
            }
            catch (final Throwable e) {
                this.fail(e);
                return;
            }
            this.downstream.onNext((Object)t);
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                return false;
            }
            try {
                this.onNext.accept(t);
            }
            catch (final Throwable e) {
                this.fail(e);
                return false;
            }
            return this.downstream.tryOnNext((Object)t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            boolean relay = true;
            try {
                this.onError.accept(t);
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(new CompositeException(new Throwable[] { t, e }));
                relay = false;
            }
            if (relay) {
                this.downstream.onError(t);
            }
            try {
                this.onAfterTerminate.run();
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            try {
                this.onComplete.run();
            }
            catch (final Throwable e) {
                this.fail(e);
                return;
            }
            this.done = true;
            this.downstream.onComplete();
            try {
                this.onAfterTerminate.run();
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public int requestFusion(final int mode) {
            return this.transitiveBoundaryFusion(mode);
        }
        
        @Nullable
        @Override
        public T poll() throws Throwable {
            T v;
            try {
                v = (T)this.qs.poll();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                try {
                    this.onError.accept(ex);
                }
                catch (final Throwable exc) {
                    Exceptions.throwIfFatal(exc);
                    throw new CompositeException(new Throwable[] { ex, exc });
                }
                throw ExceptionHelper.throwIfThrowable(ex);
            }
            if (v != null) {
                try {
                    this.onNext.accept(v);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    try {
                        this.onError.accept(ex);
                    }
                    catch (final Throwable exc) {
                        Exceptions.throwIfFatal(exc);
                        throw new CompositeException(new Throwable[] { ex, exc });
                    }
                    throw ExceptionHelper.throwIfThrowable(ex);
                }
                finally {
                    this.onAfterTerminate.run();
                }
            }
            else if (this.sourceMode == 1) {
                this.onComplete.run();
                this.onAfterTerminate.run();
            }
            return v;
        }
    }
}
