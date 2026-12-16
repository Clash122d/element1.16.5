// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.stringified;

public final class StringifiedTagParseException extends RuntimeException
{
    private static final long serialVersionUID = -3001637514903912905L;
    private final int position;
    
    public StringifiedTagParseException(final String message, final int position) {
        super(message);
        this.position = position;
    }
    
    @Override
    public String getMessage() {
        return super.getMessage() + "(at position " + this.position + ")";
    }
    
    public int getPosition() {
        return this.position;
    }
}
