// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.protocol;

import me.lucko.helper.event.functional.FunctionalHandlerList;
import java.util.function.Consumer;
import java.util.function.BiConsumer;
import me.lucko.helper.event.ProtocolSubscription;
import java.util.function.BiPredicate;
import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;
import me.lucko.helper.event.functional.ExpiryTestStage;
import me.lucko.helper.utils.Delegates;
import java.util.function.Predicate;
import java.util.Set;
import com.google.common.collect.ImmutableSet;
import java.util.Objects;
import com.comphenix.protocol.events.ListenerPriority;
import javax.annotation.Nonnull;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.PacketEvent;
import me.lucko.helper.event.functional.SubscriptionBuilder;

public interface ProtocolSubscriptionBuilder extends SubscriptionBuilder<PacketEvent>
{
    @Nonnull
    default ProtocolSubscriptionBuilder newBuilder(@Nonnull final PacketType... packets) {
        return newBuilder(ListenerPriority.NORMAL, packets);
    }
    
    @Nonnull
    default ProtocolSubscriptionBuilder newBuilder(@Nonnull final ListenerPriority priority, @Nonnull final PacketType... packets) {
        Objects.requireNonNull(priority, "priority");
        Objects.requireNonNull(packets, "packets");
        return new ProtocolSubscriptionBuilderImpl((Set<PacketType>)ImmutableSet.copyOf((Object[])packets), priority);
    }
    
    @Nonnull
    default ProtocolSubscriptionBuilder expireIf(@Nonnull final Predicate<PacketEvent> predicate) {
        return this.expireIf(Delegates.predicateToBiPredicateSecond(predicate), ExpiryTestStage.PRE, ExpiryTestStage.POST_HANDLE);
    }
    
    @Nonnull
    default ProtocolSubscriptionBuilder expireAfter(final long duration, @Nonnull final TimeUnit unit) {
        Objects.requireNonNull(unit, "unit");
        Preconditions.checkArgument(duration >= 1L, (Object)"duration < 1");
        final long expiry = Math.addExact(System.currentTimeMillis(), unit.toMillis(duration));
        return this.expireIf((handler, event) -> System.currentTimeMillis() > expiry, ExpiryTestStage.PRE);
    }
    
    @Nonnull
    default ProtocolSubscriptionBuilder expireAfter(final long maxCalls) {
        Preconditions.checkArgument(maxCalls >= 1L, (Object)"maxCalls < 1");
        return this.expireIf((handler, event) -> handler.getCallCounter() >= maxCalls, ExpiryTestStage.PRE, ExpiryTestStage.POST_HANDLE);
    }
    
    @Nonnull
    ProtocolSubscriptionBuilder filter(@Nonnull final Predicate<PacketEvent> p0);
    
    @Nonnull
    ProtocolSubscriptionBuilder expireIf(@Nonnull final BiPredicate<ProtocolSubscription, PacketEvent> p0, @Nonnull final ExpiryTestStage... p1);
    
    @Nonnull
    ProtocolSubscriptionBuilder exceptionConsumer(@Nonnull final BiConsumer<? super PacketEvent, Throwable> p0);
    
    @Nonnull
    ProtocolHandlerList handlers();
    
    @Nonnull
    default ProtocolSubscription handler(@Nonnull final Consumer<? super PacketEvent> handler) {
        return ((FunctionalHandlerList<T, ProtocolSubscription>)this.handlers().consumer(handler)).register();
    }
    
    @Nonnull
    default ProtocolSubscription biHandler(@Nonnull final BiConsumer<ProtocolSubscription, ? super PacketEvent> handler) {
        return ((FunctionalHandlerList<T, ProtocolSubscription>)this.handlers().biConsumer(handler)).register();
    }
}
