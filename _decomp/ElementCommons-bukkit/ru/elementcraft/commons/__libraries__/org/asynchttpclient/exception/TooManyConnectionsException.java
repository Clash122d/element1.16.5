// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.exception;

import java.io.IOException;

public class TooManyConnectionsException extends IOException
{
    public TooManyConnectionsException(final int max) {
        super("Too many connections: " + max);
    }
}
