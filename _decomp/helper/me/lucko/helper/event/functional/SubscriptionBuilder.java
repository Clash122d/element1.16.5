// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional;

import me.lucko.helper.internal.exception.HelperExceptions;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nonnull;
import java.util.function.Predicate;
import java.util.function.BiConsumer;

public interface SubscriptionBuilder<T>
{
    public static final BiConsumer<Object, Throwable> DEFAULT_EXCEPTION_CONSUMER = HelperExceptions::reportEvent;
    
    @Nonnull
    SubscriptionBuilder<T> expireIf(@Nonnull final Predicate<T> p0);
    
    @Nonnull
    SubscriptionBuilder<T> expireAfter(final long p0, @Nonnull final TimeUnit p1);
    
    @Nonnull
    SubscriptionBuilder<T> expireAfter(final long p0);
    
    @Nonnull
    SubscriptionBuilder<T> filter(@Nonnull final Predicate<T> p0);
}
