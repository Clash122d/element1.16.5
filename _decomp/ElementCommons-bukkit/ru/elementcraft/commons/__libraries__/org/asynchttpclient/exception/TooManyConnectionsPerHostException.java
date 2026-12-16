// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.exception;

import java.io.IOException;

public class TooManyConnectionsPerHostException extends IOException
{
    public TooManyConnectionsPerHostException(final int max) {
        super("Too many connections: " + max);
    }
}
