// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import java.util.concurrent.atomic.AtomicBoolean;

public class AsyncHttpClientState
{
    private final AtomicBoolean closed;
    
    AsyncHttpClientState(final AtomicBoolean closed) {
        this.closed = closed;
    }
    
    public boolean isClosed() {
        return this.closed.get();
    }
}
