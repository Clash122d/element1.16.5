// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event;

import org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Event;

public abstract class SourcedEvent extends Event
{
    private final CommandSender source;
    
    protected SourcedEvent(@Nullable final CommandSender source) {
        this.source = source;
    }
    
    @Nullable
    public CommandSender getSource() {
        return this.source;
    }
    
    public boolean hasSource() {
        return this.getSource() != null;
    }
}
