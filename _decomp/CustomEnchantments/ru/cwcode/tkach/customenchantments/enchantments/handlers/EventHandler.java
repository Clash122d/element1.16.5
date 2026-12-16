// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import lombok.Generated;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Event;

public abstract class EventHandler<E extends Event>
{
    private final Class<E> eventClass;
    private final EventPriority priority;
    private Set<String> handledScopes;
    
    public EventHandler(final Class<E> eventClass, final EventPriority priority) {
        this.handledScopes = null;
        this.eventClass = eventClass;
        this.priority = priority;
    }
    
    public EventHandler(final Class<E> eventClass) {
        this.handledScopes = null;
        this.eventClass = eventClass;
        this.priority = EventPriority.NORMAL;
    }
    
    public void filterScope(final String scope) {
        if (this.handledScopes == null) {
            this.handledScopes = new HashSet<String>();
        }
        this.handledScopes.add(scope);
    }
    
    public boolean isHandling(final String scope) {
        return this.handledScopes == null || this.handledScopes.contains(scope);
    }
    
    public abstract void handleEvent(final E event, final int level, final ItemStack item, final String itemScope, final ItemExtractor.Result items);
    
    @Generated
    public Class<E> getEventClass() {
        return this.eventClass;
    }
    
    @Generated
    public EventPriority getPriority() {
        return this.priority;
    }
    
    @Generated
    public Set<String> getHandledScopes() {
        return this.handledScopes;
    }
}
