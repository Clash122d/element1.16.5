// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.single;

import java.lang.reflect.Method;
import org.bukkit.event.HandlerList;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import javax.annotation.Nonnull;
import me.lucko.helper.Helper;
import org.bukkit.plugin.Plugin;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.function.BiConsumer;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;
import me.lucko.helper.event.SingleSubscription;
import org.bukkit.event.Event;

class HelperEventListener<T extends Event> implements SingleSubscription<T>, EventExecutor, Listener
{
    private final Class<T> eventClass;
    private final EventPriority priority;
    private final BiConsumer<? super T, Throwable> exceptionConsumer;
    private final boolean handleSubclasses;
    private final Predicate<T>[] filters;
    private final BiPredicate<SingleSubscription<T>, T>[] preExpiryTests;
    private final BiPredicate<SingleSubscription<T>, T>[] midExpiryTests;
    private final BiPredicate<SingleSubscription<T>, T>[] postExpiryTests;
    private final BiConsumer<SingleSubscription<T>, ? super T>[] handlers;
    private final AtomicLong callCount;
    private final AtomicBoolean active;
    
    HelperEventListener(final SingleSubscriptionBuilderImpl<T> builder, final List<BiConsumer<SingleSubscription<T>, ? super T>> handlers) {
        this.callCount = new AtomicLong(0L);
        this.active = new AtomicBoolean(true);
        this.eventClass = builder.eventClass;
        this.priority = builder.priority;
        this.exceptionConsumer = builder.exceptionConsumer;
        this.handleSubclasses = builder.handleSubclasses;
        this.filters = builder.filters.toArray(new Predicate[builder.filters.size()]);
        this.preExpiryTests = builder.preExpiryTests.toArray(new BiPredicate[builder.preExpiryTests.size()]);
        this.midExpiryTests = builder.midExpiryTests.toArray(new BiPredicate[builder.midExpiryTests.size()]);
        this.postExpiryTests = builder.postExpiryTests.toArray(new BiPredicate[builder.postExpiryTests.size()]);
        this.handlers = handlers.toArray(new BiConsumer[handlers.size()]);
    }
    
    void register(final Plugin plugin) {
        Helper.plugins().registerEvent((Class)this.eventClass, (Listener)this, this.priority, (EventExecutor)this, plugin, false);
    }
    
    public void execute(final Listener listener, final Event event) {
        if (this.handleSubclasses) {
            if (!this.eventClass.isInstance(event)) {
                return;
            }
        }
        else if (event.getClass() != this.eventClass) {
            return;
        }
        if (!this.active.get()) {
            event.getHandlers().unregister(listener);
            return;
        }
        final T eventInstance = this.eventClass.cast(event);
        for (final BiPredicate<SingleSubscription<T>, T> test : this.preExpiryTests) {
            if (test.test(this, eventInstance)) {
                event.getHandlers().unregister(listener);
                this.active.set(false);
                return;
            }
        }
        try {
            for (final Predicate<T> filter : this.filters) {
                if (!filter.test(eventInstance)) {
                    return;
                }
            }
            for (final BiPredicate<SingleSubscription<T>, T> test : this.midExpiryTests) {
                if (test.test(this, eventInstance)) {
                    event.getHandlers().unregister(listener);
                    this.active.set(false);
                    return;
                }
            }
            for (final BiConsumer<SingleSubscription<T>, ? super T> handler : this.handlers) {
                handler.accept((HelperEventListener<? super T>)this, (Object)eventInstance);
            }
            this.callCount.incrementAndGet();
        }
        catch (final Throwable t) {
            this.exceptionConsumer.accept(eventInstance, t);
        }
        for (final BiPredicate<SingleSubscription<T>, T> test : this.postExpiryTests) {
            if (test.test(this, eventInstance)) {
                event.getHandlers().unregister(listener);
                this.active.set(false);
                return;
            }
        }
    }
    
    @Nonnull
    @Override
    public Class<T> getEventClass() {
        return this.eventClass;
    }
    
    public boolean isActive() {
        return this.active.get();
    }
    
    public boolean isClosed() {
        return !this.active.get();
    }
    
    public long getCallCounter() {
        return this.callCount.get();
    }
    
    public boolean unregister() {
        if (!this.active.getAndSet(false)) {
            return false;
        }
        unregisterListener(this.eventClass, (Listener)this);
        return true;
    }
    
    public Collection<Object> getFunctions() {
        final List<Object> functions = new ArrayList<Object>();
        Collections.addAll(functions, this.filters);
        Collections.addAll(functions, this.preExpiryTests);
        Collections.addAll(functions, this.midExpiryTests);
        Collections.addAll(functions, this.postExpiryTests);
        Collections.addAll(functions, this.handlers);
        return functions;
    }
    
    private static void unregisterListener(final Class<? extends Event> eventClass, final Listener listener) {
        try {
            final Method getHandlerListMethod = eventClass.getMethod("getHandlerList", (Class<?>[])new Class[0]);
            final HandlerList handlerList = (HandlerList)getHandlerListMethod.invoke(null, new Object[0]);
            handlerList.unregister(listener);
        }
        catch (final Throwable t) {}
    }
}
