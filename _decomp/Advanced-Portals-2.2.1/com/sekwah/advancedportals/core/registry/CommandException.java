// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.registry;

public class CommandException
{
    private CommandErrorCode errorCode;
    private String message;
    
    public CommandException(final CommandErrorCode errorCode, final String message) {
        this.errorCode = errorCode;
        this.message = message;
    }
    
    public CommandErrorCode getErrorCode() {
        return this.errorCode;
    }
    
    public String getMessage() {
        return this.message;
    }
}
