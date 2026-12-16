// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter;

import org.slf4j.LoggerFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Semaphore;
import org.slf4j.Logger;

public class ThrottleRequestFilter implements RequestFilter
{
    private static final Logger logger;
    private final Semaphore available;
    private final int maxWait;
    
    public ThrottleRequestFilter(final int maxConnections) {
        this(maxConnections, Integer.MAX_VALUE);
    }
    
    public ThrottleRequestFilter(final int maxConnections, final int maxWait) {
        this(maxConnections, maxWait, false);
    }
    
    public ThrottleRequestFilter(final int maxConnections, final int maxWait, final boolean fair) {
        this.maxWait = maxWait;
        this.available = new Semaphore(maxConnections, fair);
    }
    
    @Override
    public <T> FilterContext<T> filter(final FilterContext<T> ctx) throws FilterException {
        try {
            if (ThrottleRequestFilter.logger.isDebugEnabled()) {
                ThrottleRequestFilter.logger.debug("Current Throttling Status {}", (Object)this.available.availablePermits());
            }
            if (!this.available.tryAcquire(this.maxWait, TimeUnit.MILLISECONDS)) {
                throw new FilterException(String.format("No slot available for processing Request %s with AsyncHandler %s", ctx.getRequest(), ctx.getAsyncHandler()));
            }
        }
        catch (final InterruptedException e) {
            throw new FilterException(String.format("Interrupted Request %s with AsyncHandler %s", ctx.getRequest(), ctx.getAsyncHandler()));
        }
        return new FilterContext.FilterContextBuilder<T>(ctx).asyncHandler(ReleasePermitOnComplete.wrap(ctx.getAsyncHandler(), this.available)).build();
    }
    
    static {
        logger = LoggerFactory.getLogger((Class)ThrottleRequestFilter.class);
    }
}
