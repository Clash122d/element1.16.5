// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.command.exception;

public class WrappedCommandException extends CommandException
{
    private static final long serialVersionUID = -4075721444847778918L;
    
    public WrappedCommandException(final Throwable t) {
        super(t);
    }
}
