// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.merged;

import java.util.function.Function;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Event;

class MergedHandlerMapping<T, E extends Event>
{
    private final EventPriority priority;
    private final Function<Object, T> function;
    
    MergedHandlerMapping(final EventPriority priority, final Function<E, T> function) {
        this.priority = priority;
        this.function = (Function<Object, T>)(o -> function.apply(o));
    }
    
    public Function<Object, T> getFunction() {
        return this.function;
    }
    
    public EventPriority getPriority() {
        return this.priority;
    }
}
