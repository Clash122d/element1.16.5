// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;

public final class Notification<T>
{
    final Object value;
    static final Notification<Object> COMPLETE;
    
    private Notification(@Nullable final Object value) {
        this.value = value;
    }
    
    public boolean isOnComplete() {
        return this.value == null;
    }
    
    public boolean isOnError() {
        return NotificationLite.isError(this.value);
    }
    
    public boolean isOnNext() {
        final Object o = this.value;
        return o != null && !NotificationLite.isError(o);
    }
    
    @Nullable
    public T getValue() {
        final Object o = this.value;
        if (o != null && !NotificationLite.isError(o)) {
            return (T)this.value;
        }
        return null;
    }
    
    @Nullable
    public Throwable getError() {
        final Object o = this.value;
        if (NotificationLite.isError(o)) {
            return NotificationLite.getError(o);
        }
        return null;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof Notification) {
            final Notification<?> n = (Notification<?>)obj;
            return Objects.equals(this.value, n.value);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        final Object o = this.value;
        return (o != null) ? o.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        final Object o = this.value;
        if (o == null) {
            return "OnCompleteNotification";
        }
        if (NotificationLite.isError(o)) {
            return "OnErrorNotification[" + NotificationLite.getError(o) + "]";
        }
        return "OnNextNotification[" + this.value + "]";
    }
    
    @NonNull
    public static <T> Notification<T> createOnNext(final T value) {
        Objects.requireNonNull(value, "value is null");
        return new Notification<T>(value);
    }
    
    @NonNull
    public static <T> Notification<T> createOnError(@NonNull final Throwable error) {
        Objects.requireNonNull(error, "error is null");
        return new Notification<T>(NotificationLite.error(error));
    }
    
    @NonNull
    public static <T> Notification<T> createOnComplete() {
        return (Notification<T>)Notification.COMPLETE;
    }
    
    static {
        COMPLETE = new Notification<Object>(null);
    }
}
