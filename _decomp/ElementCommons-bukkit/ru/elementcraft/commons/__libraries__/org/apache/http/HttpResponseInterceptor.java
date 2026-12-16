// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;

public interface HttpResponseInterceptor
{
    void process(final HttpResponse p0, final HttpContext p1) throws HttpException, IOException;
}
