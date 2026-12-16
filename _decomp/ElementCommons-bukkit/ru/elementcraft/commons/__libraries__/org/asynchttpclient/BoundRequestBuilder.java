// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

public class BoundRequestBuilder extends RequestBuilderBase<BoundRequestBuilder>
{
    private final AsyncHttpClient client;
    
    public BoundRequestBuilder(final AsyncHttpClient client, final String method, final boolean isDisableUrlEncoding, final boolean validateHeaders) {
        super(method, isDisableUrlEncoding, validateHeaders);
        this.client = client;
    }
    
    public BoundRequestBuilder(final AsyncHttpClient client, final String method, final boolean isDisableUrlEncoding) {
        super(method, isDisableUrlEncoding);
        this.client = client;
    }
    
    public BoundRequestBuilder(final AsyncHttpClient client, final Request prototype) {
        super(prototype);
        this.client = client;
    }
    
    public <T> ListenableFuture<T> execute(final AsyncHandler<T> handler) {
        return this.client.executeRequest(this.build(), handler);
    }
    
    public ListenableFuture<Response> execute() {
        return this.client.executeRequest(this.build(), (AsyncHandler<Response>)new AsyncCompletionHandlerBase());
    }
}
