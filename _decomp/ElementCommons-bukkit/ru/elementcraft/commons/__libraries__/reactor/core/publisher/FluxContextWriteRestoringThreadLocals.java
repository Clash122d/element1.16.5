// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import io.micrometer.context.ContextSnapshot;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.function.Function;

final class FluxContextWriteRestoringThreadLocals<T> extends FluxOperator<T, T>
{
    final Function<Context, Context> doOnContext;
    
    FluxContextWriteRestoringThreadLocals(final Flux<? extends T> source, final Function<Context, Context> doOnContext) {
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
    
    static class ContextWriteRestoringThreadLocalsSubscriber<T> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final Fuseable.ConditionalSubscriber<? super T> actualConditional;
        final Context context;
        Subscription s;
        
        ContextWriteRestoringThreadLocalsSubscriber(final CoreSubscriber<? super T> actual, final Context context) {
            this.actual = actual;
            this.context = context;
            if (actual instanceof Fuseable.ConditionalSubscriber) {
                this.actualConditional = (Fuseable.ConditionalSubscriber)actual;
            }
            else {
                this.actualConditional = null;
            }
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
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                this.actual.onNext(t);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                if (this.actualConditional != null) {
                    return this.actualConditional.tryOnNext(t);
                }
                this.actual.onNext(t);
                return true;
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            try (final ContextSnapshot.Scope ignored = ContextPropagation.setThreadLocals(this.actual.currentContext())) {
                this.actual.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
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
    
    static final class FuseableContextWriteRestoringThreadLocalsSubscriber<T> extends ContextWriteRestoringThreadLocalsSubscriber<T> implements Fuseable.QueueSubscription<T>
    {
        FuseableContextWriteRestoringThreadLocalsSubscriber(final CoreSubscriber<? super T> actual, final Context context) {
            super(actual, context);
        }
        
        @Override
        public void onNext(final T t) {
            super.onNext(t);
        }
        
        @Override
        public T poll() {
            throw new UnsupportedOperationException("Nope");
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return 0;
        }
        
        @Override
        public int size() {
            throw new UnsupportedOperationException("Nope");
        }
        
        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("Nope");
        }
        
        @Override
        public void clear() {
            throw new UnsupportedOperationException("Nope");
        }
    }
}
