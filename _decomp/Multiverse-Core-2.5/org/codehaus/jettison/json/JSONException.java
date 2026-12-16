// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.jettison.json;

public class JSONException extends Exception
{
    private Throwable cause;
    private int line;
    private int column;
    
    public JSONException(final String message) {
        super(message);
        this.line = -1;
        this.column = -1;
    }
    
    public JSONException(final String message, final int line, final int column) {
        super(message);
        this.line = -1;
        this.column = -1;
        this.line = line;
        this.column = column;
    }
    
    public JSONException(final Throwable t) {
        super(t.getMessage(), t);
        this.line = -1;
        this.column = -1;
        this.cause = t;
    }
    
    @Override
    public Throwable getCause() {
        return this.cause;
    }
    
    public int getColumn() {
        return this.column;
    }
    
    public int getLine() {
        return this.line;
    }
}
