// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import org.slf4j.LoggerFactory;
import io.netty.handler.codec.http.HttpHeaders;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler.ProgressAsyncHandler;

public abstract class AsyncCompletionHandler<T> implements ProgressAsyncHandler<T>
{
    private static final Logger LOGGER;
    private final Response.ResponseBuilder builder;
    
    public AsyncCompletionHandler() {
        this.builder = new Response.ResponseBuilder();
    }
    
    @Override
    public AsyncHandler.State onStatusReceived(final HttpResponseStatus status) throws Exception {
        this.builder.reset();
        this.builder.accumulate(status);
        return AsyncHandler.State.CONTINUE;
    }
    
    @Override
    public AsyncHandler.State onHeadersReceived(final HttpHeaders headers) throws Exception {
        this.builder.accumulate(headers);
        return AsyncHandler.State.CONTINUE;
    }
    
    @Override
    public AsyncHandler.State onBodyPartReceived(final HttpResponseBodyPart content) throws Exception {
        this.builder.accumulate(content);
        return AsyncHandler.State.CONTINUE;
    }
    
    @Override
    public AsyncHandler.State onTrailingHeadersReceived(final HttpHeaders headers) throws Exception {
        this.builder.accumulate(headers);
        return AsyncHandler.State.CONTINUE;
    }
    
    @Override
    public final T onCompleted() throws Exception {
        return this.onCompleted(this.builder.build());
    }
    
    @Override
    public void onThrowable(final Throwable t) {
        AsyncCompletionHandler.LOGGER.debug(t.getMessage(), t);
    }
    
    public abstract T onCompleted(final Response p0) throws Exception;
    
    @Override
    public AsyncHandler.State onHeadersWritten() {
        return AsyncHandler.State.CONTINUE;
    }
    
    @Override
    public AsyncHandler.State onContentWritten() {
        return AsyncHandler.State.CONTINUE;
    }
    
    @Override
    public AsyncHandler.State onContentWriteProgress(final long amount, final long current, final long total) {
        return AsyncHandler.State.CONTINUE;
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)AsyncCompletionHandler.class);
    }
}
