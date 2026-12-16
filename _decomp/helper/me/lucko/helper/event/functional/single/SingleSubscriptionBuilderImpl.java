// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.single;

import me.lucko.helper.event.functional.SubscriptionBuilder;
import java.util.Objects;
import me.lucko.helper.event.functional.ExpiryTestStage;
import javax.annotation.Nonnull;
import java.util.ArrayList;
import me.lucko.helper.event.SingleSubscription;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.List;
import java.util.function.BiConsumer;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Event;

class SingleSubscriptionBuilderImpl<T extends Event> implements SingleSubscriptionBuilder<T>
{
    final Class<T> eventClass;
    final EventPriority priority;
    BiConsumer<? super T, Throwable> exceptionConsumer;
    boolean handleSubclasses;
    final List<Predicate<T>> filters;
    final List<BiPredicate<SingleSubscription<T>, T>> preExpiryTests;
    final List<BiPredicate<SingleSubscription<T>, T>> midExpiryTests;
    final List<BiPredicate<SingleSubscription<T>, T>> postExpiryTests;
    
    SingleSubscriptionBuilderImpl(final Class<T> eventClass, final EventPriority priority) {
        this.exceptionConsumer = SingleSubscriptionBuilderImpl.DEFAULT_EXCEPTION_CONSUMER;
        this.handleSubclasses = false;
        this.filters = new ArrayList<Predicate<T>>(3);
        this.preExpiryTests = new ArrayList<BiPredicate<SingleSubscription<T>, T>>(0);
        this.midExpiryTests = new ArrayList<BiPredicate<SingleSubscription<T>, T>>(0);
        this.postExpiryTests = new ArrayList<BiPredicate<SingleSubscription<T>, T>>(0);
        this.eventClass = eventClass;
        this.priority = priority;
    }
    
    @Nonnull
    @Override
    public SingleSubscriptionBuilder<T> expireIf(@Nonnull final BiPredicate<SingleSubscription<T>, T> predicate, @Nonnull final ExpiryTestStage... testPoints) {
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
    public SingleSubscriptionBuilder<T> filter(@Nonnull final Predicate<T> predicate) {
        Objects.requireNonNull(predicate, "predicate");
        this.filters.add(predicate);
        return this;
    }
    
    @Nonnull
    @Override
    public SingleSubscriptionBuilder<T> exceptionConsumer(@Nonnull final BiConsumer<? super T, Throwable> exceptionConsumer) {
        Objects.requireNonNull(exceptionConsumer, "exceptionConsumer");
        this.exceptionConsumer = exceptionConsumer;
        return this;
    }
    
    @Nonnull
    @Override
    public SingleSubscriptionBuilder<T> handleSubclasses() {
        this.handleSubclasses = true;
        return this;
    }
    
    @Nonnull
    @Override
    public SingleHandlerList<T> handlers() {
        return new SingleHandlerListImpl<T>(this);
    }
}
