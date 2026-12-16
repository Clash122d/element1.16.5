// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.api.event;

import java.util.Objects;
import java.util.function.Consumer;
import java.lang.ref.WeakReference;
import net.skinsrestorer.api.event.SkinsRestorerEvent;

public final class EventSubscription<E extends SkinsRestorerEvent>
{
    private final WeakReference<Object> plugin;
    private final Class<E> eventClass;
    private final WeakReference<Consumer<E>> listener;
    
    public EventSubscription(final WeakReference<Object> plugin, final Class<E> eventClass, final WeakReference<Consumer<E>> listener) {
        this.plugin = plugin;
        this.eventClass = eventClass;
        this.listener = listener;
    }
    
    public void callEvent(final Object event) {
        if (!this.eventClass.isAssignableFrom(event.getClass())) {
            return;
        }
        final Consumer<E> listener = this.listener().get();
        if (listener != null) {
            listener.accept(this.eventClass.cast(event));
        }
    }
    
    public WeakReference<Object> plugin() {
        return this.plugin;
    }
    
    public Class<E> eventClass() {
        return this.eventClass;
    }
    
    public WeakReference<Consumer<E>> listener() {
        return this.listener;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EventSubscription)) {
            return false;
        }
        final EventSubscription eventSubscription = (EventSubscription)o;
        return Objects.equals(this.plugin, eventSubscription.plugin) && Objects.equals(this.eventClass, eventSubscription.eventClass) && Objects.equals(this.listener, eventSubscription.listener);
    }
    
    @Override
    public int hashCode() {
        return ((0 * 31 + Objects.hashCode(this.plugin)) * 31 + Objects.hashCode(this.eventClass)) * 31 + Objects.hashCode(this.listener);
    }
    
    @Override
    public String toString() {
        return String.format("%s[plugin=%s, eventClass=%s, listener=%s]", this.getClass().getSimpleName(), Objects.toString(this.plugin), Objects.toString(this.eventClass), Objects.toString(this.listener));
    }
}
