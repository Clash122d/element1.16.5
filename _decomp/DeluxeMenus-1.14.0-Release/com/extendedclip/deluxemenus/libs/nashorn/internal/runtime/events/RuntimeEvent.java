// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.events;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.options.Options;
import java.util.logging.Level;

public class RuntimeEvent<T>
{
    public static final int RUNTIME_EVENT_QUEUE_SIZE;
    private final Level level;
    private final T value;
    
    public RuntimeEvent(final Level level, final T object) {
        this.level = level;
        this.value = object;
    }
    
    public final T getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return "[" + this.level + "] " + ((this.value == null) ? "null" : this.getValueClass().getSimpleName()) + " value=" + this.value;
    }
    
    public final Class<?> getValueClass() {
        return this.value.getClass();
    }
    
    static {
        RUNTIME_EVENT_QUEUE_SIZE = Options.getIntProperty("nashorn.runtime.event.queue.size", 1024);
    }
}
