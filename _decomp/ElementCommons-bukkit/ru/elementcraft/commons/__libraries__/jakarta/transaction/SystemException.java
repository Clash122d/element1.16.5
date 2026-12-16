// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.transaction;

public class SystemException extends Exception
{
    private static final long serialVersionUID = 839699079412719325L;
    public int errorCode;
    
    public SystemException() {
    }
    
    public SystemException(final String s) {
        super(s);
    }
    
    public SystemException(final int errcode) {
        this.errorCode = errcode;
    }
}
