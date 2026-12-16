// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.conn;

import java.io.IOException;
import java.io.InputStream;

public interface EofSensorWatcher
{
    boolean eofDetected(final InputStream p0) throws IOException;
    
    boolean streamClosed(final InputStream p0) throws IOException;
    
    boolean streamAbort(final InputStream p0) throws IOException;
}
