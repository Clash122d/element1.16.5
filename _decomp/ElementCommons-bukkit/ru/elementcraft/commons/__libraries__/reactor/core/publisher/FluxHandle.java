// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.BiConsumer;

final class FluxHandle<T, R> extends InternalFluxOperator<T, R>
{
    final BiConsumer<? super T, SynchronousSink<R>> handler;
    
    FluxHandle(final Flux<? extends T> source, final BiConsumer<? super T, SynchronousSink<R>> handler) {
        super(source);
        this.handler = Objects.requireNonNull(handler, "handler");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        final BiConsumer<? super T, SynchronousSink<R>> handler2 = ContextPropagationSupport.shouldRestoreThreadLocalsInSomeOperators() ? ContextPropagation.contextRestoreForHandle(this.handler, actual::currentContext) : this.handler;
        if (actual instanceof Fuseable.ConditionalSubscriber) {
            final Fuseable.ConditionalSubscriber<? super R> cs = (Fuseable.ConditionalSubscriber)actual;
            return new HandleConditionalSubscriber<Object, Object>(cs, (BiConsumer<? super T, SynchronousSink<?>>)handler2);
        }
        return new HandleSubscriber<Object, Object>(actual, (BiConsumer<? super T, SynchronousSink<?>>)handler2);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class HandleSubscriber<T, R> implements InnerOperator<T, R>, Fuseable.ConditionalSubscriber<T>, SynchronousSink<R>
    {
        final CoreSubscriber<? super R> actual;
        final BiConsumer<? super T, SynchronousSink<R>> handler;
        boolean done;
        boolean stop;
        Throwable error;
        R data;
        Subscription s;
        
        HandleSubscriber(final CoreSubscriber<? super R> actual, final BiConsumer<? super T, SynchronousSink<R>> handler) {
            this.actual = actual;
            this.handler = handler;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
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
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            try {
                this.handler.accept(t, this);
            }
            catch (final Throwable e) {
                final Throwable e_ = Operators.onNextError(t, e, this.actual.currentContext(), this.s);
                if (e_ != null) {
                    this.onError(e_);
                }
                else {
                    this.reset();
                    this.s.request(1L);
                }
                return;
            }
            final R v = this.data;
            this.data = null;
            if (v != null) {
                this.actual.onNext(v);
            }
            if (this.stop) {
                if (this.error != null) {
                    final Throwable e_ = Operators.onNextError(t, this.error, this.actual.currentContext(), this.s);
                    if (e_ != null) {
                        this.onError(e_);
                    }
                    else {
                        this.reset();
                        this.s.request(1L);
                    }
                }
                else {
                    this.s.cancel();
                    this.onComplete();
                }
            }
            else if (v == null) {
                this.s.request(1L);
            }
        }
        
        private void reset() {
            this.done = false;
            this.stop = false;
            this.error = null;
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return false;
            }
            try {
                this.handler.accept(t, this);
            }
            catch (final Throwable e) {
                final Throwable e_ = Operators.onNextError(t, e, this.actual.currentContext(), this.s);
                if (e_ != null) {
                    this.onError(e_);
                    return true;
                }
                this.reset();
                return false;
            }
            final R v = this.data;
            this.data = null;
            if (v != null) {
                this.actual.onNext(v);
            }
            if (this.stop) {
                if (this.error != null) {
                    final Throwable e_ = Operators.onNextError(t, this.error, this.actual.currentContext(), this.s);
                    if (e_ == null) {
                        this.reset();
                        return false;
                    }
                    this.onError(e_);
                }
                else {
                    this.s.cancel();
                    this.onComplete();
                }
                return true;
            }
            return v != null;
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
        public void complete() {
            if (this.stop) {
                throw new IllegalStateException("Cannot complete after a complete or error");
            }
            this.stop = true;
        }
        
        @Override
        public void error(final Throwable e) {
            if (this.stop) {
                throw new IllegalStateException("Cannot error after a complete or error");
            }
            this.error = Objects.requireNonNull(e, "error");
            this.stop = true;
        }
        
        @Override
        public void next(final R o) {
            if (this.data != null) {
                throw new IllegalStateException("Cannot emit more than one data");
            }
            if (this.stop) {
                throw new IllegalStateException("Cannot emit after a complete or error");
            }
            this.data = Objects.requireNonNull(o, "data");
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
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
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
    
    static final class HandleConditionalSubscriber<T, R> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, R>, SynchronousSink<R>
    {
        final Fuseable.ConditionalSubscriber<? super R> actual;
        final BiConsumer<? super T, SynchronousSink<R>> handler;
        boolean done;
        boolean stop;
        Throwable error;
        R data;
        Subscription s;
        
        HandleConditionalSubscriber(final Fuseable.ConditionalSubscriber<? super R> actual, final BiConsumer<? super T, SynchronousSink<R>> handler) {
            this.actual = actual;
            this.handler = handler;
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
            try {
                this.handler.accept(t, this);
            }
            catch (final Throwable e) {
                final Throwable e_ = Operators.onNextError(t, e, this.actual.currentContext(), this.s);
                if (e_ != null) {
                    this.onError(e_);
                }
                else {
                    this.error = null;
                    this.s.request(1L);
                }
                return;
            }
            final R v = this.data;
            this.data = null;
            if (v != null) {
                this.actual.onNext(v);
            }
            if (this.stop) {
                this.done = true;
                if (this.error != null) {
                    final Throwable e_ = Operators.onNextError(t, this.error, this.actual.currentContext(), this.s);
                    if (e_ != null) {
                        this.actual.onError(e_);
                    }
                    else {
                        this.reset();
                        this.s.request(1L);
                    }
                }
                else {
                    this.s.cancel();
                    this.actual.onComplete();
                }
            }
            else if (v == null) {
                this.s.request(1L);
            }
        }
        
        private void reset() {
            this.done = false;
            this.stop = false;
            this.error = null;
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return false;
            }
            try {
                this.handler.accept(t, this);
            }
            catch (final Throwable e) {
                final Throwable e_ = Operators.onNextError(t, e, this.actual.currentContext(), this.s);
                if (e_ != null) {
                    this.onError(e_);
                    return true;
                }
                this.reset();
                return false;
            }
            final R v = this.data;
            boolean emit = false;
            this.data = null;
            if (v != null) {
                emit = this.actual.tryOnNext(v);
            }
            if (this.stop) {
                this.done = true;
                if (this.error != null) {
                    final Throwable e_2 = Operators.onNextError(t, this.error, this.actual.currentContext(), this.s);
                    if (e_2 == null) {
                        this.reset();
                        return false;
                    }
                    this.actual.onError(e_2);
                }
                else {
                    this.s.cancel();
                    this.actual.onComplete();
                }
                return true;
            }
            return emit;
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
        public void complete() {
            if (this.stop) {
                throw new IllegalStateException("Cannot complete after a complete or error");
            }
            this.stop = true;
        }
        
        @Override
        public void error(final Throwable e) {
            if (this.stop) {
                throw new IllegalStateException("Cannot error after a complete or error");
            }
            this.error = Objects.requireNonNull(e, "error");
            this.stop = true;
        }
        
        @Override
        public void next(final R o) {
            if (this.data != null) {
                throw new IllegalStateException("Cannot emit more than one data");
            }
            if (this.stop) {
                throw new IllegalStateException("Cannot emit after a complete or error");
            }
            this.data = Objects.requireNonNull(o, "data");
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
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
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
}
