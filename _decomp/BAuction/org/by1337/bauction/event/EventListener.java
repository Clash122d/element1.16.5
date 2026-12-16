// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.event;

import org.by1337.blib.command.CommandException;
import java.util.Iterator;
import org.by1337.blib.command.Command;
import java.util.List;

public class EventListener
{
    private final EventType eventType;
    private final List<String> commands;
    private final Command<Event> command;
    
    public EventListener(final EventType eventType, final List<String> commands, final Command<Event> command) {
        this.eventType = eventType;
        this.commands = commands;
        this.command = command;
    }
    
    void onEvent(final Event event) throws CommandException {
        if (event.getType() != this.eventType) {
            return;
        }
        for (final String s : this.commands) {
            this.command.process((Object)event, s.split(" "));
        }
    }
}
