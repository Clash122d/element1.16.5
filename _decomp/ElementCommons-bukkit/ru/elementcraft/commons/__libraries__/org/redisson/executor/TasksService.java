// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

import ru.elementcraft.commons.__libraries__.org.redisson.remote.RRemoteServiceResponse;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueueAsync;
import java.util.concurrent.CompletionStage;
import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceCancelResponse;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceCancelRequest;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.TaskParameters;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceRequest;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.BaseRemoteService;

public class TasksService extends BaseRemoteService
{
    protected String terminationTopicName;
    protected String tasksCounterName;
    protected String statusName;
    protected String tasksName;
    protected String tasksLatchName;
    protected String schedulerQueueName;
    protected String schedulerChannelName;
    protected String tasksRetryIntervalName;
    protected String tasksExpirationTimeName;
    protected long tasksRetryInterval;
    
    public TasksService(final Codec codec, final String name, final CommandAsyncExecutor commandExecutor, final String executorId) {
        super(codec, name, commandExecutor, executorId);
    }
    
    public void setTasksLatchName(final String tasksLatchName) {
        this.tasksLatchName = tasksLatchName;
    }
    
    public void setTasksExpirationTimeName(final String tasksExpirationTimeName) {
        this.tasksExpirationTimeName = tasksExpirationTimeName;
    }
    
    public void setTasksRetryIntervalName(final String tasksRetryIntervalName) {
        this.tasksRetryIntervalName = tasksRetryIntervalName;
    }
    
    public void setTasksRetryInterval(final long tasksRetryInterval) {
        this.tasksRetryInterval = tasksRetryInterval;
    }
    
    public void setTerminationTopicName(final String terminationTopicName) {
        this.terminationTopicName = terminationTopicName;
    }
    
    public void setStatusName(final String statusName) {
        this.statusName = statusName;
    }
    
    public void setTasksCounterName(final String tasksCounterName) {
        this.tasksCounterName = tasksCounterName;
    }
    
    public void setTasksName(final String tasksName) {
        this.tasksName = tasksName;
    }
    
    public void setSchedulerChannelName(final String schedulerChannelName) {
        this.schedulerChannelName = schedulerChannelName;
    }
    
    public void setSchedulerQueueName(final String scheduledQueueName) {
        this.schedulerQueueName = scheduledQueueName;
    }
    
    @Override
    protected final CompletableFuture<Boolean> addAsync(final String requestQueueName, final RemoteServiceRequest request, final RemotePromise<Object> result) {
        final CompletableFuture<Boolean> future = this.addAsync(requestQueueName, request);
        result.setAddFuture(future);
        return future.thenApply(res -> {
            if (!res) {
                throw new IllegalStateException("Task hasn't been added. Check if executorService exists and task id is unique");
            }
            else {
                return Boolean.valueOf(true);
            }
        });
    }
    
    protected CommandAsyncExecutor getAddCommandExecutor() {
        return this.commandExecutor;
    }
    
