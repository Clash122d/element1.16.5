// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event;

import org.bukkit.event.Event;

public interface Handleable
{
    Event.Result getResult();
    
    void setResult(final Event.Result p0);
}
