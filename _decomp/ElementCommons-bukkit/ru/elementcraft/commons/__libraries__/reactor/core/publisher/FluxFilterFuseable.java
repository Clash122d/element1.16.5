// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxFilterFuseable<T> extends InternalFluxOperator<T, T> implements Fuseable
{
    final Predicate<? super T> predicate;
    
    FluxFilterFuseable(final Flux<? extends T> source, final Predicate<? super T> predicate) {
        super(source);
        this.predicate = Objects.requireNonNull(predicate, "predicate");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        if (actual instanceof ConditionalSubscriber) {
            return new FilterFuseableConditionalSubscriber<Object>((ConditionalSubscriber)actual, this.predicate);
        }
        return new FilterFuseableSubscriber<Object>(actual, this.predicate);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class FilterFuseableSubscriber<T> implements InnerOperator<T, T>, QueueSubscription<T>, ConditionalSubscriber<T>
    {
        final CoreSubscriber<? super T> actual;
        final Context ctx;
        final Predicate<? super T> predicate;
        QueueSubscription<T> s;
        boolean done;
        int sourceMode;
        
        FilterFuseableSubscriber(final CoreSubscriber<? super T> actual, final Predicate<? super T> predicate) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.predicate = predicate;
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
                    Operators.onNextDropped(t, this.ctx);
                    return;
                }
                boolean b;
                try {
                    b = this.predicate.test(t);
                }
                catch (final Throwable e) {
                    final Throwable e_ = Operators.onNextError(t, e, this.ctx, this.s);
                    if (e_ != null) {
                        this.onError(e_);
                    }
                    else {
                        this.s.request(1L);
                    }
                    Operators.onDiscard(t, this.ctx);
                    return;
                }
                if (b) {
                    this.actual.onNext(t);
                }
                else {
                    this.s.request(1L);
                    Operators.onDiscard(t, this.ctx);
                }
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.ctx);
                return false;
            }
            boolean b;
            try {
                b = this.predicate.test(t);
            }
            catch (final Throwable e) {
                final Throwable e_ = Operators.onNextError(t, e, this.ctx, this.s);
                if (e_ != null) {
                    this.onError(e_);
                }
                Operators.onDiscard(t, this.ctx);
                return false;
            }
            if (b) {
                this.actual.onNext(t);
                return true;
            }
            Operators.onDiscard(t, this.ctx);
            return false;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.ctx);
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
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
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
        public T poll() {
            if (this.sourceMode == 2) {
                long dropped = 0L;
                while (true) {
                    final T v = this.s.poll();
                    try {
                        if (v == null || this.predicate.test(v)) {
                            if (dropped != 0L) {
                                this.request(dropped);
                            }
                            return v;
                        }
                        Operators.onDiscard(v, this.ctx);
                        ++dropped;
                    }
                    catch (final Throwable e) {
                        final RuntimeException e_ = Operators.onNextPollError(v, e, this.currentContext());
                        Operators.onDiscard(v, this.ctx);
                        if (e_ != null) {
                            throw e_;
                        }
                        continue;
                    }
                }
            }
            else {
                while (true) {
                    final T v2 = this.s.poll();
                    try {
                        if (v2 == null || this.predicate.test(v2)) {
                            return v2;
                        }
                        Operators.onDiscard(v2, this.ctx);
                    }
                    catch (final Throwable e2) {
                        final RuntimeException e_2 = Operators.onNextPollError(v2, e2, this.currentContext());
                        Operators.onDiscard(v2, this.ctx);
                        if (e_2 != null) {
                            throw e_2;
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
    
    static final class FilterFuseableConditionalSubscriber<T> implements InnerOperator<T, T>, ConditionalSubscriber<T>, QueueSubscription<T>
    {
        final ConditionalSubscriber<? super T> actual;
        final Context ctx;
        final Predicate<? super T> predicate;
        QueueSubscription<T> s;
        boolean done;
        int sourceMode;
        
        FilterFuseableConditionalSubscriber(final ConditionalSubscriber<? super T> actual, final Predicate<? super T> predicate) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.predicate = predicate;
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
                    Operators.onNextDropped(t, this.ctx);
                    return;
                }
                boolean b;
                try {
                    b = this.predicate.test(t);
                }
                catch (final Throwable e) {
                    final Throwable e_ = Operators.onNextError(t, e, this.ctx, this.s);
                    if (e_ != null) {
                        this.onError(e_);
                    }
                    else {
                        this.s.request(1L);
                    }
                    Operators.onDiscard(t, this.ctx);
                    return;
                }
                if (b) {
                    this.actual.onNext(t);
                }
                else {
                    this.s.request(1L);
                    Operators.onDiscard(t, this.ctx);
                }
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.ctx);
                return false;
            }
            boolean b;
            try {
                b = this.predicate.test(t);
            }
            catch (final Throwable e) {
                final Throwable e_ = Operators.onNextError(t, e, this.ctx, this.s);
                if (e_ != null) {
                    this.onError(e_);
                }
                Operators.onDiscard(t, this.ctx);
                return false;
            }
            if (b) {
                return this.actual.tryOnNext(t);
            }
            Operators.onDiscard(t, this.ctx);
            return false;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.ctx);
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
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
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
        public T poll() {
            if (this.sourceMode == 2) {
                long dropped = 0L;
                while (true) {
                    final T v = this.s.poll();
                    try {
                        if (v == null || this.predicate.test(v)) {
                            if (dropped != 0L) {
                                this.request(dropped);
                            }
                            return v;
                        }
                        Operators.onDiscard(v, this.ctx);
                        ++dropped;
                    }
                    catch (final Throwable e) {
                        final RuntimeException e_ = Operators.onNextPollError(v, e, this.ctx);
                        Operators.onDiscard(v, this.ctx);
                        if (e_ != null) {
                            throw e_;
                        }
                        continue;
                    }
                }
            }
            else {
                while (true) {
                    final T v2 = this.s.poll();
                    try {
                        if (v2 == null || this.predicate.test(v2)) {
                            return v2;
                        }
                        Operators.onDiscard(v2, this.ctx);
                    }
                    catch (final Throwable e2) {
                        final RuntimeException e_2 = Operators.onNextPollError(v2, e2, this.ctx);
                        Operators.onDiscard(v2, this.ctx);
                        if (e_2 != null) {
                            throw e_2;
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
        public int size() {
            return this.s.size();
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x4) != 0x0) {
                return 0;
            }
            final int m = this.s.requestFusion(requestedMode);
            return this.sourceMode = m;
        }
    }
}
