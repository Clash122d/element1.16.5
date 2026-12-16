// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.event.extent;

import java.net.URI;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.event.Cancellable;
import com.sk89q.worldedit.event.Event;

public class ActorSaveClipboardEvent extends Event implements Cancellable
{
    private final Actor actor;
    private final Clipboard clipboard;
    private final URI source;
    private final URI destination;
    private boolean cancelled;
    
    public ActorSaveClipboardEvent(final Actor actor, final Clipboard clipboard, final URI source, final URI destination) {
        this.actor = actor;
        this.clipboard = clipboard;
        this.source = source;
        this.destination = destination;
    }
    
    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    @Override
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public URI getSourceURI() {
        return this.source;
    }
    
    public URI getDestinationURI() {
        return this.destination;
    }
    
    public Clipboard getClipboard() {
        return this.clipboard;
    }
    
    public Actor getActor() {
        return this.actor;
    }
}
