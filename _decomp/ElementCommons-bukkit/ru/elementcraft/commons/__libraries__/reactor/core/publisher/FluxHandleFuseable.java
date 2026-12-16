// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxHandleFuseable<T, R> extends InternalFluxOperator<T, R> implements Fuseable
{
    final BiConsumer<? super T, SynchronousSink<R>> handler;
    
    FluxHandleFuseable(final Flux<? extends T> source, final BiConsumer<? super T, SynchronousSink<R>> handler) {
        super(source);
        this.handler = Objects.requireNonNull(handler, "handler");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        final BiConsumer<? super T, SynchronousSink<R>> handler2 = ContextPropagationSupport.shouldRestoreThreadLocalsInSomeOperators() ? ContextPropagation.contextRestoreForHandle(this.handler, actual::currentContext) : this.handler;
        if (actual instanceof ConditionalSubscriber) {
            final ConditionalSubscriber<? super R> cs = (ConditionalSubscriber)actual;
            return new HandleFuseableConditionalSubscriber<Object, Object>(cs, (BiConsumer<? super T, SynchronousSink<?>>)handler2);
        }
        return new HandleFuseableSubscriber<Object, Object>(actual, (BiConsumer<? super T, SynchronousSink<?>>)handler2);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class HandleFuseableSubscriber<T, R> implements InnerOperator<T, R>, ConditionalSubscriber<T>, QueueSubscription<R>, SynchronousSink<R>
    {
        final CoreSubscriber<? super R> actual;
        final BiConsumer<? super T, SynchronousSink<R>> handler;
        boolean done;
        boolean stop;
        Throwable error;
        R data;
        QueueSubscription<T> s;
        int sourceMode;
        
        HandleFuseableSubscriber(final CoreSubscriber<? super R> actual, final BiConsumer<? super T, SynchronousSink<R>> handler) {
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
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return true;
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
                    this.done = true;
                    this.actual.onError(e_);
                }
                else {
                    this.done = true;
                    this.s.cancel();
                    this.actual.onComplete();
                }
                return true;
            }
            return v != null;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = (QueueSubscription)s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode == 2) {
                this.actual.onNext(null);
            }
            else {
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
                            this.done = true;
                            this.actual.onError(e_);
                        }
                        else {
                            this.reset();
                            this.s.request(1L);
                        }
                    }
                    else {
                        this.done = true;
                        this.s.cancel();
                        this.actual.onComplete();
                    }
                }
                else if (v == null) {
                    this.s.request(1L);
                }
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
        
        @Nullable
        @Override
        public R poll() {
            if (this.sourceMode == 2) {
                if (this.done) {
                    return null;
                }
                long dropped = 0L;
                while (true) {
                    final T v = this.s.poll();
                    if (v != null) {
                        try {
                            this.handler.accept(v, this);
                        }
                        catch (final Throwable error) {
                            final RuntimeException e_ = Operators.onNextPollError(v, error, this.actual.currentContext());
                            if (e_ != null) {
                                throw e_;
                            }
                            this.reset();
                            continue;
                        }
                        final R u = this.data;
                        this.data = null;
                        if (this.stop) {
                            if (this.error != null) {
                                final RuntimeException e_2 = Operators.onNextPollError(v, this.error, this.actual.currentContext());
                                if (e_2 != null) {
                                    this.done = true;
                                    throw e_2;
                                }
                            }
                            else {
                                this.done = true;
                                this.s.cancel();
                                this.actual.onComplete();
                            }
                            return u;
                        }
                        if (u != null) {
                            return u;
                        }
                        ++dropped;
                    }
                    else {
                        if (dropped == 0L) {
                            return null;
                        }
                        this.request(dropped);
                        dropped = 0L;
                    }
                }
            }
            else {
                while (true) {
                    final T v2 = this.s.poll();
                    if (v2 == null) {
                        return null;
                    }
                    try {
                        this.handler.accept(v2, this);
                    }
                    catch (final Throwable error2) {
                        final RuntimeException e_3 = Operators.onNextPollError(v2, error2, this.actual.currentContext());
                        if (e_3 != null) {
                            throw e_3;
                        }
                        this.reset();
                        continue;
                    }
                    final R u2 = this.data;
                    this.data = null;
                    if (this.stop) {
                        if (this.error == null) {
                            this.done = true;
                            return u2;
                        }
                        final RuntimeException e_3 = Operators.onNextPollError(v2, this.error, this.actual.currentContext());
                        if (e_3 != null) {
                            this.done = true;
                            throw e_3;
                        }
                        this.reset();
                    }
                    else {
                        if (u2 != null) {
                            return u2;
                        }
                        continue;
                    }
                }
            }
        }
        
        private void reset() {
            this.done = false;
            this.stop = false;
            this.error = null;
        }
        
        @Override
        public boolean isEmpty() {
            return this.s.isEmpty();
        }
        
        @Override
        public void clear() {
            this.s.clear();
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x4) != 0x0) {
                return 0;
            }
            final int m = this.s.requestFusion(requestedMode);
            return this.sourceMode = m;
        }
        
        @Override
        public int size() {
            return this.s.size();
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
    }
    
    static final class HandleFuseableConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, InnerOperator<T, R>, QueueSubscription<R>, SynchronousSink<R>
    {
        final ConditionalSubscriber<? super R> actual;
        final BiConsumer<? super T, SynchronousSink<R>> handler;
        boolean done;
        boolean stop;
        Throwable error;
        R data;
        QueueSubscription<T> s;
        int sourceMode;
        
        HandleFuseableConditionalSubscriber(final ConditionalSubscriber<? super R> actual, final BiConsumer<? super T, SynchronousSink<R>> handler) {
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
                this.s = (QueueSubscription)s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode == 2) {
                this.actual.onNext(null);
            }
            else {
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
                            this.done = true;
                            this.actual.onError(e_);
                        }
                        else {
                            this.reset();
                            this.s.request(1L);
                        }
                    }
                    else {
                        this.done = true;
                        this.s.cancel();
                        this.actual.onComplete();
                    }
                }
                else if (v == null) {
                    this.s.request(1L);
                }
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
                return true;
            }
            try {
                this.handler.accept(t, this);
            }
            catch (final Throwable e) {
                final Throwable e_ = Operators.onNextError(t, this.error, this.actual.currentContext(), this.s);
                if (e_ != null) {
                    this.onError(e_);
                    return true;
                }
                this.reset();
                return false;
            }
            final R v = this.data;
            this.data = null;
            boolean emit = false;
            if (v != null) {
                emit = this.actual.tryOnNext(v);
            }
            if (this.stop) {
                if (this.error != null) {
                    final Throwable e_2 = Operators.onNextError(t, this.error, this.actual.currentContext(), this.s);
                    if (e_2 == null) {
                        this.reset();
                        return false;
                    }
                    this.done = true;
                    this.actual.onError(e_2);
                }
                else {
                    this.done = true;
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
        
        @Nullable
        @Override
        public R poll() {
            if (this.sourceMode == 2) {
                if (this.done) {
                    return null;
                }
                long dropped = 0L;
                while (true) {
                    final T v = this.s.poll();
                    if (v != null) {
                        try {
                            this.handler.accept(v, this);
                        }
                        catch (final Throwable error) {
                            final RuntimeException e_ = Operators.onNextPollError(v, error, this.actual.currentContext());
                            if (e_ != null) {
                                throw e_;
                            }
                            this.reset();
                            continue;
                        }
                        final R u = this.data;
                        this.data = null;
                        if (this.stop) {
                            if (this.error == null) {
                                this.done = true;
                                this.s.cancel();
                                this.actual.onComplete();
                                return u;
                            }
                            final Throwable e_2 = Operators.onNextError(v, this.error, this.actual.currentContext(), this.s);
                            if (e_2 != null) {
                                this.done = true;
                                throw Exceptions.propagate(e_2);
                            }
                            this.reset();
                        }
                        else {
                            if (u != null) {
                                return u;
                            }
                            ++dropped;
                        }
                    }
                    else {
                        if (dropped == 0L) {
                            return null;
                        }
                        this.request(dropped);
                        dropped = 0L;
                    }
                }
            }
            else {
                while (true) {
                    final T v2 = this.s.poll();
                    if (v2 == null) {
                        return null;
                    }
                    try {
                        this.handler.accept(v2, this);
                    }
                    catch (final Throwable error2) {
                        final RuntimeException e_3 = Operators.onNextPollError(v2, error2, this.actual.currentContext());
                        if (e_3 != null) {
                            throw e_3;
                        }
                        this.reset();
                        continue;
                    }
                    final R u2 = this.data;
                    this.data = null;
                    if (this.stop) {
                        this.done = true;
                        if (this.error == null) {
                            return u2;
                        }
                        final RuntimeException e_3 = Operators.onNextPollError(v2, this.error, this.actual.currentContext());
                        if (e_3 != null) {
                            throw e_3;
                        }
                        this.reset();
                    }
                    else {
                        if (u2 != null) {
                            return u2;
                        }
                        continue;
                    }
                }
            }
        }
        
        @Override
        public boolean isEmpty() {
            return this.s.isEmpty();
        }
        
        @Override
        public void clear() {
            this.s.clear();
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x4) != 0x0) {
                return 0;
            }
            final int m = this.s.requestFusion(requestedMode);
            return this.sourceMode = m;
        }
        
        @Override
        public int size() {
            return this.s.size();
        }
    }
}
