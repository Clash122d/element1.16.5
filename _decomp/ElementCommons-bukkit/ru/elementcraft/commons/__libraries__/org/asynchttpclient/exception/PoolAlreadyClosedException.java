// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.exception;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.ThrowableUtil;
import java.io.IOException;

public class PoolAlreadyClosedException extends IOException
{
    public static final PoolAlreadyClosedException INSTANCE;
    
    private PoolAlreadyClosedException() {
        super("Pool is already closed");
    }
    
    static {
        INSTANCE = ThrowableUtil.unknownStackTrace(new PoolAlreadyClosedException(), PoolAlreadyClosedException.class, "INSTANCE");
    }
}
