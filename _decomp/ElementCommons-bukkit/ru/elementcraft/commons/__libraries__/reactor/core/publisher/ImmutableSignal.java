// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import java.io.Serializable;

final class ImmutableSignal<T> implements Signal<T>, Serializable
{
    private static final long serialVersionUID = -2004454746525418508L;
    private final transient ContextView contextView;
    private final SignalType type;
    private final Throwable throwable;
    private final T value;
    private final transient Subscription subscription;
    private static final Signal<?> ON_COMPLETE;
    
    ImmutableSignal(final ContextView contextView, final SignalType type, @Nullable final T value, @Nullable final Throwable e, @Nullable final Subscription subscription) {
        this.contextView = contextView;
        this.value = value;
        this.subscription = subscription;
        this.throwable = e;
        this.type = type;
    }
    
    @Nullable
    @Override
    public Throwable getThrowable() {
        return this.throwable;
    }
    
    @Nullable
    @Override
    public Subscription getSubscription() {
        return this.subscription;
    }
    
    @Nullable
    @Override
    public T get() {
        return this.value;
    }
    
    @Override
    public SignalType getType() {
        return this.type;
    }
    
    @Override
    public ContextView getContextView() {
        return this.contextView;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || !(o instanceof Signal)) {
            return false;
        }
        final Signal<?> signal = (Signal<?>)o;
        if (this.getType() != signal.getType()) {
            return false;
        }
        if (this.isOnComplete()) {
            return true;
        }
        if (this.isOnSubscribe()) {
            return Objects.equals(this.getSubscription(), signal.getSubscription());
        }
        if (this.isOnError()) {
            return Objects.equals(this.getThrowable(), signal.getThrowable());
        }
        return this.isOnNext() && Objects.equals(this.get(), signal.get());
    }
    
    @Override
    public int hashCode() {
        final int result = this.getType().hashCode();
        if (this.isOnError()) {
            return 31 * result + ((this.getThrowable() != null) ? this.getThrowable().hashCode() : 0);
        }
        if (this.isOnNext()) {
            return 31 * result + ((this.get() != null) ? this.get().hashCode() : 0);
        }
        if (this.isOnSubscribe()) {
            return 31 * result + ((this.getSubscription() != null) ? this.getSubscription().hashCode() : 0);
        }
        return result;
    }
    
    @Override
    public String toString() {
        switch (this.getType()) {
            case ON_SUBSCRIBE: {
                return String.format("onSubscribe(%s)", this.getSubscription());
            }
            case ON_NEXT: {
                return String.format("onNext(%s)", this.get());
            }
            case ON_ERROR: {
                return String.format("onError(%s)", this.getThrowable());
            }
            case ON_COMPLETE: {
                return "onComplete()";
            }
            default: {
                return String.format("Signal type=%s", this.getType());
            }
        }
    }
    
    static <U> Signal<U> onComplete() {
        return (Signal<U>)ImmutableSignal.ON_COMPLETE;
    }
    
    static {
        ON_COMPLETE = new ImmutableSignal<Object>(Context.empty(), SignalType.ON_COMPLETE, null, null, null);
    }
}
