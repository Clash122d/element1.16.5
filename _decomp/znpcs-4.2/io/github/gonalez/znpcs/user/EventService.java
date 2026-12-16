// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.user;

import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Objects;
import java.util.ArrayList;
import io.github.gonalez.znpcs.ServersNPC;
import java.util.function.Consumer;
import java.util.List;
import org.bukkit.event.Event;

public class EventService<T extends Event>
{
    private final Class<T> eventClass;
    private final List<Consumer<T>> eventConsumers;
    
    protected EventService(final Class<T> eventClass, final List<Consumer<T>> eventConsumers) {
        this.eventClass = eventClass;
        this.eventConsumers = eventConsumers;
    }
    
    public Class<T> getEventClass() {
        return this.eventClass;
    }
    
    public List<Consumer<T>> getEventConsumers() {
        return this.eventConsumers;
    }
    
    public EventService<T> addConsumer(final Consumer<T> consumer) {
        this.getEventConsumers().add(consumer);
        return this;
    }
    
    public void runAll(final T event) {
        ServersNPC.SCHEDULER.runTask(() -> this.eventConsumers.forEach(consumer -> consumer.accept(event)));
    }
    
    public static <T extends Event> EventService<T> addService(final ZUser user, final Class<T> eventClass) {
        if (hasService(user, eventClass)) {
            throw new IllegalStateException(eventClass.getSimpleName() + " is already register for " + user.getUUID().toString());
        }
        final EventService<T> service = new EventService<T>(eventClass, new ArrayList<Consumer<T>>());
        user.getEventServices().add(service);
        user.toPlayer().closeInventory();
        return service;
    }
    
    public static <T extends Event> EventService<T> findService(final ZUser user, final Class<T> eventClass) {
        Objects.requireNonNull(EventService.class);
        final Stream<Object> filter = user.getEventServices().stream().filter(eventService -> eventService.getEventClass().isAssignableFrom(eventClass));
        final Class<EventService> obj = EventService.class;
        Objects.requireNonNull(obj);
        return filter.map((Function<? super Object, ?>)obj::cast).findFirst().orElse(null);
    }
    
    public static boolean hasService(final ZUser user, final Class<? extends Event> eventClass) {
        return user.getEventServices().stream().anyMatch(eventService -> eventService.getEventClass() == eventClass);
    }
}
