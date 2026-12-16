// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.merged;

import me.lucko.helper.event.functional.SubscriptionBuilder;
import me.lucko.helper.event.functional.ExpiryTestStage;
import java.util.Objects;
import org.bukkit.event.EventPriority;
import java.util.function.Function;
import javax.annotation.Nonnull;
import java.util.ArrayList;
import java.util.HashMap;
import me.lucko.helper.event.MergedSubscription;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.List;
import java.util.function.BiConsumer;
import org.bukkit.event.Event;
import java.util.Map;
import com.google.common.reflect.TypeToken;

class MergedSubscriptionBuilderImpl<T> implements MergedSubscriptionBuilder<T>
{
    final TypeToken<T> handledClass;
    final Map<Class<? extends Event>, MergedHandlerMapping<T, ? extends Event>> mappings;
    BiConsumer<? super Event, Throwable> exceptionConsumer;
    final List<Predicate<T>> filters;
    final List<BiPredicate<MergedSubscription<T>, T>> preExpiryTests;
    final List<BiPredicate<MergedSubscription<T>, T>> midExpiryTests;
    final List<BiPredicate<MergedSubscription<T>, T>> postExpiryTests;
    
    MergedSubscriptionBuilderImpl(final TypeToken<T> handledClass) {
        this.mappings = new HashMap<Class<? extends Event>, MergedHandlerMapping<T, ? extends Event>>();
        this.exceptionConsumer = MergedSubscriptionBuilderImpl.DEFAULT_EXCEPTION_CONSUMER;
        this.filters = new ArrayList<Predicate<T>>();
        this.preExpiryTests = new ArrayList<BiPredicate<MergedSubscription<T>, T>>(0);
        this.midExpiryTests = new ArrayList<BiPredicate<MergedSubscription<T>, T>>(0);
        this.postExpiryTests = new ArrayList<BiPredicate<MergedSubscription<T>, T>>(0);
        this.handledClass = handledClass;
    }
    
    @Nonnull
    @Override
    public <E extends Event> MergedSubscriptionBuilder<T> bindEvent(@Nonnull final Class<E> eventClass, @Nonnull final Function<E, T> function) {
        return this.bindEvent(eventClass, EventPriority.NORMAL, function);
    }
    
    @Nonnull
    @Override
    public <E extends Event> MergedSubscriptionBuilder<T> bindEvent(@Nonnull final Class<E> eventClass, @Nonnull final EventPriority priority, @Nonnull final Function<E, T> function) {
        Objects.requireNonNull(eventClass, "eventClass");
        Objects.requireNonNull(priority, "priority");
        Objects.requireNonNull(function, "function");
        this.mappings.put(eventClass, new MergedHandlerMapping<T, Event>(priority, (Function<Event, T>)function));
        return this;
    }
    
    @Nonnull
    @Override
    public MergedSubscriptionBuilder<T> expireIf(@Nonnull final BiPredicate<MergedSubscription<T>, T> predicate, @Nonnull final ExpiryTestStage... testPoints) {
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
    public MergedSubscriptionBuilder<T> filter(@Nonnull final Predicate<T> predicate) {
        Objects.requireNonNull(predicate, "predicate");
        this.filters.add(predicate);
        return this;
    }
    
    @Nonnull
    @Override
    public MergedSubscriptionBuilder<T> exceptionConsumer(@Nonnull final BiConsumer<Event, Throwable> exceptionConsumer) {
        Objects.requireNonNull(exceptionConsumer, "exceptionConsumer");
        this.exceptionConsumer = exceptionConsumer;
        return this;
    }
    
    @Nonnull
    @Override
    public MergedHandlerList<T> handlers() {
        if (this.mappings.isEmpty()) {
            throw new IllegalStateException("No mappings were created");
        }
        return new MergedHandlerListImpl<T>(this);
    }
}
