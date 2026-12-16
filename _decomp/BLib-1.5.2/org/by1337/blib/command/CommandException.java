// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command;

import org.by1337.blib.text.MessageFormatter;

public class CommandException extends Exception
{
    public CommandException(final String message) {
        super(message);
    }
    
    public CommandException(final String message, final Object... objects) {
        super(MessageFormatter.apply(message, objects));
    }
    
    public CommandException() {
    }
}
