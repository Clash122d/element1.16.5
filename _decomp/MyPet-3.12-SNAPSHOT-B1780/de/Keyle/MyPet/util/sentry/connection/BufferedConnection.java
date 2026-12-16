// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.connection;

import java.util.Iterator;
import de.Keyle.MyPet.util.sentry.environment.SentryEnvironment;
import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import java.io.IOException;
import java.util.List;
import de.Keyle.MyPet.util.sentry.util.Util;
import java.io.NotSerializableException;
import de.Keyle.MyPet.util.sentry.event.Event;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import de.Keyle.MyPet.util.sentry.buffer.Buffer;
import java.util.concurrent.ScheduledExecutorService;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public class BufferedConnection implements Connection
{
    private static final Logger logger;
    private final ShutDownHook shutDownHook;
    private final ScheduledExecutorService executorService;
    private Connection actualConnection;
    private Buffer buffer;
    private boolean gracefulShutdown;
    private long shutdownTimeout;
    private volatile boolean closed;
    
    public BufferedConnection(final Connection actualConnection, final Buffer buffer, final long flushtime, final boolean gracefulShutdown, final long shutdownTimeout) {
        this.shutDownHook = new ShutDownHook();
        this.executorService = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() {
            @Override
            public Thread newThread(final Runnable r) {
                final Thread thread = new Thread(r);
                thread.setDaemon(true);
                return thread;
            }
        });
        this.closed = false;
        this.actualConnection = actualConnection;
        this.buffer = buffer;
        this.gracefulShutdown = gracefulShutdown;
        this.shutdownTimeout = shutdownTimeout;
        if (gracefulShutdown) {
            Runtime.getRuntime().addShutdownHook(this.shutDownHook);
        }
        final Flusher flusher = new Flusher(flushtime);
        this.executorService.scheduleWithFixedDelay(flusher, flushtime, flushtime, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public void send(final Event event) {
        try {
            this.actualConnection.send(event);
        }
        catch (final ConnectionException e) {
            final boolean notSerializable = e.getCause() instanceof NotSerializableException;
            final Integer responseCode = e.getResponseCode();
            if (notSerializable || responseCode != null) {
                this.buffer.discard(event);
            }
            throw e;
        }
        this.buffer.discard(event);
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
        BufferedConnection.logger.debug("Gracefully shutting down Sentry buffer threads.");
        this.closed = true;
        this.executorService.shutdown();
        try {
            if (this.shutdownTimeout == -1L) {
                final long waitBetweenLoggingMs = 5000L;
                while (!this.executorService.awaitTermination(waitBetweenLoggingMs, TimeUnit.MILLISECONDS)) {
                    BufferedConnection.logger.debug("Still waiting on buffer flusher executor to terminate.");
                }
            }
            else if (!this.executorService.awaitTermination(this.shutdownTimeout, TimeUnit.MILLISECONDS)) {
                BufferedConnection.logger.warn("Graceful shutdown took too much time, forcing the shutdown.");
                final List<Runnable> tasks = this.executorService.shutdownNow();
                BufferedConnection.logger.warn("{} tasks failed to execute before the shutdown.", (Object)tasks.size());
            }
            BufferedConnection.logger.debug("Shutdown finished.");
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
            BufferedConnection.logger.warn("Graceful shutdown interrupted, forcing the shutdown.");
            final List<Runnable> tasks2 = this.executorService.shutdownNow();
            BufferedConnection.logger.warn("{} tasks failed to execute before the shutdown.", (Object)tasks2.size());
        }
        finally {
            this.actualConnection.close();
        }
    }
    
    public Connection wrapConnectionWithBufferWriter(final Connection connectionToWrap) {
        return new Connection() {
            final Connection wrappedConnection = connectionToWrap;
            
            @Override
            public void send(final Event event) throws ConnectionException {
                try {
                    BufferedConnection.this.buffer.add(event);
                }
                catch (final RuntimeException e) {
                    BufferedConnection.logger.error("Exception occurred while attempting to add Event to buffer: ", e);
                }
                this.wrappedConnection.send(event);
            }
            
            @Override
            public void addEventSendCallback(final EventSendCallback eventSendCallback) {
                this.wrappedConnection.addEventSendCallback(eventSendCallback);
            }
            
            @Override
            public void close() throws IOException {
                this.wrappedConnection.close();
            }
        };
    }
    
    static {
        logger = LoggerFactory.getLogger(BufferedConnection.class);
    }
    
    private class Flusher implements Runnable
    {
        private long minAgeMillis;
        
        Flusher(final long minAgeMillis) {
            this.minAgeMillis = minAgeMillis;
        }
        
        @Override
        public void run() {
            BufferedConnection.logger.trace("Running Flusher");
            SentryEnvironment.startManagingThread();
            try {
                final Iterator<Event> events = BufferedConnection.this.buffer.getEvents();
                while (events.hasNext() && !BufferedConnection.this.closed) {
                    final Event event = events.next();
                    final long now = System.currentTimeMillis();
                    final long eventTime = event.getTimestamp().getTime();
                    final long age = now - eventTime;
                    if (age < this.minAgeMillis) {
                        BufferedConnection.logger.trace("Ignoring buffered event because it only " + age + "ms old.");
                        return;
                    }
                    try {
                        BufferedConnection.logger.trace("Flusher attempting to send Event: " + event.getId());
                        BufferedConnection.this.send(event);
                        BufferedConnection.logger.trace("Flusher successfully sent Event: " + event.getId());
                    }
                    catch (final RuntimeException e) {
                        BufferedConnection.logger.debug("Flusher failed to send Event: " + event.getId(), e);
                        BufferedConnection.logger.trace("Flusher run exiting early.");
                        return;
                    }
                }
                BufferedConnection.logger.trace("Flusher run exiting, no more events to send.");
            }
            catch (final RuntimeException e2) {
                BufferedConnection.logger.error("Error running Flusher: ", e2);
            }
            finally {
                SentryEnvironment.stopManagingThread();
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
                BufferedConnection.this.close();
            }
            catch (final IOException | RuntimeException e) {
                BufferedConnection.logger.error("An exception occurred while closing the connection.", e);
            }
            finally {
                SentryEnvironment.stopManagingThread();
            }
        }
    }
}
