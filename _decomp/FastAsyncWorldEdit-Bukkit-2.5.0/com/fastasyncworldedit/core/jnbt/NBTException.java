// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.jnbt;

public class NBTException extends RuntimeException
{
    public NBTException(final String message) {
        super(message);
    }
    
    @Override
    public Throwable fillInStackTrace() {
        return this;
    }
}
