// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.conn;

import java.util.concurrent.ExecutionException;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpClientConnection;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.apache.http.concurrent.Cancellable;

public interface ConnectionRequest extends Cancellable
{
    HttpClientConnection get(final long p0, final TimeUnit p1) throws InterruptedException, ExecutionException, ConnectionPoolTimeoutException;
}
