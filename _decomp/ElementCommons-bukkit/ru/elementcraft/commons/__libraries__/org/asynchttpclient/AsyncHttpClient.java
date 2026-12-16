// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import java.util.function.Predicate;
import java.io.Closeable;

public interface AsyncHttpClient extends Closeable
{
    boolean isClosed();
    
    AsyncHttpClient setSignatureCalculator(final SignatureCalculator p0);
    
    BoundRequestBuilder prepare(final String p0, final String p1);
    
    BoundRequestBuilder prepareGet(final String p0);
    
    BoundRequestBuilder prepareConnect(final String p0);
    
    BoundRequestBuilder prepareOptions(final String p0);
    
    BoundRequestBuilder prepareHead(final String p0);
    
    BoundRequestBuilder preparePost(final String p0);
    
    BoundRequestBuilder preparePut(final String p0);
    
    BoundRequestBuilder prepareDelete(final String p0);
    
    BoundRequestBuilder preparePatch(final String p0);
    
    BoundRequestBuilder prepareTrace(final String p0);
    
    BoundRequestBuilder prepareRequest(final Request p0);
    
    BoundRequestBuilder prepareRequest(final RequestBuilder p0);
    
     <T> ListenableFuture<T> executeRequest(final Request p0, final AsyncHandler<T> p1);
    
     <T> ListenableFuture<T> executeRequest(final RequestBuilder p0, final AsyncHandler<T> p1);
    
    ListenableFuture<Response> executeRequest(final Request p0);
    
    ListenableFuture<Response> executeRequest(final RequestBuilder p0);
    
    ClientStats getClientStats();
    
    void flushChannelPoolPartitions(final Predicate<Object> p0);
    
    AsyncHttpClientConfig getConfig();
}
