// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler.resumable;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.FilterContext;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter.IOExceptionFilter;

public class ResumableIOExceptionFilter implements IOExceptionFilter
{
    @Override
    public <T> FilterContext<T> filter(final FilterContext<T> ctx) {
        if (ctx.getIOException() != null && ctx.getAsyncHandler() instanceof ResumableAsyncHandler) {
            final Request request = ResumableAsyncHandler.class.cast(ctx.getAsyncHandler()).adjustRequestRange(ctx.getRequest());
            return new FilterContext.FilterContextBuilder<T>(ctx).request(request).replayRequest(true).build();
        }
        return ctx;
    }
}
