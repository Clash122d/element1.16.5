// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

import ru.elementcraft.commons.__libraries__.org.redisson.cache.LRUCacheMap;
import io.netty.util.Timeout;
import java.io.ObjectInput;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Injector;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.CustomObjectInputStream;
import java.io.ByteArrayInputStream;
import io.netty.buffer.Unpooled;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Hash;
import io.netty.buffer.ByteBufAllocator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.ExecutionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonShutdownException;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledWithFixedDelayParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RemoteInvocationOptions;
import java.util.Date;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledCronExpressionParameters;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.TaskParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledAtFixedRateParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.HashValue;
import java.util.Map;

public class TasksRunnerService implements RemoteExecutorService
{
    private static final Map<HashValue, Codec> CODECS;
    private final Codec codec;
    private final String name;
    private final CommandAsyncExecutor commandExecutor;
    private final RedissonClient redisson;
    private String tasksCounterName;
    private String statusName;
    private String terminationTopicName;
    private String tasksName;
    private String schedulerQueueName;
    private String schedulerChannelName;
    private String tasksRetryIntervalName;
    private String tasksExpirationTimeName;
    private TasksInjector tasksInjector;
    
    public TasksRunnerService(final CommandAsyncExecutor commandExecutor, final RedissonClient redisson, final Codec codec, final String name) {
        this.commandExecutor = commandExecutor;
        this.name = name;
        this.redisson = redisson;
        this.codec = codec;
    }
    
    public void setTasksInjector(final TasksInjector tasksInjector) {
        this.tasksInjector = tasksInjector;
    }
    
    public void setTasksExpirationTimeName(final String tasksExpirationTimeName) {
        this.tasksExpirationTimeName = tasksExpirationTimeName;
    }
    
    public void setTasksRetryIntervalName(final String tasksRetryInterval) {
        this.tasksRetryIntervalName = tasksRetryInterval;
    }
    
    public void setSchedulerQueueName(final String schedulerQueueName) {
        this.schedulerQueueName = schedulerQueueName;
    }
    
    public void setSchedulerChannelName(final String schedulerChannelName) {
        this.schedulerChannelName = schedulerChannelName;
    }
    
    public void setTasksName(final String tasksName) {
        this.tasksName = tasksName;
    }
    
    public void setTasksCounterName(final String tasksCounterName) {
        this.tasksCounterName = tasksCounterName;
    }
    
    public void setStatusName(final String statusName) {
        this.statusName = statusName;
    }
    
    public void setTerminationTopicName(final String terminationTopicName) {
        this.terminationTopicName = terminationTopicName;
    }
    
    @Override
    public void scheduleAtFixedRate(final ScheduledAtFixedRateParameters params) {
        final long start = System.nanoTime();
        this.executeRunnable(params, false);
        if (!this.redisson.getMap(this.tasksName, StringCodec.INSTANCE).containsKey(params.getRequestId())) {
            return;
        }
        long spent = params.getSpentTime() + TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
        final long newStartTime = System.currentTimeMillis() + Math.max(params.getPeriod() - spent, 0L);
        params.setStartTime(newStartTime);
        spent = Math.max(spent - params.getPeriod(), 0L);
        params.setSpentTime(spent);
        this.asyncScheduledServiceAtFixed(params.getExecutorId(), params.getRequestId()).scheduleAtFixedRate(params);
    }
    
    @Override
    public void schedule(final ScheduledCronExpressionParameters params) {
        final CronExpression expression = new CronExpression(params.getCronExpression());
        expression.setTimeZone(TimeZone.getTimeZone(params.getTimezone()));
        final Date nextStartDate = expression.getNextValidTimeAfter(new Date());
        this.executeRunnable(params, nextStartDate == null);
        if (nextStartDate == null || !this.redisson.getMap(this.tasksName, StringCodec.INSTANCE).containsKey(params.getRequestId())) {
            return;
        }
        params.setStartTime(nextStartDate.getTime());
        this.asyncScheduledServiceAtFixed(params.getExecutorId(), params.getRequestId()).schedule(params);
    }
    
