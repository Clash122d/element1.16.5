// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.logging;

import com.google.common.collect.ImmutableList;

public class ErrorLog
{
    private final ImmutableList<String> message;
    private final Throwable cause;
    
    protected ErrorLog(final Throwable cause, final String[] message) {
        this.message = (ImmutableList<String>)ImmutableList.copyOf((Object[])message);
        this.cause = cause;
    }
    
    public ImmutableList<String> getMessage() {
        return this.message;
    }
    
    public Throwable getCause() {
        return this.cause;
    }
}
