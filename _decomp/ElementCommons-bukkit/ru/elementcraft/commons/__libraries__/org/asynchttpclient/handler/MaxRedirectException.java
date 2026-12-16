// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler;

public class MaxRedirectException extends Exception
{
    private static final long serialVersionUID = 1L;
    
    public MaxRedirectException(final String msg) {
        super(msg, null, true, false);
    }
}