    private RemoteExecutorServiceAsync asyncScheduledServiceAtFixed(final String executorId, final String requestId) {
        final ScheduledTasksService scheduledRemoteService = new ScheduledTasksService(this.codec, this.name, this.commandExecutor, executorId);
        scheduledRemoteService.setTerminationTopicName(this.terminationTopicName);
        scheduledRemoteService.setTasksCounterName(this.tasksCounterName);
        scheduledRemoteService.setStatusName(this.statusName);
        scheduledRemoteService.setSchedulerQueueName(this.schedulerQueueName);
        scheduledRemoteService.setSchedulerChannelName(this.schedulerChannelName);
        scheduledRemoteService.setTasksName(this.tasksName);
        scheduledRemoteService.setRequestId(requestId);
        scheduledRemoteService.setTasksExpirationTimeName(this.tasksExpirationTimeName);
        scheduledRemoteService.setTasksRetryIntervalName(this.tasksRetryIntervalName);
        final RemoteExecutorServiceAsync asyncScheduledServiceAtFixed = scheduledRemoteService.get(RemoteExecutorServiceAsync.class, RemoteInvocationOptions.defaults().noAck().noResult());
        return asyncScheduledServiceAtFixed;
    }
    
    @Override
    public void scheduleWithFixedDelay(final ScheduledWithFixedDelayParameters params) {
        this.executeRunnable(params, false);
        final long newStartTime = System.currentTimeMillis() + params.getDelay();
        params.setStartTime(newStartTime);
        this.asyncScheduledServiceAtFixed(params.getExecutorId(), params.getRequestId()).scheduleWithFixedDelay(params);
    }
    
    @Override
    public Object scheduleCallable(final ScheduledParameters params) {
        return this.executeCallable(params);
    }
    
    @Override
    public void scheduleRunnable(final ScheduledParameters params) {
        this.executeRunnable(params);
    }
    
    @Override
    public Object executeCallable(final TaskParameters params) {
        Object res;
        try {
            final RFuture<Long> future = this.renewRetryTime(params.getRequestId());
            future.toCompletableFuture().get();
            final Callable<?> callable = this.decode(params);
            res = callable.call();
        }
        catch (final RedissonShutdownException e) {
            throw e;
        }
        catch (final RedisException e2) {
            this.finish(params.getRequestId(), true);
            throw e2;
        }
        catch (final ExecutionException e3) {
            this.finish(params.getRequestId(), true);
            if (e3.getCause() instanceof RuntimeException) {
                throw (RuntimeException)e3.getCause();
            }
            throw new IllegalArgumentException(e3.getCause());
        }
        catch (final Exception e4) {
            this.finish(params.getRequestId(), true);
            throw new IllegalArgumentException(e4);
        }
        this.finish(params.getRequestId(), true);
        return res;
    }
    
    protected void scheduleRetryTimeRenewal(final String requestId, final Long retryInterval) {
        if (retryInterval == null) {
            return;
        }
        this.commandExecutor.getServiceManager().newTimeout(timeout -> this.renewRetryTime(requestId), Math.max(1000L, retryInterval / 2L), TimeUnit.MILLISECONDS);
    }
    
    protected RFuture<Long> renewRetryTime(final String requestId) {
        final RFuture<Long> future = this.commandExecutor.evalWriteAsync(this.name, LongCodec.INSTANCE, RedisCommands.EVAL_LONG, "local name = ARGV[2];local scheduledName = ARGV[2];if string.sub(scheduledName, 1, 3) ~= 'ff:' then scheduledName = 'ff:' .. scheduledName; else name = string.sub(name, 4, string.len(name)); end;local retryInterval = redis.call('get', KEYS[4]);if redis.call('exists', KEYS[1]) == 0 and retryInterval ~= false and redis.call('hexists', KEYS[5], name) == 1 then local startTime = tonumber(ARGV[1]) + tonumber(retryInterval);redis.call('zadd', KEYS[2], startTime, scheduledName);local v = redis.call('zrange', KEYS[2], 0, 0); if v[1] == scheduledName then redis.call('publish', KEYS[3], startTime); end;return retryInterval; end;return nil;", Arrays.asList(this.statusName, this.schedulerQueueName, this.schedulerChannelName, this.tasksRetryIntervalName, this.tasksName), System.currentTimeMillis(), requestId);
        future.whenComplete((res, e) -> {
            if (e != null) {
                this.scheduleRetryTimeRenewal(requestId, 10000L);
                return;
            }
            else {
                if (res != null) {
                    this.scheduleRetryTimeRenewal(requestId, res);
                }
                return;
            }
        });
        return future;
    }
    
    private HashValue hash(final ClassLoader classLoader, final String className) throws IOException {
        final String classAsPath = className.replace('.', '/') + ".class";
        final InputStream classStream = classLoader.getResourceAsStream(classAsPath);
        if (classStream == null) {
            return HashValue.EMPTY;
        }
        final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
        out.writeBytes(classStream, classStream.available());
        final HashValue hash = new HashValue(Hash.hash128(out));
        out.release();
        return hash;
    }
    
