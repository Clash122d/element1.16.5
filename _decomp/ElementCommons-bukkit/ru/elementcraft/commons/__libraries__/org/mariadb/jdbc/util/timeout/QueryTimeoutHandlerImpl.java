// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.timeout;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.SchedulerProvider;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.ClosableLock;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Connection;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Future;

public class QueryTimeoutHandlerImpl implements QueryTimeoutHandler
{
    private Future<?> timerTaskFuture;
    private ScheduledExecutorService timeoutScheduler;
    private Connection conn;
    private ClosableLock lock;
    
    @Override
    public QueryTimeoutHandler create(final int queryTimeout) {
        assert this.timerTaskFuture == null;
        if (queryTimeout > 0) {
            if (this.timeoutScheduler == null) {
                this.timeoutScheduler = SchedulerProvider.getTimeoutScheduler(this.lock);
            }
            this.timerTaskFuture = this.timeoutScheduler.schedule(() -> {
                try {
                    this.conn.cancelCurrentQuery();
                }
                catch (final Throwable t) {}
                return;
            }, queryTimeout, TimeUnit.SECONDS);
        }
        return this;
    }
    
    public QueryTimeoutHandlerImpl(final Connection conn, final ClosableLock lock) {
        this.conn = conn;
        this.lock = lock;
    }
    
    @Override
    public void close() {
        if (this.timerTaskFuture != null) {
            if (!this.timerTaskFuture.cancel(true)) {
                try {
                    this.timerTaskFuture.get();
                }
                catch (final InterruptedException | ExecutionException | CancellationException ex) {}
            }
            this.timerTaskFuture = null;
        }
    }
}
