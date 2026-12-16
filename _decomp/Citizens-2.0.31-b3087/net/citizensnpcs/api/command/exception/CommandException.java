// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.command.exception;

import net.citizensnpcs.api.util.Messaging;

public class CommandException extends Exception
{
    private static final long serialVersionUID = 870638193072101739L;
    
    public CommandException() {
    }
    
    public CommandException(final String message) {
        super(Messaging.tryTranslate(message));
    }
    
    public CommandException(final String key, final Object... replacements) {
        super(Messaging.tr(key, replacements));
    }
    
    public CommandException(final Throwable t) {
        super(t);
    }
}
