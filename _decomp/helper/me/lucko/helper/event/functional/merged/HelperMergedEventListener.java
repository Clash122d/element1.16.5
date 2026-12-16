// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.merged;

import org.bukkit.plugin.IllegalPluginAccessException;
import java.lang.reflect.Method;
import org.bukkit.event.HandlerList;
import java.util.Set;
import javax.annotation.Nonnull;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Function;
import java.util.Iterator;
import me.lucko.helper.Helper;
import org.bukkit.event.EventPriority;
import java.util.IdentityHashMap;
import org.bukkit.plugin.Plugin;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.function.BiConsumer;
import org.bukkit.event.Event;
import java.util.Map;
import com.google.common.reflect.TypeToken;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;
import me.lucko.helper.event.MergedSubscription;

class HelperMergedEventListener<T> implements MergedSubscription<T>, EventExecutor, Listener
{
    private final TypeToken<T> handledClass;
    private final Map<Class<? extends Event>, MergedHandlerMapping<T, ? extends Event>> mappings;
    private final BiConsumer<? super Event, Throwable> exceptionConsumer;
    private final Predicate<T>[] filters;
    private final BiPredicate<MergedSubscription<T>, T>[] preExpiryTests;
    private final BiPredicate<MergedSubscription<T>, T>[] midExpiryTests;
    private final BiPredicate<MergedSubscription<T>, T>[] postExpiryTests;
    private final BiConsumer<MergedSubscription<T>, ? super T>[] handlers;
    private final AtomicLong callCount;
    private final AtomicBoolean active;
    
    HelperMergedEventListener(final MergedSubscriptionBuilderImpl<T> builder, final List<BiConsumer<MergedSubscription<T>, ? super T>> handlers) {
        this.callCount = new AtomicLong(0L);
        this.active = new AtomicBoolean(true);
        this.handledClass = builder.handledClass;
        this.mappings = (Map<Class<? extends Event>, MergedHandlerMapping<T, ? extends Event>>)ImmutableMap.copyOf((Map)builder.mappings);
        this.exceptionConsumer = builder.exceptionConsumer;
        this.filters = builder.filters.toArray(new Predicate[builder.filters.size()]);
        this.preExpiryTests = builder.preExpiryTests.toArray(new BiPredicate[builder.preExpiryTests.size()]);
        this.midExpiryTests = builder.midExpiryTests.toArray(new BiPredicate[builder.midExpiryTests.size()]);
        this.postExpiryTests = builder.postExpiryTests.toArray(new BiPredicate[builder.postExpiryTests.size()]);
        this.handlers = handlers.toArray(new BiConsumer[handlers.size()]);
    }
    
    void register(final Plugin plugin) {
        final Map<Class<?>, EventPriority> registered = new IdentityHashMap<Class<?>, EventPriority>();
        for (final Map.Entry<Class<? extends Event>, MergedHandlerMapping<T, ? extends Event>> ent : this.mappings.entrySet()) {
            final Class<? extends Event> type = ent.getKey();
            final Class<? extends Event> registrationType = getRegistrationClass(type);
            final EventPriority existing = registered.put(registrationType, ent.getValue().getPriority());
            if (existing != null) {
                if (existing != ent.getValue().getPriority()) {
                    throw new RuntimeException("Unable to register the same event with different priorities: " + type + " --> " + registrationType);
                }
                continue;
            }
            else {
                Helper.plugins().registerEvent((Class)registrationType, (Listener)this, ent.getValue().getPriority(), (EventExecutor)this, plugin, false);
            }
        }
    }
    
    public void execute(final Listener listener, final Event event) {
        final MergedHandlerMapping<T, ? extends Event> mapping = this.mappings.get(event.getClass());
        if (mapping == null) {
            return;
        }
        final Function<Object, T> function = mapping.getFunction();
        if (!this.active.get()) {
            event.getHandlers().unregister(listener);
            return;
        }
        final T handledInstance = function.apply(event);
        for (final BiPredicate<MergedSubscription<T>, T> test : this.preExpiryTests) {
            if (test.test(this, handledInstance)) {
                event.getHandlers().unregister(listener);
                this.active.set(false);
                return;
            }
        }
        try {
            for (final Predicate<T> filter : this.filters) {
                if (!filter.test(handledInstance)) {
                    return;
                }
            }
            for (final BiPredicate<MergedSubscription<T>, T> test : this.midExpiryTests) {
                if (test.test(this, handledInstance)) {
                    event.getHandlers().unregister(listener);
                    this.active.set(false);
                    return;
                }
            }
            for (final BiConsumer<MergedSubscription<T>, ? super T> handler : this.handlers) {
                handler.accept((HelperMergedEventListener<? super T>)this, (Object)handledInstance);
            }
            this.callCount.incrementAndGet();
        }
        catch (final Throwable t) {
            this.exceptionConsumer.accept(event, t);
        }
        for (final BiPredicate<MergedSubscription<T>, T> test : this.postExpiryTests) {
            if (test.test(this, handledInstance)) {
                event.getHandlers().unregister(listener);
                this.active.set(false);
                return;
            }
        }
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
        for (final Class<? extends Event> clazz : this.mappings.keySet()) {
            unregisterListener(clazz, (Listener)this);
        }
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
    
    @Nonnull
    @Override
    public Class<? super T> getHandledClass() {
        return this.handledClass.getRawType();
    }
    
    @Nonnull
    @Override
    public Set<Class<? extends Event>> getEventClasses() {
        return this.mappings.keySet();
    }
    
    private static void unregisterListener(final Class<? extends Event> eventClass, final Listener listener) {
        try {
            final Method getHandlerListMethod = eventClass.getMethod("getHandlerList", (Class<?>[])new Class[0]);
            final HandlerList handlerList = (HandlerList)getHandlerListMethod.invoke(null, new Object[0]);
            handlerList.unregister(listener);
        }
        catch (final Throwable t) {}
    }
    
    private static Class<? extends Event> getRegistrationClass(final Class<? extends Event> clazz) {
        try {
            clazz.getDeclaredMethod("getHandlerList", (Class<?>[])new Class[0]);
            return clazz;
        }
        catch (final NoSuchMethodException var2) {
            if (clazz.getSuperclass() != null && !clazz.getSuperclass().equals(Event.class) && Event.class.isAssignableFrom(clazz.getSuperclass())) {
                return getRegistrationClass(clazz.getSuperclass().asSubclass(Event.class));
            }
            throw new IllegalPluginAccessException("Unable to find handler list for event " + clazz.getName() + ".");
        }
    }
}
