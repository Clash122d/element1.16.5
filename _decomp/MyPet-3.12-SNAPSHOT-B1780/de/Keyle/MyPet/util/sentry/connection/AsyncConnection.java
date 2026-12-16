// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.connection;

import de.Keyle.MyPet.util.sentry.environment.SentryEnvironment;
import de.Keyle.MyPet.util.sentry.SentryClient;
import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.io.IOException;
import de.Keyle.MyPet.util.sentry.util.Util;
import java.util.Map;
import de.Keyle.MyPet.api.util.logger.slf4j.MDC;
import de.Keyle.MyPet.util.sentry.event.Event;
import java.util.concurrent.Executors;
import de.Keyle.MyPet.util.sentry.util.Nullable;
import java.util.concurrent.ExecutorService;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public class AsyncConnection implements Connection
{
    private static final Logger logger;
    private static final Logger lockdownLogger;
    final ShutDownHook shutDownHook;
    private final long shutdownTimeout;
    private final Connection actualConnection;
    private final ExecutorService executorService;
    private boolean gracefulShutdown;
    private volatile boolean closed;
    
    public AsyncConnection(final Connection actualConnection, @Nullable final ExecutorService executorService, final boolean gracefulShutdown, final long shutdownTimeout) {
        this.shutDownHook = new ShutDownHook();
        this.actualConnection = actualConnection;
        if (executorService == null) {
            this.executorService = Executors.newSingleThreadExecutor();
        }
        else {
            this.executorService = executorService;
        }
        if (gracefulShutdown) {
            this.gracefulShutdown = gracefulShutdown;
            this.addShutdownHook();
        }
        this.shutdownTimeout = shutdownTimeout;
    }
    
    private void addShutdownHook() {
        Runtime.getRuntime().addShutdownHook(this.shutDownHook);
    }
    
    @Override
    public void send(final Event event) {
        if (!this.closed) {
            this.executorService.execute(new EventSubmitter(event, (Map)MDC.getCopyOfContextMap()));
        }
    }
    
    @Override
    public void addEventSendCallback(final EventSendCallback eventSendCallback) {
        this.actualConnection.addEventSendCallback(eventSendCallback);
    }
    
    @Override
    public void close() throws IOException {
        if (this.gracefulShutdown) {
            Util.safelyRemoveShutdownHook(this.shutDownHook);
            this.shutDownHook.enabled = false;
        }
        this.doClose();
    }
    
    private void doClose() throws IOException {
        AsyncConnection.logger.debug("Gracefully shutting down Sentry async threads.");
        this.closed = true;
        this.executorService.shutdown();
        try {
            if (this.shutdownTimeout == -1L) {
                final long waitBetweenLoggingMs = 5000L;
                while (!this.executorService.awaitTermination(waitBetweenLoggingMs, TimeUnit.MILLISECONDS)) {
                    AsyncConnection.logger.debug("Still waiting on async executor to terminate.");
                }
            }
            else if (!this.executorService.awaitTermination(this.shutdownTimeout, TimeUnit.MILLISECONDS)) {
                AsyncConnection.logger.warn("Graceful shutdown took too much time, forcing the shutdown.");
                final List<Runnable> tasks = this.executorService.shutdownNow();
                AsyncConnection.logger.warn("{} tasks failed to execute before shutdown.", (Object)tasks.size());
            }
            AsyncConnection.logger.debug("Shutdown finished.");
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
            AsyncConnection.logger.warn("Graceful shutdown interrupted, forcing the shutdown.");
            final List<Runnable> tasks2 = this.executorService.shutdownNow();
            AsyncConnection.logger.warn("{} tasks failed to execute before shutdown.", (Object)tasks2.size());
        }
        finally {
            this.actualConnection.close();
        }
    }
    
    static {
        logger = LoggerFactory.getLogger(AsyncConnection.class);
        lockdownLogger = LoggerFactory.getLogger(SentryClient.class.getName() + ".lockdown");
    }
    
    private final class EventSubmitter implements Runnable
    {
        private final Event event;
        private Map<String, String> mdcContext;
        
        private EventSubmitter(final Event event, final Map<String, String> mdcContext) {
            this.event = event;
            this.mdcContext = mdcContext;
        }
        
        @Override
        public void run() {
            SentryEnvironment.startManagingThread();
            final Map<String, String> previous = MDC.getCopyOfContextMap();
            Label_0027: {
                if (this.mdcContext == null) {
                    MDC.clear();
                    break Label_0027;
                }
                MDC.setContextMap(this.mdcContext);
                try {
                    AsyncConnection.this.actualConnection.send(this.event);
                }
                catch (final LockedDownException | TooManyRequestsException e) {
                    AsyncConnection.logger.debug("Dropping an Event due to lockdown: " + this.event);
                }
                catch (final RuntimeException e) {
                    AsyncConnection.logger.error("An exception occurred while sending the event to Sentry.", e);
                }
                finally {
                    if (previous == null) {
                        MDC.clear();
                    }
                    else {
                        MDC.setContextMap(previous);
                    }
                    SentryEnvironment.stopManagingThread();
                }
            }
        }
    }
    
    private final class ShutDownHook extends Thread
    {
        private volatile boolean enabled;
        
        private ShutDownHook() {
            this.enabled = true;
        }
        
        @Override
        public void run() {
            if (!this.enabled) {
                return;
            }
            SentryEnvironment.startManagingThread();
            try {
                AsyncConnection.this.doClose();
            }
            catch (final IOException | RuntimeException e) {
                AsyncConnection.logger.error("An exception occurred while closing the connection.", e);
            }
            finally {
                SentryEnvironment.stopManagingThread();
            }
        }
    }
}
