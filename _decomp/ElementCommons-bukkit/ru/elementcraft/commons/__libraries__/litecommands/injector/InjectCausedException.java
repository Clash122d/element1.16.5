// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.injector;

import org.jetbrains.annotations.NotNull;

public class InjectCausedException extends InjectException
{
    private final Throwable cause;
    
    public InjectCausedException(final Throwable cause) {
        this.cause = cause;
    }
    
    public InjectCausedException(final String message, final Throwable cause) {
        super(message);
        this.cause = cause;
    }
    
    @NotNull
    @Override
    public synchronized Throwable getCause() {
        return this.cause;
    }
}
