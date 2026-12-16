// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import io.micrometer.context.ContextSnapshot;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.function.Function;

final class MonoContextWriteRestoringThreadLocals<T> extends MonoOperator<T, T>
{
    final Function<Context, Context> doOnContext;
    
    MonoContextWriteRestoringThreadLocals(final Mono<? extends T> source, final Function<Context, Context> doOnContext) {
        super(source);
        this.doOnContext = Objects.requireNonNull(doOnContext, "doOnContext");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final Context c = this.doOnContext.apply(actual.currentContext());
        try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(c)) {
            this.source.subscribe(new ContextWriteRestoringThreadLocalsSubscriber<Object>((CoreSubscriber<? super I>)actual, c));
        }
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ContextWriteRestoringThreadLocalsSubscriber<T> implements InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final Context context;
        Subscription s;
        boolean done;
        
        ContextWriteRestoringThreadLocalsSubscriber(final CoreSubscriber<? super T> actual, final Context context) {
            this.actual = actual;
            this.context = context;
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
        public Context currentContext() {
            return this.context;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                if (Operators.validate(this.s, s)) {
                    this.s = s;
                    this.actual.onSubscribe(this);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.done = true;
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                this.actual.onNext(t);
                this.actual.onComplete();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.context);
                return;
            }
            this.done = true;
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                this.actual.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                this.actual.onComplete();
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.context)) {
                this.s.request(n);
            }
        }
        
        @Override
        public void cancel() {
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.context)) {
                this.s.cancel();
            }
        }
    }
}
