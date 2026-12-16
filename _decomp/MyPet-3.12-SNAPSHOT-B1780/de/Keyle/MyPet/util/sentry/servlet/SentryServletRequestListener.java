// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.servlet;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import javax.servlet.ServletRequest;
import de.Keyle.MyPet.util.sentry.SentryClient;
import de.Keyle.MyPet.util.sentry.Sentry;
import javax.servlet.ServletRequestEvent;
import javax.servlet.http.HttpServletRequest;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;
import javax.servlet.ServletRequestListener;

public class SentryServletRequestListener implements ServletRequestListener
{
    private static final Logger logger;
    private static final ThreadLocal<HttpServletRequest> THREAD_REQUEST;
    
    public static HttpServletRequest getServletRequest() {
        return SentryServletRequestListener.THREAD_REQUEST.get();
    }
    
    public void requestDestroyed(final ServletRequestEvent servletRequestEvent) {
        SentryServletRequestListener.THREAD_REQUEST.remove();
        try {
            final SentryClient sentryClient = Sentry.getStoredClient();
            if (sentryClient != null) {
                sentryClient.clearContext();
            }
        }
        catch (final RuntimeException e) {
            SentryServletRequestListener.logger.error("Error clearing Context state.", e);
        }
    }
    
    public void requestInitialized(final ServletRequestEvent servletRequestEvent) {
        final ServletRequest servletRequest = servletRequestEvent.getServletRequest();
        if (servletRequest instanceof HttpServletRequest) {
            SentryServletRequestListener.THREAD_REQUEST.set((HttpServletRequest)servletRequest);
        }
    }
    
    static void reset() {
        SentryServletRequestListener.THREAD_REQUEST.remove();
    }
    
    static {
        logger = LoggerFactory.getLogger(SentryServletRequestListener.class);
        THREAD_REQUEST = new ThreadLocal<HttpServletRequest>();
    }
}
