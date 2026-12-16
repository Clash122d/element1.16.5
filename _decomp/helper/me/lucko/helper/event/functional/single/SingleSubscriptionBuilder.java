// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.single;

import java.util.function.Consumer;
import java.util.function.BiConsumer;
import me.lucko.helper.event.SingleSubscription;
import java.util.function.BiPredicate;
import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;
import me.lucko.helper.event.functional.ExpiryTestStage;
import me.lucko.helper.utils.Delegates;
import java.util.function.Predicate;
import java.util.Objects;
import org.bukkit.event.EventPriority;
import javax.annotation.Nonnull;
import me.lucko.helper.event.functional.SubscriptionBuilder;
import org.bukkit.event.Event;

public interface SingleSubscriptionBuilder<T extends Event> extends SubscriptionBuilder<T>
{
    @Nonnull
    default <T extends Event> SingleSubscriptionBuilder<T> newBuilder(@Nonnull final Class<T> eventClass) {
        return newBuilder(eventClass, EventPriority.NORMAL);
    }
    
    @Nonnull
    default <T extends Event> SingleSubscriptionBuilder<T> newBuilder(@Nonnull final Class<T> eventClass, @Nonnull final EventPriority priority) {
        Objects.requireNonNull(eventClass, "eventClass");
        Objects.requireNonNull(priority, "priority");
        return new SingleSubscriptionBuilderImpl<T>(eventClass, priority);
    }
    
    @Nonnull
    default SingleSubscriptionBuilder<T> expireIf(@Nonnull final Predicate<T> predicate) {
        return this.expireIf(Delegates.predicateToBiPredicateSecond(predicate), ExpiryTestStage.PRE, ExpiryTestStage.POST_HANDLE);
    }
    
    @Nonnull
    default SingleSubscriptionBuilder<T> expireAfter(final long duration, @Nonnull final TimeUnit unit) {
        Objects.requireNonNull(unit, "unit");
        Preconditions.checkArgument(duration >= 1L, (Object)"duration < 1");
        final long expiry = Math.addExact(System.currentTimeMillis(), unit.toMillis(duration));
        return this.expireIf((handler, event) -> System.currentTimeMillis() > expiry, ExpiryTestStage.PRE);
    }
    
    @Nonnull
    default SingleSubscriptionBuilder<T> expireAfter(final long maxCalls) {
        Preconditions.checkArgument(maxCalls >= 1L, (Object)"maxCalls < 1");
        return this.expireIf((handler, event) -> handler.getCallCounter() >= maxCalls, ExpiryTestStage.PRE, ExpiryTestStage.POST_HANDLE);
    }
    
    @Nonnull
    SingleSubscriptionBuilder<T> filter(@Nonnull final Predicate<T> p0);
    
    @Nonnull
    SingleSubscriptionBuilder<T> expireIf(@Nonnull final BiPredicate<SingleSubscription<T>, T> p0, @Nonnull final ExpiryTestStage... p1);
    
    @Nonnull
    SingleSubscriptionBuilder<T> exceptionConsumer(@Nonnull final BiConsumer<? super T, Throwable> p0);
    
    @Nonnull
    SingleSubscriptionBuilder<T> handleSubclasses();
    
    @Nonnull
    SingleHandlerList<T> handlers();
    
    @Nonnull
    default SingleSubscription<T> handler(@Nonnull final Consumer<? super T> handler) {
        return this.handlers().consumer(handler).register();
    }
    
    @Nonnull
    default SingleSubscription<T> biHandler(@Nonnull final BiConsumer<SingleSubscription<T>, ? super T> handler) {
        return this.handlers().biConsumer(handler).register();
    }
}
