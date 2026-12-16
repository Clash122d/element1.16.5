// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.event.platform;

import com.google.common.base.Preconditions;
import java.util.Collections;
import com.sk89q.worldedit.internal.util.Substring;
import java.util.List;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.event.Event;

public class CommandSuggestionEvent extends Event
{
    private final Actor actor;
    private final String arguments;
    private List<Substring> suggestions;
    
    public CommandSuggestionEvent(final Actor actor, final String arguments) {
        this.suggestions = Collections.emptyList();
        Preconditions.checkNotNull((Object)actor);
        Preconditions.checkNotNull((Object)arguments);
        this.actor = actor;
        this.arguments = arguments;
    }
    
    public Actor getActor() {
        return this.actor;
    }
    
    public String getArguments() {
        return this.arguments;
    }
    
    public List<Substring> getSuggestions() {
        return this.suggestions;
    }
    
    public void setSuggestions(final List<Substring> suggestions) {
        Preconditions.checkNotNull((Object)suggestions);
        this.suggestions = suggestions;
    }
}
