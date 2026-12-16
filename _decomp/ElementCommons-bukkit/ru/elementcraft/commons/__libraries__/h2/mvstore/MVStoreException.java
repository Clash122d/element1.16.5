// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

public class MVStoreException extends RuntimeException
{
    private static final long serialVersionUID = 2847042930249663807L;
    private final int errorCode;
    
    public MVStoreException(final int errorCode, final String message) {
        super(message);
        this.errorCode = errorCode;
    }
    
    public int getErrorCode() {
        return this.errorCode;
    }
}
