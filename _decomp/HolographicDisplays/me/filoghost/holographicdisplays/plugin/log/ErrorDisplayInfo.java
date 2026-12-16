// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.log;

import java.util.List;

class ErrorDisplayInfo
{
    private final List<String> messageParts;
    private final String details;
    private final Throwable exception;
    
    ErrorDisplayInfo(final List<String> messageParts, final String details, final Throwable exception) {
        this.messageParts = messageParts;
        this.details = details;
        this.exception = exception;
    }
    
    List<String> getMessageParts() {
        return this.messageParts;
    }
    
    String getDetails() {
        return this.details;
    }
    
    Throwable getException() {
        return this.exception;
    }
}
