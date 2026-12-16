// 
// Decompiled by Procyon v0.6.0
// 

package buscript;

import org.bukkit.event.EventException;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;

class DefaultEventExecutor implements EventExecutor
{
    Buscript buscript;
    String scriptFile;
    
    DefaultEventExecutor(final Buscript buscript, final String scriptFile) {
        this.buscript = buscript;
        this.scriptFile = scriptFile;
    }
    
    public void execute(final Listener listener, final Event event) throws EventException {
        this.buscript.getGlobalScope().put("event", this.buscript.getGlobalScope(), event);
        this.buscript.executeScript(this.buscript.getCachedScript(this.scriptFile), event.getEventName(), null, null);
    }
}
