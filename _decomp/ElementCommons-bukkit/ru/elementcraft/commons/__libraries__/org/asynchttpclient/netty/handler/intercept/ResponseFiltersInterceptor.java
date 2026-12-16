// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.handler.intercept;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.FilterException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.ResponseFilter;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.FilterContext;
import io.netty.handler.codec.http.HttpHeaders;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseStatus;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponseFuture;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.NettyRequestSender;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;

public class ResponseFiltersInterceptor
{
    private final AsyncHttpClientConfig config;
    private final NettyRequestSender requestSender;
    
    ResponseFiltersInterceptor(final AsyncHttpClientConfig config, final NettyRequestSender requestSender) {
        this.config = config;
        this.requestSender = requestSender;
    }
    
    public boolean exitAfterProcessingFilters(final Channel channel, final NettyResponseFuture<?> future, final AsyncHandler<?> handler, final HttpResponseStatus status, final HttpHeaders responseHeaders) {
        FilterContext fc = new FilterContext.FilterContextBuilder<Object>().asyncHandler(handler).request(future.getCurrentRequest()).responseStatus(status).responseHeaders(responseHeaders).build();
        for (final ResponseFilter asyncFilter : this.config.getResponseFilters()) {
            try {
                fc = asyncFilter.filter((FilterContext<Object>)fc);
                Assertions.assertNotNull("fc", "filterContext");
            }
            catch (final FilterException fe) {
                this.requestSender.abort(channel, future, fe);
            }
        }
        future.setAsyncHandler(fc.getAsyncHandler());
        if (fc.replayRequest()) {
            this.requestSender.replayRequest(future, fc, channel);
            return true;
        }
        return false;
    }
}
