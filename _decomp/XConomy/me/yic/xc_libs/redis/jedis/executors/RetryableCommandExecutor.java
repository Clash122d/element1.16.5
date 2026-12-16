// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.executors;

import java.util.concurrent.TimeUnit;
import java.time.temporal.Temporal;
import me.yic.xc_libs.redis.jedis.Connection;
import me.yic.xc_libs.redis.jedis.exceptions.JedisConnectionException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import java.time.temporal.TemporalAmount;
import java.time.Instant;
import me.yic.xc_libs.redis.jedis.CommandObject;
import me.yic.xc_libs.redis.jedis.util.IOUtils;
import org.slf4j.LoggerFactory;
import java.time.Duration;
import me.yic.xc_libs.redis.jedis.providers.ConnectionProvider;
import org.slf4j.Logger;

public class RetryableCommandExecutor implements CommandExecutor
{
    private final Logger log;
    protected final ConnectionProvider provider;
    protected final int maxAttempts;
    protected final Duration maxTotalRetriesDuration;
    
    public RetryableCommandExecutor(final ConnectionProvider provider, final int maxAttempts, final Duration maxTotalRetriesDuration) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.provider = provider;
        this.maxAttempts = maxAttempts;
        this.maxTotalRetriesDuration = maxTotalRetriesDuration;
    }
    
    @Override
    public void close() {
        IOUtils.closeQuietly(this.provider);
    }
    
    @Override
    public final <T> T executeCommand(final CommandObject<T> commandObject) {
        final Instant deadline = Instant.now().plus((TemporalAmount)this.maxTotalRetriesDuration);
        int consecutiveConnectionFailures = 0;
        JedisException lastException = null;
        int attemptsLeft = this.maxAttempts;
        while (attemptsLeft > 0) {
            Connection connection = null;
            try {
                connection = this.provider.getConnection(commandObject.getArguments());
                return this.execute(connection, commandObject);
            }
            catch (final JedisConnectionException jce) {
                lastException = jce;
                ++consecutiveConnectionFailures;
                this.log.debug("Failed connecting to Redis: {}", (Object)connection, (Object)jce);
                final boolean reset = this.handleConnectionProblem(attemptsLeft - 1, consecutiveConnectionFailures, deadline);
                if (reset) {
                    consecutiveConnectionFailures = 0;
                }
                if (connection != null) {
                    connection.close();
                }
                if (Instant.now().isAfter(deadline)) {
                    throw new JedisException("Retry deadline exceeded.");
                }
                --attemptsLeft;
                continue;
                connection.close();
            }
            break;
        }
        final JedisException maxAttemptsException = new JedisException("No more attempts left.");
        maxAttemptsException.addSuppressed(lastException);
        throw maxAttemptsException;
    }
    
    protected <T> T execute(final Connection connection, final CommandObject<T> commandObject) {
        return connection.executeCommand(commandObject);
    }
    
    private boolean handleConnectionProblem(final int attemptsLeft, final int consecutiveConnectionFailures, final Instant doneDeadline) {
        if (consecutiveConnectionFailures < 2) {
            return false;
        }
        this.sleep(getBackoffSleepMillis(attemptsLeft, doneDeadline));
        return true;
    }
    
    private static long getBackoffSleepMillis(final int attemptsLeft, final Instant deadline) {
        if (attemptsLeft <= 0) {
            return 0L;
        }
        final long millisLeft = Duration.between(Instant.now(), deadline).toMillis();
        if (millisLeft < 0L) {
            throw new JedisException("Retry deadline exceeded.");
        }
        return millisLeft / (attemptsLeft * (attemptsLeft + 1));
    }
    
    protected void sleep(final long sleepMillis) {
        try {
            TimeUnit.MILLISECONDS.sleep(sleepMillis);
        }
        catch (final InterruptedException e) {
            throw new JedisException(e);
        }
    }
}
