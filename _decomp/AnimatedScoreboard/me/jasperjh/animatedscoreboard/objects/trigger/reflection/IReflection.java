// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects.trigger.reflection;

import org.bukkit.event.Event;

public interface IReflection
{
    void load(final Class<?> p0, final String p1);
    
    Object get(final Event p0);
    
    Object getWithArguments(final Event p0, final Object... p1);
}
