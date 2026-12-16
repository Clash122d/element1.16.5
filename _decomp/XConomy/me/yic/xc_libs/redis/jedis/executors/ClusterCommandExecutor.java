// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.executors;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadLocalRandom;
import java.time.temporal.Temporal;
import me.yic.xc_libs.redis.jedis.Connection;
import me.yic.xc_libs.redis.jedis.util.IOUtils;
import me.yic.xc_libs.redis.jedis.exceptions.JedisMovedDataException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisRedirectionException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisConnectionException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisClusterOperationException;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;
import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.exceptions.JedisAskDataException;
import java.time.temporal.TemporalAmount;
import java.time.Instant;
import me.yic.xc_libs.redis.jedis.CommandObject;
import org.slf4j.LoggerFactory;
import java.time.Duration;
import me.yic.xc_libs.redis.jedis.providers.ClusterConnectionProvider;
import org.slf4j.Logger;

public class ClusterCommandExecutor implements CommandExecutor
{
    private final Logger log;
    public final ClusterConnectionProvider provider;
    protected final int maxAttempts;
    protected final Duration maxTotalRetriesDuration;
    
    public ClusterCommandExecutor(final ClusterConnectionProvider provider, final int maxAttempts, final Duration maxTotalRetriesDuration) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.provider = provider;
        this.maxAttempts = maxAttempts;
        this.maxTotalRetriesDuration = maxTotalRetriesDuration;
    }
    
    @Override
    public void close() {
        this.provider.close();
    }
    
    @Override
    public final <T> T executeCommand(final CommandObject<T> commandObject) {
        final Instant deadline = Instant.now().plus((TemporalAmount)this.maxTotalRetriesDuration);
        JedisRedirectionException redirect = null;
        int consecutiveConnectionFailures = 0;
        Exception lastException = null;
        for (int attemptsLeft = this.maxAttempts; attemptsLeft > 0; --attemptsLeft) {
            Connection connection = null;
            try {
                if (redirect != null) {
                    connection = this.provider.getConnection(redirect.getTargetNode());
                    if (redirect instanceof JedisAskDataException) {
                        connection.executeCommand(Protocol.Command.ASKING);
                    }
                }
                else {
                    connection = this.provider.getConnection(commandObject.getArguments());
                }
                return this.execute(connection, commandObject);
            }
            catch (final JedisClusterOperationException jnrcne) {
                throw jnrcne;
            }
            catch (final JedisConnectionException jce) {
                lastException = jce;
                ++consecutiveConnectionFailures;
                this.log.debug("Failed connecting to Redis: {}", (Object)connection, (Object)jce);
                final boolean reset = this.handleConnectionProblem(attemptsLeft - 1, consecutiveConnectionFailures, deadline);
                if (reset) {
                    consecutiveConnectionFailures = 0;
                    redirect = null;
                }
            }
            catch (final JedisRedirectionException jre) {
                if (lastException == null || lastException instanceof JedisRedirectionException) {
                    lastException = jre;
                }
                this.log.debug("Redirected by server to {}", (Object)jre.getTargetNode());
                consecutiveConnectionFailures = 0;
                redirect = jre;
                if (jre instanceof JedisMovedDataException) {
                    this.provider.renewSlotCache(connection);
                }
            }
            finally {
                IOUtils.closeQuietly(connection);
            }
            if (Instant.now().isAfter(deadline)) {
                throw new JedisClusterOperationException("Cluster retry deadline exceeded.");
            }
        }
        final JedisClusterOperationException maxAttemptsException = new JedisClusterOperationException("No more cluster attempts left.");
        maxAttemptsException.addSuppressed(lastException);
        throw maxAttemptsException;
    }
    
    protected <T> T execute(final Connection connection, final CommandObject<T> commandObject) {
        return connection.executeCommand(commandObject);
    }
    
    private boolean handleConnectionProblem(final int attemptsLeft, final int consecutiveConnectionFailures, final Instant doneDeadline) {
        if (this.maxAttempts < 3) {
            if (attemptsLeft == 0) {
                this.provider.renewSlotCache();
                return true;
            }
            return false;
        }
        else {
            if (consecutiveConnectionFailures < 2) {
                return false;
            }
            this.sleep(getBackoffSleepMillis(attemptsLeft, doneDeadline));
            this.provider.renewSlotCache();
            return true;
        }
    }
    
    private static long getBackoffSleepMillis(final int attemptsLeft, final Instant deadline) {
        if (attemptsLeft <= 0) {
            return 0L;
        }
        final long millisLeft = Duration.between(Instant.now(), deadline).toMillis();
        if (millisLeft < 0L) {
            throw new JedisClusterOperationException("Cluster retry deadline exceeded.");
        }
        final long maxBackOff = millisLeft / (attemptsLeft * attemptsLeft);
        return ThreadLocalRandom.current().nextLong(maxBackOff + 1L);
    }
    
    protected void sleep(final long sleepMillis) {
        try {
            TimeUnit.MILLISECONDS.sleep(sleepMillis);
        }
        catch (final InterruptedException e) {
            throw new JedisClusterOperationException(e);
        }
    }
}