    private <T> T decode(final TaskParameters params) {
        final ByteBuf classBodyBuf = Unpooled.wrappedBuffer(params.getClassBody());
        final ByteBuf stateBuf = Unpooled.wrappedBuffer(params.getState());
        try {
            final HashValue hash = new HashValue(Hash.hash128(classBodyBuf));
            Codec classLoaderCodec = TasksRunnerService.CODECS.get(hash);
            if (classLoaderCodec == null) {
                final HashValue v = this.hash(this.codec.getClassLoader(), params.getClassName());
                if (v.equals(hash)) {
                    classLoaderCodec = this.codec;
                }
                else {
                    final RedissonClassLoader cl = new RedissonClassLoader(this.codec.getClassLoader());
                    cl.loadClass(params.getClassName(), params.getClassBody());
                    classLoaderCodec = (Codec)this.codec.getClass().getConstructor(ClassLoader.class).newInstance(cl);
                }
                TasksRunnerService.CODECS.put(hash, classLoaderCodec);
            }
            T task;
            if (params.getLambdaBody() != null) {
                final ByteArrayInputStream is = new ByteArrayInputStream(params.getLambdaBody());
                final ClassLoader currentThreadClassLoader = Thread.currentThread().getContextClassLoader();
                try {
                    Thread.currentThread().setContextClassLoader(classLoaderCodec.getClassLoader());
                    final ObjectInput oo = new CustomObjectInputStream(classLoaderCodec.getClassLoader(), is);
                    task = (T)oo.readObject();
                    oo.close();
                }
                finally {
                    Thread.currentThread().setContextClassLoader(currentThreadClassLoader);
                }
            }
            else {
                task = (T)classLoaderCodec.getValueDecoder().decode(stateBuf, null);
            }
            Injector.inject(task, RedissonClient.class, this.redisson);
            Injector.inject(task, String.class, params.getRequestId());
            if (this.tasksInjector != null) {
                this.tasksInjector.inject(task);
            }
            return task;
        }
        catch (final Exception e) {
            throw new IllegalStateException("Unable to initialize codec with ClassLoader parameter", e);
        }
        finally {
            classBodyBuf.release();
            stateBuf.release();
        }
    }
    
    public void executeRunnable(final TaskParameters params, final boolean removeTask) {
        try {
            if (params.getRequestId() != null && !(params instanceof ScheduledParameters)) {
                final RFuture<Long> future = this.renewRetryTime(params.getRequestId());
                try {
                    future.toCompletableFuture().get();
                }
                catch (final InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            }
            final Runnable runnable = this.decode(params);
            runnable.run();
        }
        catch (final RedissonShutdownException e) {
            throw e;
        }
        catch (final RedisException e2) {
            this.finish(params.getRequestId(), removeTask);
            throw e2;
        }
        catch (final ExecutionException e3) {
            if (e3.getCause() instanceof RuntimeException) {
                throw (RuntimeException)e3.getCause();
            }
            throw new IllegalArgumentException(e3.getCause());
        }
        this.finish(params.getRequestId(), removeTask);
    }
    
    @Override
    public void executeRunnable(final TaskParameters params) {
        this.executeRunnable(params, true);
    }
    
    void finish(final String requestId, final boolean removeTask) {
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        String script = "";
        if (removeTask) {
            script += "local scheduled = redis.call('zscore', KEYS[5], ARGV[3]);if scheduled == false then redis.call('hdel', KEYS[4], ARGV[3]); redis.call('zrem', KEYS[7], ARGV[3]); end;";
        }
        script += "redis.call('zrem', KEYS[5], 'ff:' .. ARGV[3]);if redis.call('decr', KEYS[1]) == 0 then redis.call('del', KEYS[1]);if redis.call('get', KEYS[2]) == ARGV[1] then redis.call('del', KEYS[6]);redis.call('set', KEYS[2], ARGV[2]);redis.call('publish', KEYS[3], ARGV[2]);end;end;";
        final RFuture<Object> f = this.commandExecutor.evalWriteNoRetryAsync(this.name, StringCodec.INSTANCE, RedisCommands.EVAL_VOID, script, Arrays.asList(this.tasksCounterName, this.statusName, this.terminationTopicName, this.tasksName, this.schedulerQueueName, this.tasksRetryIntervalName, this.tasksExpirationTimeName), 1, 2, requestId);
        this.commandExecutor.get(f);
    }
    
    static {
        CODECS = new LRUCacheMap<HashValue, Codec>(500, 0L, 0L);
    }
}
