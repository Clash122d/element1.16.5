// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.speech.event;

import org.bukkit.event.HandlerList;
import net.citizensnpcs.api.ai.speech.Talkable;
import net.citizensnpcs.api.ai.speech.SpeechContext;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class SpeechEvent extends Event implements Cancellable
{
    private boolean cancelled;
    SpeechContext context;
    String message;
    Talkable target;
    private static final HandlerList handlers;
    
    public SpeechEvent(final Talkable target, final SpeechContext context, final String message) {
        this.cancelled = false;
        this.target = target;
        this.context = context;
        this.message = message;
    }
    
    public SpeechContext getContext() {
        return this.context;
    }
    
    public HandlerList getHandlers() {
        return SpeechEvent.handlers;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public void setMessage(final String formattedMessage) {
        this.message = formattedMessage;
    }
    
    public static HandlerList getHandlerList() {
        return SpeechEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
