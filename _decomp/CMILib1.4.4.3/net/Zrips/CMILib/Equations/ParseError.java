// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Equations;

public class ParseError extends RuntimeException
{
    private static final long serialVersionUID = -3688639666380211029L;
    private int position;
    
    public ParseError(final String str, final int position) {
        super(str);
        this.position = position;
    }
    
    public int getPosition() {
        return this.position;
    }
    
    public ParseError(final String message) {
        super(message);
    }
    
    public ParseError(final Throwable cause) {
        super(cause);
    }
    
    public ParseError(final String message, final Throwable cause) {
        super(message, cause);
    }
}