    protected CompletableFuture<Boolean> addAsync(final String requestQueueName, final RemoteServiceRequest request) {
        final TaskParameters params = (TaskParameters)request.getArgs()[0];
        final String taskName = this.tasksLatchName + ":" + request.getId();
        long retryStartTime = 0L;
        if (this.tasksRetryInterval > 0L) {
            retryStartTime = System.currentTimeMillis() + this.tasksRetryInterval;
        }
        long expireTime = 0L;
        if (params.getTtl() > 0L) {
            expireTime = System.currentTimeMillis() + params.getTtl();
        }
        final RFuture<Boolean> f = this.getAddCommandExecutor().evalWriteNoRetryAsync(this.name, StringCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('exists', KEYS[2]) == 0 then redis.call('hset', KEYS[5], ARGV[2], ARGV[3]);redis.call('del', KEYS[9]);redis.call('rpush', KEYS[6], ARGV[2]); redis.call('incr', KEYS[1]);if tonumber(ARGV[5]) > 0 then redis.call('zadd', KEYS[8], ARGV[5], ARGV[2]);end; if tonumber(ARGV[1]) > 0 then local scheduledName = 'ff:' .. ARGV[2];redis.call('set', KEYS[7], ARGV[4]);redis.call('zadd', KEYS[3], ARGV[1], scheduledName);local v = redis.call('zrange', KEYS[3], 0, 0); if v[1] == scheduledName then redis.call('publish', KEYS[4], ARGV[1]); end; end;return 1;end;return 0;", Arrays.asList(this.tasksCounterName, this.statusName, this.schedulerQueueName, this.schedulerChannelName, this.tasksName, requestQueueName, this.tasksRetryIntervalName, this.tasksExpirationTimeName, taskName), retryStartTime, request.getId(), this.encode(request), this.tasksRetryInterval, expireTime);
        return f.toCompletableFuture();
    }
    
    @Override
    protected CompletableFuture<Boolean> removeAsync(final String requestQueueName, final String taskId) {
        final RFuture<Boolean> f = this.commandExecutor.evalWriteNoRetryAsync(this.name, LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('exists', KEYS[3]) == 0 then return nil;end;redis.call('zrem', KEYS[2], 'ff:' .. ARGV[1]); redis.call('zrem', KEYS[8], ARGV[1]); local task = redis.call('hget', KEYS[6], ARGV[1]); redis.call('hdel', KEYS[6], ARGV[1]); local removed = redis.call('lrem', KEYS[1], 1, ARGV[1]); if task ~= false and removed > 0 then if redis.call('decr', KEYS[3]) == 0 then redis.call('del', KEYS[3]);if redis.call('get', KEYS[4]) == ARGV[2] then redis.call('del', KEYS[7]);redis.call('set', KEYS[4], ARGV[3]);redis.call('publish', KEYS[5], ARGV[3]);end;end;return 1;end;if task == false then return nil; end;return 0;", Arrays.asList(requestQueueName, this.schedulerQueueName, this.tasksCounterName, this.statusName, this.terminationTopicName, this.tasksName, this.tasksRetryIntervalName, this.tasksExpirationTimeName), taskId, 1, 2);
        return f.toCompletableFuture();
    }
    
    @Override
    protected String generateRequestId(final Object[] args) {
        final TaskParameters params = (TaskParameters)args[0];
        return params.getRequestId();
    }
    
    public RFuture<Boolean> cancelExecutionAsync(final String requestId) {
        final String requestQueueName = this.getRequestQueueName(RemoteExecutorService.class);
        final CompletableFuture<Boolean> removeFuture = this.removeAsync(requestQueueName, requestId);
        final CompletableFuture<Boolean> f = removeFuture.thenCompose(res -> {
            if (res == null) {
                return CompletableFuture.completedFuture((Object)null);
            }
            else if (res) {
                return (CompletableFuture<Object>)CompletableFuture.completedFuture(true);
            }
            else {
                final RMap<String, RemoteServiceCancelRequest> canceledRequests = this.getMap(this.cancelRequestMapName);
                canceledRequests.putAsync(requestId, new RemoteServiceCancelRequest(true, true));
                canceledRequests.expireAsync(60L, TimeUnit.SECONDS);
                final CompletableFuture<RemoteServiceCancelResponse> response = this.scheduleCancelResponseCheck(this.cancelResponseMapName, requestId);
                return response.thenApply(r -> {
                    if (r == null) {
                        return Boolean.valueOf(false);
                    }
                    else {
                        return Boolean.valueOf(r.isCanceled());
                    }
                });
            }
        });
        removeFuture.thenAccept(r -> this.commandExecutor.getServiceManager().newTimeout(timeout -> f.complete(false), 60L, TimeUnit.SECONDS));
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    private CompletableFuture<RemoteServiceCancelResponse> scheduleCancelResponseCheck(final String mapName, final String requestId) {
        final CompletableFuture<RemoteServiceCancelResponse> cancelResponse = new CompletableFuture<RemoteServiceCancelResponse>();
        this.commandExecutor.getServiceManager().newTimeout(timeout -> {
            if (cancelResponse.isDone()) {
                return;
            }
            final RMap<String, RemoteServiceCancelResponse> canceledResponses = this.getMap(mapName);
            final RFuture<RemoteServiceCancelResponse> removeFuture = canceledResponses.removeAsync(requestId);
            final CompletableFuture<RemoteServiceCancelResponse> future = removeFuture.thenCompose(response -> {
                if (response == null) {
                    final RFuture<Boolean> f = this.hasTaskAsync(requestId);
                    return f.thenCompose(r -> {
                        if (r) {
                            return this.scheduleCancelResponseCheck(mapName, requestId);
                        }
                        else {
                            final RemoteServiceCancelResponse resp = new RemoteServiceCancelResponse(requestId, false);
                            return CompletableFuture.completedFuture(resp);
                        }
                    });
                }
                else {
                    final RBlockingQueueAsync<RRemoteServiceResponse> queue = (RBlockingQueueAsync<RRemoteServiceResponse>)this.getBlockingQueue(this.responseQueueName, this.codec);
                    return queue.removeAsync(response).thenApply(r -> response);
                }
            }).whenComplete((r, ex) -> {
                if (ex != null) {
                    this.scheduleCancelResponseCheck(mapName, requestId);
                }
                return;
            }).toCompletableFuture();
            this.commandExecutor.transfer(future, cancelResponse);
        }, 3000L, TimeUnit.MILLISECONDS);
        return cancelResponse;
    }
    
    public RFuture<Boolean> hasTaskAsync(final String taskId) {
        return this.commandExecutor.writeAsync(this.tasksName, LongCodec.INSTANCE, RedisCommands.HEXISTS, this.tasksName, taskId);
    }
}
