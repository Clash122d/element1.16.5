// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.util;

import org.bukkit.plugin.RegisteredListener;
import com.google.common.collect.Lists;
import javax.annotation.Nullable;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Event;
import java.util.List;

public class HandlerTracer
{
    private final List<Handler> handlers;
    
    public HandlerTracer(final Event event) {
        this.handlers = getHandlers(event);
    }
    
    @Nullable
    public Plugin detectPlugin(final StackTraceElement[] elements) {
        for (int i = elements.length - 1; i >= 0; --i) {
            final StackTraceElement element = elements[i];
            for (final Handler handler : this.handlers) {
                if (element.getClassName().equals(handler.className)) {
                    return handler.plugin;
                }
            }
        }
        return null;
    }
    
    private static List<Handler> getHandlers(final Event event) {
        final List<Handler> handlers = Lists.newArrayList();
        for (final RegisteredListener listener : event.getHandlers().getRegisteredListeners()) {
            handlers.add(new Handler(listener.getListener().getClass().getName(), listener.getPlugin()));
        }
        return handlers;
    }
    
    private static class Handler
    {
        private final String className;
        private final Plugin plugin;
        
        private Handler(final String className, final Plugin plugin) {
            this.className = className;
            this.plugin = plugin;
        }
    }
}
