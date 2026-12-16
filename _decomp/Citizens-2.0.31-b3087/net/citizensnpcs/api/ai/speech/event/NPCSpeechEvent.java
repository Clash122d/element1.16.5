// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.speech.event;

import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.event.HandlerList;
import net.citizensnpcs.api.ai.speech.SpeechContext;
import org.bukkit.event.Cancellable;
import net.citizensnpcs.api.event.NPCEvent;

public class NPCSpeechEvent extends NPCEvent implements Cancellable
{
    private boolean cancelled;
    private final SpeechContext context;
    private static final HandlerList handlers;
    
    public NPCSpeechEvent(final SpeechContext context) {
        super(CitizensAPI.getNPCRegistry().getNPC(context.getTalker().getEntity()));
        this.cancelled = false;
        this.context = context;
    }
    
    public SpeechContext getContext() {
        return this.context;
    }
    
    public HandlerList getHandlers() {
        return NPCSpeechEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public static HandlerList getHandlerList() {
        return NPCSpeechEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
