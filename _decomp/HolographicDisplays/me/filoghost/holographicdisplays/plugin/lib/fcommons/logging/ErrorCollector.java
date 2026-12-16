// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.logging;

import java.util.ArrayList;
import java.util.List;

public abstract class ErrorCollector
{
    protected final List<ErrorLog> errors;
    
    public ErrorCollector() {
        this.errors = new ArrayList<ErrorLog>();
    }
    
    public void add(final String... messageParts) {
        this.add((Throwable)null, messageParts);
    }
    
    public void add(final Throwable cause, final String... messageParts) {
        this.errors.add(new ErrorLog(cause, messageParts));
    }
    
    public int getErrorsCount() {
        return this.errors.size();
    }
    
    public boolean hasErrors() {
        return this.errors.size() > 0;
    }
    
    public abstract void logToConsole();
}
