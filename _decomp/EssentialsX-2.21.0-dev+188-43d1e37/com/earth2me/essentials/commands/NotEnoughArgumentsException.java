// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

public class NotEnoughArgumentsException extends Exception
{
    public NotEnoughArgumentsException() {
        super("");
    }
    
    public NotEnoughArgumentsException(final String string) {
        super(string);
    }
    
    public NotEnoughArgumentsException(final Throwable ex) {
        super("", ex);
    }
}
