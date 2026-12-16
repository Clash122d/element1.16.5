// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.protocol;

import me.lucko.helper.event.functional.SubscriptionBuilder;
import java.util.Objects;
import me.lucko.helper.event.functional.ExpiryTestStage;
import javax.annotation.Nonnull;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import me.lucko.helper.event.ProtocolSubscription;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.List;
import com.comphenix.protocol.events.PacketEvent;
import java.util.function.BiConsumer;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.PacketType;
import java.util.Set;

class ProtocolSubscriptionBuilderImpl implements ProtocolSubscriptionBuilder
{
    final Set<PacketType> types;
    final ListenerPriority priority;
    BiConsumer<? super PacketEvent, Throwable> exceptionConsumer;
    final List<Predicate<PacketEvent>> filters;
    final List<BiPredicate<ProtocolSubscription, PacketEvent>> preExpiryTests;
    final List<BiPredicate<ProtocolSubscription, PacketEvent>> midExpiryTests;
    final List<BiPredicate<ProtocolSubscription, PacketEvent>> postExpiryTests;
    
    ProtocolSubscriptionBuilderImpl(final Set<PacketType> types, final ListenerPriority priority) {
        this.exceptionConsumer = ProtocolSubscriptionBuilderImpl.DEFAULT_EXCEPTION_CONSUMER;
        this.filters = new ArrayList<Predicate<PacketEvent>>(3);
        this.preExpiryTests = new ArrayList<BiPredicate<ProtocolSubscription, PacketEvent>>(0);
        this.midExpiryTests = new ArrayList<BiPredicate<ProtocolSubscription, PacketEvent>>(0);
        this.postExpiryTests = new ArrayList<BiPredicate<ProtocolSubscription, PacketEvent>>(0);
        this.types = (Set<PacketType>)ImmutableSet.copyOf((Collection)types);
        this.priority = priority;
    }
    
    @Nonnull
    @Override
    public ProtocolSubscriptionBuilder expireIf(@Nonnull final BiPredicate<ProtocolSubscription, PacketEvent> predicate, @Nonnull final ExpiryTestStage... testPoints) {
        Objects.requireNonNull(testPoints, "testPoints");
        Objects.requireNonNull(predicate, "predicate");
        for (final ExpiryTestStage testPoint : testPoints) {
            switch (testPoint) {
                case PRE: {
                    this.preExpiryTests.add(predicate);
                    break;
                }
                case POST_FILTER: {
                    this.midExpiryTests.add(predicate);
                    break;
                }
                case POST_HANDLE: {
                    this.postExpiryTests.add(predicate);
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Unknown ExpiryTestPoint: " + testPoint);
                }
            }
        }
        return this;
    }
    
    @Nonnull
    @Override
    public ProtocolSubscriptionBuilder filter(@Nonnull final Predicate<PacketEvent> predicate) {
        Objects.requireNonNull(predicate, "predicate");
        this.filters.add(predicate);
        return this;
    }
    
    @Nonnull
    @Override
    public ProtocolSubscriptionBuilder exceptionConsumer(@Nonnull final BiConsumer<? super PacketEvent, Throwable> exceptionConsumer) {
        Objects.requireNonNull(exceptionConsumer, "exceptionConsumer");
        this.exceptionConsumer = exceptionConsumer;
        return this;
    }
    
    @Nonnull
    @Override
    public ProtocolHandlerList handlers() {
        return new ProtocolHandlerListImpl(this);
    }
}
