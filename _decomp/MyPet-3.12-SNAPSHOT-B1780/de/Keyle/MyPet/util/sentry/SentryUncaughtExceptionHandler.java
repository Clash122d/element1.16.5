// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import de.Keyle.MyPet.util.sentry.event.interfaces.ExceptionInterface;
import de.Keyle.MyPet.util.sentry.event.Event;
import de.Keyle.MyPet.util.sentry.event.EventBuilder;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public class SentryUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler
{
    private static final Logger logger;
    private Thread.UncaughtExceptionHandler defaultExceptionHandler;
    private volatile Boolean enabled;
    
    public SentryUncaughtExceptionHandler(final Thread.UncaughtExceptionHandler defaultExceptionHandler) {
        this.enabled = true;
        this.defaultExceptionHandler = defaultExceptionHandler;
    }
    
    @Override
    public void uncaughtException(final Thread thread, final Throwable thrown) {
        if (this.enabled) {
            SentryUncaughtExceptionHandler.logger.trace("Uncaught exception received.");
            final EventBuilder eventBuilder = new EventBuilder().withMessage(thrown.getMessage()).withLevel(Event.Level.FATAL).withSentryInterface(new ExceptionInterface(thrown));
            try {
                Sentry.capture(eventBuilder);
            }
            catch (final RuntimeException e) {
                SentryUncaughtExceptionHandler.logger.error("Error sending uncaught exception to Sentry.", e);
            }
        }
        if (this.defaultExceptionHandler != null) {
            this.defaultExceptionHandler.uncaughtException(thread, thrown);
        }
        else if (!(thrown instanceof ThreadDeath)) {
            System.err.print("Exception in thread \"" + thread.getName() + "\" ");
            thrown.printStackTrace(System.err);
        }
    }
    
    public static SentryUncaughtExceptionHandler setup() {
        SentryUncaughtExceptionHandler.logger.debug("Configuring uncaught exception handler.");
        final Thread.UncaughtExceptionHandler currentHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (currentHandler != null) {
            SentryUncaughtExceptionHandler.logger.debug("default UncaughtExceptionHandler class='" + currentHandler.getClass().getName() + "'");
        }
        final SentryUncaughtExceptionHandler handler = new SentryUncaughtExceptionHandler(currentHandler);
        Thread.setDefaultUncaughtExceptionHandler(handler);
        return handler;
    }
    
    public void disable() {
        this.enabled = false;
        final Thread.UncaughtExceptionHandler currentHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (currentHandler == this) {
            Thread.setDefaultUncaughtExceptionHandler(this.defaultExceptionHandler);
        }
    }
    
    public Boolean isEnabled() {
        return this.enabled;
    }
    
    static {
        logger = LoggerFactory.getLogger(SentryClientFactory.class);
    }
}
