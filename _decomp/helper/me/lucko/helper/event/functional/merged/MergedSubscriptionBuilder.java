// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.merged;

import java.util.function.Consumer;
import java.util.function.BiConsumer;
import java.util.function.Function;
import me.lucko.helper.event.MergedSubscription;
import java.util.function.BiPredicate;
import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;
import me.lucko.helper.event.functional.ExpiryTestStage;
import me.lucko.helper.utils.Delegates;
import java.util.function.Predicate;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Event;
import com.google.common.reflect.TypeToken;
import java.util.Objects;
import javax.annotation.Nonnull;
import me.lucko.helper.event.functional.SubscriptionBuilder;

public interface MergedSubscriptionBuilder<T> extends SubscriptionBuilder<T>
{
    @Nonnull
    default <T> MergedSubscriptionBuilder<T> newBuilder(@Nonnull final Class<T> handledClass) {
        Objects.requireNonNull(handledClass, "handledClass");
        return new MergedSubscriptionBuilderImpl<T>((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)handledClass));
    }
    
    @Nonnull
    default <T> MergedSubscriptionBuilder<T> newBuilder(@Nonnull final TypeToken<T> type) {
        Objects.requireNonNull(type, "type");
        return new MergedSubscriptionBuilderImpl<T>(type);
    }
    
    @Nonnull
    @SafeVarargs
    default <S extends Event> MergedSubscriptionBuilder<S> newBuilder(@Nonnull final Class<S> superClass, @Nonnull final Class<? extends S>... eventClasses) {
        return newBuilder(superClass, EventPriority.NORMAL, eventClasses);
    }
    
    @Nonnull
    @SafeVarargs
    default <S extends Event> MergedSubscriptionBuilder<S> newBuilder(@Nonnull final Class<S> superClass, @Nonnull final EventPriority priority, @Nonnull final Class<? extends S>... eventClasses) {
        Objects.requireNonNull(superClass, "superClass");
        Objects.requireNonNull(eventClasses, "eventClasses");
        Objects.requireNonNull(priority, "priority");
        if (eventClasses.length < 2) {
            throw new IllegalArgumentException("merge method used for only one subclass");
        }
        final MergedSubscriptionBuilderImpl<S> h = new MergedSubscriptionBuilderImpl<S>((com.google.common.reflect.TypeToken<S>)TypeToken.of((Class)superClass));
        for (final Class<? extends S> clazz : eventClasses) {
            h.bindEvent(clazz, priority, e -> e);
        }
        return h;
    }
    
    @Nonnull
    default MergedSubscriptionBuilder<T> expireIf(@Nonnull final Predicate<T> predicate) {
        return this.expireIf(Delegates.predicateToBiPredicateSecond(predicate), ExpiryTestStage.PRE, ExpiryTestStage.POST_HANDLE);
    }
    
    @Nonnull
    default MergedSubscriptionBuilder<T> expireAfter(final long duration, @Nonnull final TimeUnit unit) {
        Objects.requireNonNull(unit, "unit");
        Preconditions.checkArgument(duration >= 1L, (Object)"duration < 1");
        final long expiry = Math.addExact(System.currentTimeMillis(), unit.toMillis(duration));
        return this.expireIf((handler, event) -> System.currentTimeMillis() > expiry, ExpiryTestStage.PRE);
    }
    
    @Nonnull
    default MergedSubscriptionBuilder<T> expireAfter(final long maxCalls) {
        Preconditions.checkArgument(maxCalls >= 1L, (Object)"maxCalls < 1");
        return this.expireIf((handler, event) -> handler.getCallCounter() >= maxCalls, ExpiryTestStage.PRE, ExpiryTestStage.POST_HANDLE);
    }
    
    @Nonnull
    MergedSubscriptionBuilder<T> filter(@Nonnull final Predicate<T> p0);
    
    @Nonnull
    MergedSubscriptionBuilder<T> expireIf(@Nonnull final BiPredicate<MergedSubscription<T>, T> p0, @Nonnull final ExpiryTestStage... p1);
    
    @Nonnull
     <E extends Event> MergedSubscriptionBuilder<T> bindEvent(@Nonnull final Class<E> p0, @Nonnull final Function<E, T> p1);
    
    @Nonnull
     <E extends Event> MergedSubscriptionBuilder<T> bindEvent(@Nonnull final Class<E> p0, @Nonnull final EventPriority p1, @Nonnull final Function<E, T> p2);
    
    @Nonnull
    MergedSubscriptionBuilder<T> exceptionConsumer(@Nonnull final BiConsumer<Event, Throwable> p0);
    
    @Nonnull
    MergedHandlerList<T> handlers();
    
    @Nonnull
    default MergedSubscription<T> handler(@Nonnull final Consumer<? super T> handler) {
        return this.handlers().consumer(handler).register();
    }
    
    @Nonnull
    default MergedSubscription<T> biHandler(@Nonnull final BiConsumer<MergedSubscription<T>, ? super T> handler) {
        return this.handlers().biConsumer(handler).register();
    }
}
