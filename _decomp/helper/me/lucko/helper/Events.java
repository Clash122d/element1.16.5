// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper;

import com.google.common.reflect.TypeToken;
import me.lucko.helper.event.functional.merged.MergedSubscriptionBuilder;
import org.bukkit.event.EventPriority;
import me.lucko.helper.event.functional.single.SingleSubscriptionBuilder;
import org.bukkit.event.Event;
import javax.annotation.Nonnull;

public final class Events
{
    @Nonnull
    public static <T extends Event> SingleSubscriptionBuilder<T> subscribe(@Nonnull final Class<T> eventClass) {
        return SingleSubscriptionBuilder.newBuilder(eventClass);
    }
    
    @Nonnull
    public static <T extends Event> SingleSubscriptionBuilder<T> subscribe(@Nonnull final Class<T> eventClass, @Nonnull final EventPriority priority) {
        return SingleSubscriptionBuilder.newBuilder(eventClass, priority);
    }
    
    @Nonnull
    public static <T> MergedSubscriptionBuilder<T> merge(@Nonnull final Class<T> handledClass) {
        return MergedSubscriptionBuilder.newBuilder(handledClass);
    }
    
    @Nonnull
    public static <T> MergedSubscriptionBuilder<T> merge(@Nonnull final TypeToken<T> type) {
        return MergedSubscriptionBuilder.newBuilder(type);
    }
    
    @Nonnull
    @SafeVarargs
    public static <S extends Event> MergedSubscriptionBuilder<S> merge(@Nonnull final Class<S> superClass, @Nonnull final Class<? extends S>... eventClasses) {
        return MergedSubscriptionBuilder.newBuilder(superClass, eventClasses);
    }
    
    @Nonnull
    @SafeVarargs
    public static <S extends Event> MergedSubscriptionBuilder<S> merge(@Nonnull final Class<S> superClass, @Nonnull final EventPriority priority, @Nonnull final Class<? extends S>... eventClasses) {
        return MergedSubscriptionBuilder.newBuilder(superClass, priority, eventClasses);
    }
    
    public static void call(@Nonnull final Event event) {
        Helper.plugins().callEvent(event);
    }
    
    public static void callAsync(@Nonnull final Event event) {
        Schedulers.async().run(() -> call(event));
    }
    
    public static void callSync(@Nonnull final Event event) {
        Schedulers.sync().run(() -> call(event));
    }
    
    @Nonnull
    public static <T extends Event> T callAndReturn(@Nonnull final T event) {
        Helper.plugins().callEvent((Event)event);
        return event;
    }
    
    @Nonnull
    public static <T extends Event> T callAsyncAndJoin(@Nonnull final T event) {
        return Schedulers.async().supply(() -> callAndReturn(event)).join();
    }
    
    @Nonnull
    public static <T extends Event> T callSyncAndJoin(@Nonnull final T event) {
        return Schedulers.sync().supply(() -> callAndReturn(event)).join();
    }
    
    private Events() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
