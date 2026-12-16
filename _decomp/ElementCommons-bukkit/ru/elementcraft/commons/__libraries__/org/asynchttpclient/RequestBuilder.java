// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.HttpConstants;

public class RequestBuilder extends RequestBuilderBase<RequestBuilder>
{
    public RequestBuilder() {
        this(HttpConstants.Methods.GET);
    }
    
    public RequestBuilder(final String method) {
        this(method, false);
    }
    
    public RequestBuilder(final String method, final boolean disableUrlEncoding) {
        super(method, disableUrlEncoding);
    }
    
    public RequestBuilder(final String method, final boolean disableUrlEncoding, final boolean validateHeaders) {
        super(method, disableUrlEncoding, validateHeaders);
    }
    
    @Deprecated
    public RequestBuilder(final Request prototype) {
        super(prototype);
    }
    
    @Deprecated
    public RequestBuilder(final Request prototype, final boolean disableUrlEncoding, final boolean validateHeaders) {
        super(prototype, disableUrlEncoding, validateHeaders);
    }
}
