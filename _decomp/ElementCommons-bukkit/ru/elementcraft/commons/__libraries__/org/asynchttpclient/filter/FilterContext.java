// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter;

import java.io.IOException;
import io.netty.handler.codec.http.HttpHeaders;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseStatus;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;

public class FilterContext<T>
{
    private final FilterContextBuilder<T> b;
    
    private FilterContext(final FilterContextBuilder<T> b) {
        this.b = b;
    }
    
    public AsyncHandler<T> getAsyncHandler() {
        return (AsyncHandler<T>)((FilterContextBuilder<Object>)this.b).asyncHandler;
    }
    
    public Request getRequest() {
        return ((FilterContextBuilder<Object>)this.b).request;
    }
    
    public HttpResponseStatus getResponseStatus() {
        return ((FilterContextBuilder<Object>)this.b).responseStatus;
    }
    
    public HttpHeaders getResponseHeaders() {
        return ((FilterContextBuilder<Object>)this.b).headers;
    }
    
    public boolean replayRequest() {
        return ((FilterContextBuilder<Object>)this.b).replayRequest;
    }
    
    public IOException getIOException() {
        return ((FilterContextBuilder<Object>)this.b).ioException;
    }
    
    public static class FilterContextBuilder<T>
    {
        private AsyncHandler<T> asyncHandler;
        private Request request;
        private HttpResponseStatus responseStatus;
        private boolean replayRequest;
        private IOException ioException;
        private HttpHeaders headers;
        
        public FilterContextBuilder() {
            this.asyncHandler = null;
            this.request = null;
            this.responseStatus = null;
            this.replayRequest = false;
            this.ioException = null;
        }
        
        public FilterContextBuilder(final FilterContext<T> clone) {
            this.asyncHandler = null;
            this.request = null;
            this.responseStatus = null;
            this.replayRequest = false;
            this.ioException = null;
            this.asyncHandler = clone.getAsyncHandler();
            this.request = clone.getRequest();
            this.responseStatus = clone.getResponseStatus();
            this.replayRequest = clone.replayRequest();
            this.ioException = clone.getIOException();
        }
        
        public AsyncHandler<T> getAsyncHandler() {
            return this.asyncHandler;
        }
        
        public FilterContextBuilder<T> asyncHandler(final AsyncHandler<T> asyncHandler) {
            this.asyncHandler = asyncHandler;
            return this;
        }
        
        public Request getRequest() {
            return this.request;
        }
        
        public FilterContextBuilder<T> request(final Request request) {
            this.request = request;
            return this;
        }
        
        public FilterContextBuilder<T> responseStatus(final HttpResponseStatus responseStatus) {
            this.responseStatus = responseStatus;
            return this;
        }
        
        public FilterContextBuilder<T> responseHeaders(final HttpHeaders headers) {
            this.headers = headers;
            return this;
        }
        
        public FilterContextBuilder<T> replayRequest(final boolean replayRequest) {
            this.replayRequest = replayRequest;
            return this;
        }
        
        public FilterContextBuilder<T> ioException(final IOException ioException) {
            this.ioException = ioException;
            return this;
        }
        
        public FilterContext<T> build() {
            return new FilterContext<T>(this, null);
        }
    }
}
