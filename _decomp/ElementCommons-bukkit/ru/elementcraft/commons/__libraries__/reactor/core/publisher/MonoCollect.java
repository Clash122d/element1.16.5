// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoCollect<T, R> extends MonoFromFluxOperator<T, R> implements Fuseable
{
    final Supplier<R> supplier;
    final BiConsumer<? super R, ? super T> action;
    
    MonoCollect(final Flux<? extends T> source, final Supplier<R> supplier, final BiConsumer<? super R, ? super T> action) {
        super(source);
        this.supplier = Objects.requireNonNull(supplier, "supplier");
        this.action = Objects.requireNonNull(action);
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        final R container = Objects.requireNonNull(this.supplier.get(), "The supplier returned a null container");
        return new CollectSubscriber<Object, Object>(actual, this.action, container);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class CollectSubscriber<T, R> extends Operators.BaseFluxToMonoOperator<T, R>
    {
        final BiConsumer<? super R, ? super T> action;
        R container;
        boolean done;
        
        CollectSubscriber(final CoreSubscriber<? super R> actual, final BiConsumer<? super R, ? super T> action, final R container) {
            super(actual);
            this.action = action;
            this.container = container;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            try {
                synchronized (this) {
                    final R c = this.container;
                    if (c != null) {
                        this.action.accept((Object)c, (Object)t);
                        return;
                    }
                }
                Operators.onDiscard(t, this.actual.currentContext());
            }
            catch (final Throwable e) {
                final Context ctx = this.actual.currentContext();
                Operators.onDiscard(t, ctx);
                this.onError(Operators.onOperatorError(this.s, e, t, ctx));
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final R c;
            synchronized (this) {
                c = this.container;
                this.container = null;
            }
            if (c == null) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.discard(c);
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.completePossiblyEmpty();
        }
        
        @Override
        public void cancel() {
            super.cancel();
            final R c;
            synchronized (this) {
                c = this.container;
                this.container = null;
            }
            if (c != null) {
                this.discard(c);
            }
        }
        
        @Override
        R accumulatedValue() {
            final R c;
            synchronized (this) {
                c = this.container;
                this.container = null;
            }
            return c;
        }
        
        void discard(final R v) {
            if (v instanceof Collection) {
                final Collection<?> c = (Collection<?>)v;
                Operators.onDiscardMultiple(c, this.actual.currentContext());
            }
            else {
                Operators.onDiscard(v, this.actual.currentContext());
            }
        }
    }
}
