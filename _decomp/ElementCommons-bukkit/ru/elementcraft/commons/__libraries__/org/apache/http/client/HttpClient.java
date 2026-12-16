// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.HttpRequest;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpHost;
import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.apache.http.client.methods.HttpUriRequest;
import ru.elementcraft.commons.__libraries__.org.apache.http.conn.ClientConnectionManager;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpParams;

public interface HttpClient
{
    @Deprecated
    HttpParams getParams();
    
    @Deprecated
    ClientConnectionManager getConnectionManager();
    
    HttpResponse execute(final HttpUriRequest p0) throws IOException, ClientProtocolException;
    
    HttpResponse execute(final HttpUriRequest p0, final HttpContext p1) throws IOException, ClientProtocolException;
    
    HttpResponse execute(final HttpHost p0, final HttpRequest p1) throws IOException, ClientProtocolException;
    
    HttpResponse execute(final HttpHost p0, final HttpRequest p1, final HttpContext p2) throws IOException, ClientProtocolException;
    
     <T> T execute(final HttpUriRequest p0, final ResponseHandler<? extends T> p1) throws IOException, ClientProtocolException;
    
     <T> T execute(final HttpUriRequest p0, final ResponseHandler<? extends T> p1, final HttpContext p2) throws IOException, ClientProtocolException;
    
     <T> T execute(final HttpHost p0, final HttpRequest p1, final ResponseHandler<? extends T> p2) throws IOException, ClientProtocolException;
    
     <T> T execute(final HttpHost p0, final HttpRequest p1, final ResponseHandler<? extends T> p2, final HttpContext p3) throws IOException, ClientProtocolException;
}
