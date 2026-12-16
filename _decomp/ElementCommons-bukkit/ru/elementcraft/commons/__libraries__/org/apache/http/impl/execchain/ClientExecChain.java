// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.execchain;

import ru.elementcraft.commons.__libraries__.org.apache.http.HttpException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.methods.CloseableHttpResponse;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.methods.HttpExecutionAware;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.protocol.HttpClientContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.methods.HttpRequestWrapper;
import ru.elementcraft.commons.__libraries__.org.apache.http.conn.routing.HttpRoute;

public interface ClientExecChain
{
    CloseableHttpResponse execute(final HttpRoute p0, final HttpRequestWrapper p1, final HttpClientContext p2, final HttpExecutionAware p3) throws IOException, HttpException;
}
