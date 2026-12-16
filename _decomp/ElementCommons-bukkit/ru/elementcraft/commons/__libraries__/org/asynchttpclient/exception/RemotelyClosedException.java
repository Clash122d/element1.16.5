// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.exception;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.ThrowableUtil;
import java.io.IOException;

public final class RemotelyClosedException extends IOException
{
    public static final RemotelyClosedException INSTANCE;
    
    private RemotelyClosedException() {
        super("Remotely closed");
    }
    
    static {
        INSTANCE = ThrowableUtil.unknownStackTrace(new RemotelyClosedException(), RemotelyClosedException.class, "INSTANCE");
    }
}
