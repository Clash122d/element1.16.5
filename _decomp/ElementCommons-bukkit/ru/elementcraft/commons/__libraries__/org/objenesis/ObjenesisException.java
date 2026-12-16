// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis;

public class ObjenesisException extends RuntimeException
{
    private static final long serialVersionUID = -2677230016262426968L;
    
    public ObjenesisException(final String msg) {
        super(msg);
    }
    
    public ObjenesisException(final Throwable cause) {
        super(cause);
    }
    
    public ObjenesisException(final String msg, final Throwable cause) {
        super(msg, cause);
    }
}
