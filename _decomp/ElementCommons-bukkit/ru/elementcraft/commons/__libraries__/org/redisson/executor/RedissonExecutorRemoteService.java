// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

import org.slf4j.LoggerFactory;
import io.netty.util.Timeout;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.redisson.api.executor.TaskListener;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonShutdownException;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceResponse;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RRemoteServiceResponse;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceCancelRequest;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceMethod;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonObject;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceRequest;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.executor.TaskSuccessListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.executor.TaskFailureListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.executor.TaskFinishedListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.executor.TaskStartedListener;
import java.util.List;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonRemoteService;

public class RedissonExecutorRemoteService extends RedissonRemoteService
{
    private static final Logger log;
    private String tasksExpirationTimeName;
    private String tasksCounterName;
    private String statusName;
    private String tasksRetryIntervalName;
    private String terminationTopicName;
    private String schedulerQueueName;
    private long taskTimeout;
    private List<TaskStartedListener> startedListeners;
    private List<TaskFinishedListener> finishedListeners;
    private List<TaskFailureListener> failureListeners;
    private List<TaskSuccessListener> successListeners;
    
    public RedissonExecutorRemoteService(final Codec codec, final String name, final CommandAsyncExecutor commandExecutor, final String executorId) {
        super(codec, name, commandExecutor, executorId);
    }
    
    @Override
    protected RFuture<RemoteServiceRequest> getTask(final String requestId, final RMap<String, RemoteServiceRequest> tasks) {
        return this.commandExecutor.evalWriteNoRetryAsync(((RedissonObject)tasks).getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local value = redis.call('zscore', KEYS[2], ARGV[1]); if (value ~= false and tonumber(value) < tonumber(ARGV[2])) then redis.call('zrem', KEYS[2], ARGV[1]); redis.call('zrem', KEYS[7], ARGV[1]); redis.call('zrem', KEYS[7], 'ff:' .. ARGV[1]);redis.call('hdel', KEYS[1], ARGV[1]); if redis.call('decr', KEYS[3]) == 0 then redis.call('del', KEYS[3]);if redis.call('get', KEYS[4]) == ARGV[3] then redis.call('del', KEYS[5]);redis.call('set', KEYS[4], ARGV[4]);redis.call('publish', KEYS[6], ARGV[4]);end;end;return nil;end;return redis.call('hget', KEYS[1], ARGV[1]); ", Arrays.asList(((RedissonObject)tasks).getRawName(), this.tasksExpirationTimeName, this.tasksCounterName, this.statusName, this.tasksRetryIntervalName, this.terminationTopicName, this.schedulerQueueName), requestId, System.currentTimeMillis(), 1, 2);
    }
    
    @Override
    protected <T> void invokeMethod(final RemoteServiceRequest request, final RemoteServiceMethod method, final CompletableFuture<RemoteServiceCancelRequest> cancelRequestFuture, final CompletableFuture<RRemoteServiceResponse> responsePromise) {
        this.startedListeners.forEach(l -> l.onStarted(request.getId()));
        if (this.taskTimeout > 0L) {
            this.commandExecutor.getServiceManager().newTimeout(t -> cancelRequestFuture.complete(new RemoteServiceCancelRequest(true, false)), this.taskTimeout, TimeUnit.MILLISECONDS);
        }
        RemoteServiceResponse response;
        try {
            final Object result = method.getMethod().invoke(method.getBean(), request.getArgs());
            response = new RemoteServiceResponse(request.getId(), result);
            responsePromise.complete(response);
        }
        catch (final Exception e) {
            if (e instanceof InvocationTargetException && e.getCause() instanceof RedissonShutdownException) {
                if (cancelRequestFuture != null) {
                    cancelRequestFuture.cancel(false);
                }
                return;
            }
            response = new RemoteServiceResponse(request.getId(), e.getCause());
            responsePromise.complete(response);
            RedissonExecutorRemoteService.log.error("Can't execute: {}", (Object)request, (Object)e);
        }
        if (cancelRequestFuture != null) {
            cancelRequestFuture.cancel(false);
        }
        if (this.commandExecutor.getNow(responsePromise) instanceof RemoteServiceResponse) {
            final RemoteServiceResponse response2 = this.commandExecutor.getNow((CompletableFuture<RemoteServiceResponse>)responsePromise);
            if (response2.getError() == null) {
                this.successListeners.forEach(l -> l.onSucceeded(request.getId(), response.getResult()));
            }
            else {
                this.failureListeners.forEach(l -> l.onFailed(request.getId(), response.getError()));
            }
        }
        else {
            this.failureListeners.forEach(l -> l.onFailed(request.getId(), null));
        }
        this.finishedListeners.forEach(l -> l.onFinished(request.getId()));
    }
    
    public void setListeners(final List<TaskListener> listeners) {
        this.startedListeners = listeners.stream().filter(x -> x instanceof TaskStartedListener).map(x -> x).collect((Collector<? super Object, ?, List<TaskStartedListener>>)Collectors.toList());
        this.finishedListeners = listeners.stream().filter(x -> x instanceof TaskFinishedListener).map(x -> x).collect((Collector<? super Object, ?, List<TaskFinishedListener>>)Collectors.toList());
        this.failureListeners = listeners.stream().filter(x -> x instanceof TaskFailureListener).map(x -> x).collect((Collector<? super Object, ?, List<TaskFailureListener>>)Collectors.toList());
        this.successListeners = listeners.stream().filter(x -> x instanceof TaskSuccessListener).map(x -> x).collect((Collector<? super Object, ?, List<TaskSuccessListener>>)Collectors.toList());
    }
    
    public void setTaskTimeout(final long taskTimeout) {
        this.taskTimeout = taskTimeout;
    }
    
    public void setSchedulerQueueName(final String schedulerQueueName) {
        this.schedulerQueueName = schedulerQueueName;
    }
    
    public void setTasksExpirationTimeName(final String tasksExpirationTimeName) {
        this.tasksExpirationTimeName = tasksExpirationTimeName;
    }
    
    public void setTasksCounterName(final String tasksCounterName) {
        this.tasksCounterName = tasksCounterName;
    }
    
    public void setStatusName(final String statusName) {
        this.statusName = statusName;
    }
    
    public void setTasksRetryIntervalName(final String tasksRetryIntervalName) {
        this.tasksRetryIntervalName = tasksRetryIntervalName;
    }
    
    public void setTerminationTopicName(final String terminationTopicName) {
        this.terminationTopicName = terminationTopicName;
    }
    
    static {
        log = LoggerFactory.getLogger((Class)RedissonExecutorRemoteService.class);
    }
}
