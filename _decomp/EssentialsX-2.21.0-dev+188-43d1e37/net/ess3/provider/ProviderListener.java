// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.event.Event;
import java.util.function.Consumer;
import org.bukkit.event.Listener;

public abstract class ProviderListener implements Provider, Listener
{
    protected final Consumer<Event> function;
    
    public ProviderListener(final Consumer<Event> function) {
        this.function = function;
    }
}
