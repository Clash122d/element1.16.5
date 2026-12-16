// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledParameters;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceRequest;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public class ScheduledTasksService extends TasksService
{
    private String requestId;
    
    public ScheduledTasksService(final Codec codec, final String name, final CommandAsyncExecutor commandExecutor, final String redissonId) {
        super(codec, name, commandExecutor, redissonId);
    }
    
    public void setRequestId(final String requestId) {
        this.requestId = requestId;
    }
    
    @Override
    protected CompletableFuture<Boolean> addAsync(final String requestQueueName, final RemoteServiceRequest request) {
        final ScheduledParameters params = (ScheduledParameters)request.getArgs()[0];
        final String taskName = this.tasksLatchName + ":" + request.getId();
        long expireTime = 0L;
        if (params.getTtl() > 0L) {
            expireTime = System.currentTimeMillis() + params.getTtl();
        }
        String script = "";
        if (this.requestId != null) {
            script += "if redis.call('hget', KEYS[5], ARGV[2]) == false then return 0;end;";
        }
        script += "if redis.call('exists', KEYS[2]) == 0 then local retryInterval = redis.call('get', KEYS[6]); if retryInterval ~= false then local time = tonumber(ARGV[1]) + tonumber(retryInterval);redis.call('zadd', KEYS[3], time, 'ff:' .. ARGV[2]);elseif tonumber(ARGV[4]) > 0 then redis.call('set', KEYS[6], ARGV[4]);local time = tonumber(ARGV[1]) + tonumber(ARGV[4]);redis.call('zadd', KEYS[3], time, 'ff:' .. ARGV[2]);end; if tonumber(ARGV[5]) > 0 then redis.call('zadd', KEYS[7], ARGV[5], ARGV[2]);end; redis.call('zadd', KEYS[3], ARGV[1], ARGV[2]);redis.call('hset', KEYS[5], ARGV[2], ARGV[3]);redis.call('del', KEYS[8]);redis.call('incr', KEYS[1]);local v = redis.call('zrange', KEYS[3], 0, 0); if v[1] == ARGV[2] then redis.call('publish', KEYS[4], ARGV[1]); end return 1;end;return 0;";
        final RFuture<Boolean> f = this.commandExecutor.evalWriteNoRetryAsync(this.name, LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, script, Arrays.asList(this.tasksCounterName, this.statusName, this.schedulerQueueName, this.schedulerChannelName, this.tasksName, this.tasksRetryIntervalName, this.tasksExpirationTimeName, taskName), params.getStartTime(), request.getId(), this.encode(request), this.tasksRetryInterval, expireTime);
        return f.toCompletableFuture();
    }
    
    @Override
    protected CompletableFuture<Boolean> removeAsync(final String requestQueueName, final String taskId) {
        final RFuture<Boolean> f = this.commandExecutor.evalWriteNoRetryAsync(this.name, StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "local task = redis.call('hget', KEYS[6], ARGV[1]); redis.call('hdel', KEYS[6], ARGV[1]); redis.call('zrem', KEYS[2], 'ff:' .. ARGV[1]); redis.call('zrem', KEYS[8], ARGV[1]); local removedScheduled = redis.call('zrem', KEYS[2], ARGV[1]); local removed = redis.call('lrem', KEYS[1], 1, ARGV[1]); if task ~= false and (removed > 0 or removedScheduled > 0) then if redis.call('decr', KEYS[3]) == 0 then redis.call('del', KEYS[3]);if redis.call('get', KEYS[4]) == ARGV[2] then redis.call('del', KEYS[7]);redis.call('set', KEYS[4], ARGV[3]);redis.call('publish', KEYS[5], ARGV[3]);end;end;return 1;end;if task == false then return nil; end;return 0;", Arrays.asList(requestQueueName, this.schedulerQueueName, this.tasksCounterName, this.statusName, this.terminationTopicName, this.tasksName, this.tasksRetryIntervalName, this.tasksExpirationTimeName), taskId, 1, 2);
        return f.toCompletableFuture();
    }
    
    @Override
    protected long getTimeout(final Long executionTimeoutInMillis, final RemoteServiceRequest request) {
        if (request.getArgs()[0].getClass() == ScheduledParameters.class) {
            final ScheduledParameters params = (ScheduledParameters)request.getArgs()[0];
            return executionTimeoutInMillis + params.getStartTime() - System.currentTimeMillis();
        }
        return executionTimeoutInMillis;
    }
    
    @Override
    protected String generateRequestId(final Object[] args) {
        if (this.requestId == null) {
            return super.generateRequestId(args);
        }
        return this.requestId;
    }
}
