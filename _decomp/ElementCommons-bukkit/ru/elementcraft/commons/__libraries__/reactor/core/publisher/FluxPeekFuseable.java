// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxPeekFuseable<T> extends InternalFluxOperator<T, T> implements Fuseable, SignalPeek<T>
{
    final Consumer<? super Subscription> onSubscribeCall;
    final Consumer<? super T> onNextCall;
    final Consumer<? super Throwable> onErrorCall;
    final Runnable onCompleteCall;
    final Runnable onAfterTerminateCall;
    final LongConsumer onRequestCall;
    final Runnable onCancelCall;
    
    FluxPeekFuseable(final Flux<? extends T> source, @Nullable final Consumer<? super Subscription> onSubscribeCall, @Nullable final Consumer<? super T> onNextCall, @Nullable final Consumer<? super Throwable> onErrorCall, @Nullable final Runnable onCompleteCall, @Nullable final Runnable onAfterTerminateCall, @Nullable final LongConsumer onRequestCall, @Nullable final Runnable onCancelCall) {
        super(source);
        this.onSubscribeCall = onSubscribeCall;
        this.onNextCall = onNextCall;
        this.onErrorCall = onErrorCall;
        this.onCompleteCall = onCompleteCall;
        this.onAfterTerminateCall = onAfterTerminateCall;
        this.onRequestCall = onRequestCall;
        this.onCancelCall = onCancelCall;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        if (actual instanceof ConditionalSubscriber) {
            return new PeekFuseableConditionalSubscriber<Object>((ConditionalSubscriber)actual, this);
        }
        return new PeekFuseableSubscriber<Object>(actual, this);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    @Nullable
    @Override
    public Consumer<? super Subscription> onSubscribeCall() {
        return this.onSubscribeCall;
    }
    
    @Nullable
    @Override
    public Consumer<? super T> onNextCall() {
        return this.onNextCall;
    }
    
    @Nullable
    @Override
    public Consumer<? super Throwable> onErrorCall() {
        return this.onErrorCall;
    }
    
    @Nullable
    @Override
    public Runnable onCompleteCall() {
        return this.onCompleteCall;
    }
    
    @Nullable
    @Override
    public Runnable onAfterTerminateCall() {
        return this.onAfterTerminateCall;
    }
    
    @Nullable
    @Override
    public LongConsumer onRequestCall() {
        return this.onRequestCall;
    }
    
    @Nullable
    @Override
    public Runnable onCancelCall() {
        return this.onCancelCall;
    }
    
    static final class PeekFuseableSubscriber<T> implements InnerOperator<T, T>, QueueSubscription<T>
    {
        final CoreSubscriber<? super T> actual;
        final SignalPeek<T> parent;
        QueueSubscription<T> s;
        int sourceMode;
        volatile boolean done;
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        PeekFuseableSubscriber(final CoreSubscriber<? super T> actual, final SignalPeek<T> parent) {
            this.actual = actual;
            this.parent = parent;
        }
        
        @Override
        public Context currentContext() {
            final Context c = this.actual.currentContext();
            final Consumer<? super Context> contextHook = this.parent.onCurrentContextCall();
            if (!c.isEmpty() && contextHook != null) {
                contextHook.accept(c);
            }
            return c;
        }
        
        @Override
        public void request(final long n) {
            final LongConsumer requestHook = this.parent.onRequestCall();
            if (requestHook != null) {
                try {
                    requestHook.accept(n);
                }
                catch (final Throwable e) {
                    Operators.onOperatorError(e, this.actual.currentContext());
                }
            }
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            final Runnable cancelHook = this.parent.onCancelCall();
            if (cancelHook != null) {
                try {
                    cancelHook.run();
                }
                catch (final Throwable e) {
                    this.onError(Operators.onOperatorError(this.s, e, this.actual.currentContext()));
                    return;
                }
            }
            this.s.cancel();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                final Consumer<? super Subscription> subscribeHook = this.parent.onSubscribeCall();
                if (subscribeHook != null) {
                    try {
                        subscribeHook.accept(s);
                    }
                    catch (final Throwable e) {
                        Operators.error(this.actual, Operators.onOperatorError(s, e, this.actual.currentContext()));
                        return;
                    }
                }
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
                final Consumer<? super T> nextHook = this.parent.onNextCall();
                if (nextHook != null) {
                    try {
                        nextHook.accept(t);
                    }
                    catch (final Throwable e) {
                        final Throwable e_ = Operators.onNextError(t, e, this.actual.currentContext(), this.s);
                        if (e_ == null) {
                            this.request(1L);
                            return;
                        }
                        this.onError(e_);
                        return;
                    }
                }
                this.actual.onNext(t);
            }
        }
        
        @Override
        public void onError(Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final Consumer<? super Throwable> errorHook = this.parent.onErrorCall();
            if (errorHook != null) {
                Exceptions.throwIfFatal(t);
                try {
                    errorHook.accept(t);
                }
                catch (final Throwable e) {
                    t = Operators.onOperatorError(null, e, t, this.actual.currentContext());
                }
            }
            try {
                this.actual.onError(t);
            }
            catch (final UnsupportedOperationException use) {
                if (errorHook == null || (!Exceptions.isErrorCallbackNotImplemented(use) && use.getCause() != t)) {
                    throw use;
                }
            }
            final Runnable afterTerminateHook = this.parent.onAfterTerminateCall();
            if (afterTerminateHook != null) {
                try {
                    afterTerminateHook.run();
                }
                catch (final Throwable e2) {
                    FluxPeek.afterErrorWithFailure(this.parent, e2, t, this.actual.currentContext());
                }
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            if (this.sourceMode == 2) {
                this.done = true;
                this.actual.onComplete();
            }
            else {
                final Runnable completeHook = this.parent.onCompleteCall();
                if (completeHook != null) {
                    try {
                        completeHook.run();
                    }
                    catch (final Throwable e) {
                        this.onError(Operators.onOperatorError(this.s, e, this.actual.currentContext()));
                        return;
                    }
                }
                this.done = true;
                this.actual.onComplete();
                final Runnable afterTerminateHook = this.parent.onAfterTerminateCall();
                if (afterTerminateHook != null) {
                    try {
                        afterTerminateHook.run();
                    }
                    catch (final Throwable e2) {
                        FluxPeek.afterCompleteWithFailure(this.parent, e2, this.actual.currentContext());
                    }
                }
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public T poll() {
            final boolean d = this.done;
            T v;
            try {
                v = this.s.poll();
            }
            catch (final Throwable e) {
                final Consumer<? super Throwable> errorHook = this.parent.onErrorCall();
                if (errorHook != null) {
                    try {
                        errorHook.accept(e);
                    }
                    catch (final Throwable errorCallbackError) {
                        throw Exceptions.propagate(Operators.onOperatorError(this.s, errorCallbackError, e, this.actual.currentContext()));
                    }
                }
                final Runnable afterTerminateHook = this.parent.onAfterTerminateCall();
                if (afterTerminateHook != null) {
                    try {
                        afterTerminateHook.run();
                    }
                    catch (final Throwable afterTerminateCallbackError) {
                        throw Exceptions.propagate(Operators.onOperatorError(this.s, afterTerminateCallbackError, e, this.actual.currentContext()));
                    }
                }
                throw Exceptions.propagate(Operators.onOperatorError(this.s, e, this.actual.currentContext()));
            }
            final Consumer<? super T> nextHook = this.parent.onNextCall();
            if (v != null && nextHook != null) {
                try {
                    nextHook.accept(v);
                }
                catch (final Throwable e2) {
                    final Throwable e_ = Operators.onNextError(v, e2, this.actual.currentContext(), this.s);
                    if (e_ == null) {
                        return this.poll();
                    }
                    throw Exceptions.propagate(e_);
                }
            }
            if (v == null && (d || this.sourceMode == 1)) {
                Runnable call = this.parent.onCompleteCall();
                if (call != null) {
                    call.run();
                }
                call = this.parent.onAfterTerminateCall();
                if (call != null) {
                    call.run();
                }
            }
            return v;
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
    
    static final class PeekFuseableConditionalSubscriber<T> implements ConditionalSubscriber<T>, InnerOperator<T, T>, QueueSubscription<T>
    {
        final ConditionalSubscriber<? super T> actual;
        final SignalPeek<T> parent;
        QueueSubscription<T> s;
        int sourceMode;
        volatile boolean done;
        
        PeekFuseableConditionalSubscriber(final ConditionalSubscriber<? super T> actual, final SignalPeek<T> parent) {
            this.actual = actual;
            this.parent = parent;
        }
        
        @Override
        public Context currentContext() {
            final Context c = this.actual.currentContext();
            final Consumer<? super Context> contextHook = this.parent.onCurrentContextCall();
            if (!c.isEmpty() && contextHook != null) {
                contextHook.accept(c);
            }
            return c;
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
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void request(final long n) {
            final LongConsumer requestHook = this.parent.onRequestCall();
            if (requestHook != null) {
                try {
                    requestHook.accept(n);
                }
                catch (final Throwable e) {
                    Operators.onOperatorError(e, this.actual.currentContext());
                }
            }
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            final Runnable cancelHook = this.parent.onCancelCall();
            if (cancelHook != null) {
                try {
                    cancelHook.run();
                }
                catch (final Throwable e) {
                    this.onError(Operators.onOperatorError(this.s, e, this.actual.currentContext()));
                    return;
                }
            }
            this.s.cancel();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                final Consumer<? super Subscription> subscribeHook = this.parent.onSubscribeCall();
                if (subscribeHook != null) {
                    try {
                        subscribeHook.accept(s);
                    }
                    catch (final Throwable e) {
                        Operators.error(this.actual, Operators.onOperatorError(s, e, this.actual.currentContext()));
                        return;
                    }
                }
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
                final Consumer<? super T> nextHook = this.parent.onNextCall();
                if (nextHook != null) {
                    try {
                        nextHook.accept(t);
                    }
                    catch (final Throwable e) {
                        final Throwable e_ = Operators.onNextError(t, e, this.actual.currentContext(), this.s);
                        if (e_ == null) {
                            this.request(1L);
                            return;
                        }
                        this.onError(e_);
                        return;
                    }
                }
                this.actual.onNext(t);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return false;
            }
            final Consumer<? super T> nextHook = this.parent.onNextCall();
            if (nextHook != null) {
                try {
                    nextHook.accept(t);
                }
                catch (final Throwable e) {
                    final Throwable e_ = Operators.onNextError(t, e, this.actual.currentContext(), this.s);
                    if (e_ == null) {
                        return false;
                    }
                    this.onError(e_);
                    return true;
                }
            }
            return this.actual.tryOnNext(t);
        }
        
        @Override
        public void onError(Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final Consumer<? super Throwable> errorHook = this.parent.onErrorCall();
            if (errorHook != null) {
                Exceptions.throwIfFatal(t);
                try {
                    errorHook.accept(t);
                }
                catch (final Throwable e) {
                    t = Operators.onOperatorError(null, e, t, this.actual.currentContext());
                }
            }
            try {
                this.actual.onError(t);
            }
            catch (final UnsupportedOperationException use) {
                if (errorHook == null || (!Exceptions.isErrorCallbackNotImplemented(use) && use.getCause() != t)) {
                    throw use;
                }
            }
            final Runnable afterTerminateHook = this.parent.onAfterTerminateCall();
            if (afterTerminateHook != null) {
                try {
                    afterTerminateHook.run();
                }
                catch (final Throwable e2) {
                    FluxPeek.afterErrorWithFailure(this.parent, e2, t, this.actual.currentContext());
                }
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            if (this.sourceMode == 2) {
                this.done = true;
                this.actual.onComplete();
            }
            else {
                final Runnable completeHook = this.parent.onCompleteCall();
                if (completeHook != null) {
                    try {
                        completeHook.run();
                    }
                    catch (final Throwable e) {
                        this.onError(Operators.onOperatorError(this.s, e, this.actual.currentContext()));
                        return;
                    }
                }
                this.done = true;
                this.actual.onComplete();
                final Runnable afterTerminateHook = this.parent.onAfterTerminateCall();
                if (afterTerminateHook != null) {
                    try {
                        afterTerminateHook.run();
                    }
                    catch (final Throwable e2) {
                        FluxPeek.afterCompleteWithFailure(this.parent, e2, this.actual.currentContext());
                    }
                }
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public T poll() {
            final boolean d = this.done;
            T v;
            try {
                v = this.s.poll();
            }
            catch (final Throwable e) {
                final Consumer<? super Throwable> errorHook = this.parent.onErrorCall();
                if (errorHook != null) {
                    try {
                        errorHook.accept(e);
                    }
                    catch (final Throwable errorCallbackError) {
                        throw Exceptions.propagate(Operators.onOperatorError(this.s, errorCallbackError, e, this.actual.currentContext()));
                    }
                }
                final Runnable afterTerminateHook = this.parent.onAfterTerminateCall();
                if (afterTerminateHook != null) {
                    try {
                        afterTerminateHook.run();
                    }
                    catch (final Throwable afterTerminateCallbackError) {
                        throw Exceptions.propagate(Operators.onOperatorError(this.s, afterTerminateCallbackError, e, this.actual.currentContext()));
                    }
                }
                throw Exceptions.propagate(Operators.onOperatorError(this.s, e, this.actual.currentContext()));
            }
            final Consumer<? super T> nextHook = this.parent.onNextCall();
            if (v != null && nextHook != null) {
                try {
                    nextHook.accept(v);
                }
                catch (final Throwable e2) {
                    final Throwable e_ = Operators.onNextError(v, e2, this.actual.currentContext(), this.s);
                    if (e_ == null) {
                        return this.poll();
                    }
                    throw Exceptions.propagate(e_);
                }
            }
            if (v == null && (d || this.sourceMode == 1)) {
                Runnable call = this.parent.onCompleteCall();
                if (call != null) {
                    call.run();
                }
                call = this.parent.onAfterTerminateCall();
                if (call != null) {
                    call.run();
                }
            }
            return v;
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
    
    static final class PeekConditionalSubscriber<T> implements ConditionalSubscriber<T>, InnerOperator<T, T>
    {
        final ConditionalSubscriber<? super T> actual;
        final SignalPeek<T> parent;
        Subscription s;
        boolean done;
        
        PeekConditionalSubscriber(final ConditionalSubscriber<? super T> actual, final SignalPeek<T> parent) {
            this.actual = actual;
            this.parent = parent;
        }
        
        @Override
        public Context currentContext() {
            final Context c = this.actual.currentContext();
            if (!c.isEmpty() && this.parent.onCurrentContextCall() != null) {
                this.parent.onCurrentContextCall().accept(c);
            }
            return c;
        }
        
        @Override
        public void request(final long n) {
            final LongConsumer requestHook = this.parent.onRequestCall();
            if (requestHook != null) {
                try {
                    requestHook.accept(n);
                }
                catch (final Throwable e) {
                    Operators.onOperatorError(e, this.actual.currentContext());
                }
            }
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            final Runnable cancelHook = this.parent.onCancelCall();
            if (cancelHook != null) {
                try {
                    cancelHook.run();
                }
                catch (final Throwable e) {
                    this.onError(Operators.onOperatorError(this.s, e, this.actual.currentContext()));
                    return;
                }
            }
            this.s.cancel();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                final Consumer<? super Subscription> subscribeHook = this.parent.onSubscribeCall();
                if (subscribeHook != null) {
                    try {
                        subscribeHook.accept(s);
                    }
                    catch (final Throwable e) {
                        Operators.error(this.actual, Operators.onOperatorError(s, e, this.actual.currentContext()));
                        return;
                    }
                }
                this.s = s;
                this.actual.onSubscribe(this);
            }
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
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            final Consumer<? super T> nextHook = this.parent.onNextCall();
            if (nextHook != null) {
                try {
                    nextHook.accept(t);
                }
                catch (final Throwable e) {
                    final Throwable e_ = Operators.onNextError(t, e, this.actual.currentContext(), this.s);
                    if (e_ == null) {
                        this.request(1L);
                        return;
                    }
                    this.onError(e_);
                    return;
                }
            }
            this.actual.onNext(t);
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return false;
            }
            final Consumer<? super T> nextHook = this.parent.onNextCall();
            if (nextHook != null) {
                try {
                    nextHook.accept(t);
                }
                catch (final Throwable e) {
                    final Throwable e_ = Operators.onNextError(t, e, this.actual.currentContext(), this.s);
                    if (e_ == null) {
                        return false;
                    }
                    this.onError(e_);
                    return true;
                }
            }
            return this.actual.tryOnNext(t);
        }
        
        @Override
        public void onError(Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final Consumer<? super Throwable> errorHook = this.parent.onErrorCall();
            if (errorHook != null) {
                Exceptions.throwIfFatal(t);
                try {
                    errorHook.accept(t);
                }
                catch (final Throwable e) {
                    t = Operators.onOperatorError(null, e, t, this.actual.currentContext());
                }
            }
            try {
                this.actual.onError(t);
            }
            catch (final UnsupportedOperationException use) {
                if (errorHook == null || (!Exceptions.isErrorCallbackNotImplemented(use) && use.getCause() != t)) {
                    throw use;
                }
            }
            final Runnable afterTerminateHook = this.parent.onAfterTerminateCall();
            if (afterTerminateHook != null) {
                try {
                    afterTerminateHook.run();
                }
                catch (final Throwable e2) {
                    FluxPeek.afterErrorWithFailure(this.parent, e2, t, this.actual.currentContext());
                }
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            final Runnable completeHook = this.parent.onCompleteCall();
            if (completeHook != null) {
                try {
                    completeHook.run();
                }
                catch (final Throwable e) {
                    this.onError(Operators.onOperatorError(this.s, e, this.actual.currentContext()));
                    return;
                }
            }
            this.done = true;
            this.actual.onComplete();
            final Runnable afterTerminateHook = this.parent.onAfterTerminateCall();
            if (afterTerminateHook != null) {
                try {
                    afterTerminateHook.run();
                }
                catch (final Throwable e2) {
                    FluxPeek.afterCompleteWithFailure(this.parent, e2, this.actual.currentContext());
                }
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
    }
}
