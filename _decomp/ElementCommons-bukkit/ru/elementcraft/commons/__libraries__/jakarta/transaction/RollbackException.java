// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.transaction;

public class RollbackException extends Exception
{
    private static final long serialVersionUID = 4151607774785285395L;
    
    public RollbackException() {
    }
    
    public RollbackException(final String msg) {
        super(msg);
    }
}
