// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import java.io.IOException;

public interface HttpRequestRetryHandler
{
    boolean retryRequest(final IOException p0, final int p1, final HttpContext p2);
}
