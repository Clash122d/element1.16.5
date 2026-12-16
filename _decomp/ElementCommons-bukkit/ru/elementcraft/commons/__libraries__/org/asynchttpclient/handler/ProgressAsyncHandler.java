// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;

public interface ProgressAsyncHandler<T> extends AsyncHandler<T>
{
    State onHeadersWritten();
    
    State onContentWritten();
    
    State onContentWriteProgress(final long p0, final long p1, final long p2);
}
