// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler.resumable;

import java.io.IOException;
import java.nio.ByteBuffer;

public interface ResumableListener
{
    void onBytesReceived(final ByteBuffer p0) throws IOException;
    
    void onAllBytesReceived();
    
    long length();
}
