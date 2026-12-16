// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import org.slf4j.LoggerFactory;
import java.util.concurrent.ScheduledFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledCronExpressionParameters;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledWithFixedDelayParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledAtFixedRateParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import ru.elementcraft.commons.__libraries__.org.redisson.api.CronSchedule;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.ScheduledParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScheduledFuture;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RedissonScheduledFuture;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.params.TaskParameters;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RedissonExecutorBatchFuture;
import java.util.function.Function;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RedissonExecutorFuture;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RExecutorBatchFuture;
import java.time.Duration;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.lang.reflect.Method;
import java.io.ObjectOutput;
import java.io.InputStream;
import java.io.DataInputStream;
import java.lang.invoke.SerializedLambda;
import java.io.OutputStream;
import java.io.ObjectOutputStream;
import java.io.ByteArrayOutputStream;
import io.netty.buffer.ByteBuf;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Injector;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.TasksBatchService;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RemotePromise;
import java.util.concurrent.ExecutorService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.TasksRunnerService;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.WorkerOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RAtomicLong;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSemaphore;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RemoteExecutorService;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ExecutorOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.IdGenerator;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RedissonExecutorFutureReference;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RExecutorFuture;
import java.lang.ref.ReferenceQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.ResponseEntry;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.TasksService;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.ScheduledTasksService;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RemoteExecutorServiceAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RedissonExecutorRemoteService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RemoteInvocationOptions;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScheduledExecutorService;

public class RedissonExecutorService implements RScheduledExecutorService
{
    private static final Logger LOGGER;
    private static final RemoteInvocationOptions RESULT_OPTIONS;
    public static final int SHUTDOWN_STATE = 1;
    public static final int TERMINATED_STATE = 2;
    private final CommandAsyncExecutor commandExecutor;
    private final Codec codec;
    private final Redisson redisson;
    private final String tasksLatchName;
    private final String tasksName;
    private final String schedulerQueueName;
    private final String schedulerChannelName;
    private final String tasksRetryIntervalName;
    private final String tasksExpirationTimeName;
    private final String workersChannelName;
    private final String workersSemaphoreName;
    private final String workersCounterName;
    private final String tasksCounterName;
    private final String statusName;
    private final RTopic terminationTopic;
    private final RedissonExecutorRemoteService remoteService;
    private final RTopic workersTopic;
    private int workersGroupListenerId;
    private final RemoteExecutorServiceAsync asyncScheduledService;
    private final RemoteExecutorServiceAsync asyncScheduledServiceAtFixed;
    private final RemoteExecutorServiceAsync asyncService;
    private final RemoteExecutorServiceAsync asyncServiceWithoutResult;
    private final ScheduledTasksService scheduledRemoteService;
    private final TasksService executorRemoteService;
    private final Map<Class<?>, ClassBody> class2body;
    private final String name;
    private final String requestQueueName;
    private final String responseQueueName;
    private final QueueTransferService queueTransferService;
    private final String executorId;
    private final Map<String, ResponseEntry> responses;
    private final ReferenceQueue<RExecutorFuture<?>> referenceDueue;
    private final Collection<RedissonExecutorFutureReference> references;
    private final IdGenerator idGenerator;
    
    public RedissonExecutorService(final Codec codec, final CommandAsyncExecutor commandExecutor, final Redisson redisson, final String name, final ExecutorOptions options) {
        this.class2body = new ConcurrentHashMap<Class<?>, ClassBody>();
        this.referenceDueue = new ReferenceQueue<RExecutorFuture<?>>();
        this.references = (Collection<RedissonExecutorFutureReference>)Collections.newSetFromMap(new ConcurrentHashMap<Object, Boolean>());
        this.codec = commandExecutor.getServiceManager().getCodec(codec);
        this.commandExecutor = commandExecutor;
        this.name = commandExecutor.getServiceManager().getConfig().getNameMapper().map(name);
        this.redisson = redisson;
        this.queueTransferService = commandExecutor.getServiceManager().getQueueTransferService();
        this.responses = commandExecutor.getServiceManager().getResponses();
        if (codec == commandExecutor.getServiceManager().getCfg().getCodec()) {
            this.executorId = commandExecutor.getServiceManager().getId();
        }
        else {
            this.executorId = commandExecutor.getServiceManager().getId() + ":" + RemoteExecutorServiceAsync.class.getName() + ":" + name;
        }
        this.remoteService = new RedissonExecutorRemoteService(codec, name, commandExecutor, this.executorId);
        this.requestQueueName = this.remoteService.getRequestQueueName(RemoteExecutorService.class);
        this.responseQueueName = this.remoteService.getResponseQueueName(this.executorId);
        final String objectName = this.requestQueueName;
        this.tasksCounterName = objectName + ":counter";
        this.tasksName = objectName + ":tasks";
        this.tasksLatchName = objectName + ":task-latch";
        this.statusName = objectName + ":status";
        this.terminationTopic = RedissonTopic.createRaw(LongCodec.INSTANCE, commandExecutor, objectName + ":termination-topic");
        this.tasksRetryIntervalName = objectName + ":retry-interval";
        this.tasksExpirationTimeName = objectName + ":expiration";
        this.schedulerChannelName = objectName + ":scheduler-channel";
        this.schedulerQueueName = objectName + ":scheduler";
        this.workersChannelName = objectName + ":workers-channel";
        this.workersSemaphoreName = objectName + ":workers-semaphore";
        this.workersCounterName = objectName + ":workers-counter";
        this.workersTopic = RedissonTopic.createRaw(commandExecutor, this.workersChannelName);
        this.remoteService.setStatusName(this.statusName);
        this.remoteService.setSchedulerQueueName(this.schedulerQueueName);
        this.remoteService.setTasksCounterName(this.tasksCounterName);
        this.remoteService.setTasksExpirationTimeName(this.tasksExpirationTimeName);
        this.remoteService.setTasksRetryIntervalName(this.tasksRetryIntervalName);
        this.remoteService.setTerminationTopicName(this.terminationTopic.getChannelNames().get(0));
        (this.executorRemoteService = new TasksService(codec, name, commandExecutor, this.executorId)).setTerminationTopicName(this.terminationTopic.getChannelNames().get(0));
        this.executorRemoteService.setTasksCounterName(this.tasksCounterName);
        this.executorRemoteService.setStatusName(this.statusName);
        this.executorRemoteService.setTasksName(this.tasksName);
        this.executorRemoteService.setTasksLatchName(this.tasksLatchName);
        this.executorRemoteService.setSchedulerChannelName(this.schedulerChannelName);
        this.executorRemoteService.setSchedulerQueueName(this.schedulerQueueName);
        this.executorRemoteService.setTasksRetryIntervalName(this.tasksRetryIntervalName);
        this.executorRemoteService.setTasksExpirationTimeName(this.tasksExpirationTimeName);
        this.executorRemoteService.setTasksRetryInterval(options.getTaskRetryInterval());
        this.asyncService = this.executorRemoteService.get(RemoteExecutorServiceAsync.class, RedissonExecutorService.RESULT_OPTIONS);
        this.asyncServiceWithoutResult = this.executorRemoteService.get(RemoteExecutorServiceAsync.class, RemoteInvocationOptions.defaults().noAck().noResult());
        (this.scheduledRemoteService = new ScheduledTasksService(codec, name, commandExecutor, this.executorId)).setTerminationTopicName(this.terminationTopic.getChannelNames().get(0));
        this.scheduledRemoteService.setTasksCounterName(this.tasksCounterName);
        this.scheduledRemoteService.setStatusName(this.statusName);
        this.scheduledRemoteService.setSchedulerQueueName(this.schedulerQueueName);
        this.scheduledRemoteService.setSchedulerChannelName(this.schedulerChannelName);
        this.scheduledRemoteService.setTasksName(this.tasksName);
        this.scheduledRemoteService.setTasksLatchName(this.tasksLatchName);
        this.scheduledRemoteService.setTasksRetryIntervalName(this.tasksRetryIntervalName);
        this.scheduledRemoteService.setTasksExpirationTimeName(this.tasksExpirationTimeName);
        this.scheduledRemoteService.setTasksRetryInterval(options.getTaskRetryInterval());
        this.asyncScheduledService = this.scheduledRemoteService.get(RemoteExecutorServiceAsync.class, RedissonExecutorService.RESULT_OPTIONS);
        this.asyncScheduledServiceAtFixed = this.scheduledRemoteService.get(RemoteExecutorServiceAsync.class, RemoteInvocationOptions.defaults().noAck().noResult());
        this.idGenerator = options.getIdGenerator();
    }
    
    @Override
    public int getTaskCount() {
        return this.commandExecutor.get(this.getTaskCountAsync());
    }
    
    @Override
    public RFuture<Integer> getTaskCountAsync() {
        return this.commandExecutor.readAsync(this.getName(), LongCodec.INSTANCE, RedisCommands.GET_INTEGER, this.tasksCounterName);
    }
    
    @Override
    public boolean hasTask(final String taskId) {
        return this.commandExecutor.get(this.hasTaskAsync(taskId));
    }
    
    @Override
    public Set<String> getTaskIds() {
        return this.commandExecutor.get(this.getTaskIdsAsync());
    }
    
    @Override
    public RFuture<Set<String>> getTaskIdsAsync() {
        return this.commandExecutor.writeAsync(this.tasksName, StringCodec.INSTANCE, RedisCommands.HKEYS, this.tasksName);
    }
    
    @Override
    public RFuture<Boolean> hasTaskAsync(final String taskId) {
        return this.commandExecutor.writeAsync(this.tasksName, LongCodec.INSTANCE, RedisCommands.HEXISTS, this.tasksName, taskId);
    }
    
    @Override
    public int countActiveWorkers() {
        final String id = this.commandExecutor.getServiceManager().generateId();
        final int subscribers = (int)this.workersTopic.publish(id);
        if (subscribers == 0) {
            return 0;
        }
        final RSemaphore semaphore = this.redisson.getSemaphore(this.workersSemaphoreName + ":" + id);
        try {
            semaphore.tryAcquire(subscribers, 10L, TimeUnit.MINUTES);
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        final RAtomicLong atomicLong = this.redisson.getAtomicLong(this.workersCounterName + ":" + id);
        final long result = atomicLong.get();
        this.redisson.getKeys().delete(semaphore, atomicLong);
        return (int)result;
    }
    
    @Override
    public void registerWorkers(final int workers) {
        this.registerWorkers(WorkerOptions.defaults().workers(workers));
    }
    
    @Override
    public void registerWorkers(final WorkerOptions options) {
        if (options.getWorkers() == 0) {
            throw new IllegalArgumentException("workers amount can't be zero");
        }
        final QueueTransferTask task = new QueueTransferTask(this.commandExecutor.getServiceManager()) {
            @Override
            protected RTopic getTopic() {
                return RedissonTopic.createRaw(LongCodec.INSTANCE, RedissonExecutorService.this.commandExecutor, RedissonExecutorService.this.schedulerChannelName);
            }
            
            @Override
            protected RFuture<Long> pushTaskAsync() {
                return RedissonExecutorService.this.commandExecutor.evalWriteAsync(RedissonExecutorService.this.name, LongCodec.INSTANCE, RedisCommands.EVAL_LONG, "local expiredTaskIds = redis.call('zrangebyscore', KEYS[2], 0, ARGV[1], 'limit', 0, ARGV[2]); local retryInterval = redis.call('get', KEYS[4]);if #expiredTaskIds > 0 then redis.call('zrem', KEYS[2], unpack(expiredTaskIds));if retryInterval ~= false then local startTime = tonumber(ARGV[1]) + tonumber(retryInterval);for i = 1, #expiredTaskIds, 1 do local name = expiredTaskIds[i];local scheduledName = expiredTaskIds[i];if string.sub(scheduledName, 1, 3) ~= 'ff:' then scheduledName = 'ff:' .. scheduledName; else name = string.sub(name, 4, string.len(name)); end;redis.call('zadd', KEYS[2], startTime, scheduledName);local v = redis.call('zrange', KEYS[2], 0, 0); if v[1] == scheduledName then redis.call('publish', KEYS[3], startTime); end;if redis.call('linsert', KEYS[1], 'before', name, name) < 1 then redis.call('rpush', KEYS[1], name); else redis.call('lrem', KEYS[1], -1, name); end; end; else redis.call('rpush', KEYS[1], unpack(expiredTaskIds));end; end; local v = redis.call('zrange', KEYS[2], 0, 0, 'WITHSCORES'); if v[1] ~= nil then return v[2]; end return nil;", Arrays.asList(RedissonExecutorService.this.requestQueueName, RedissonExecutorService.this.schedulerQueueName, RedissonExecutorService.this.schedulerChannelName, RedissonExecutorService.this.tasksRetryIntervalName), System.currentTimeMillis(), 50);
            }
        };
        this.queueTransferService.schedule(this.getName(), task);
        final TasksRunnerService service = new TasksRunnerService(this.commandExecutor, this.redisson, this.codec, this.requestQueueName);
        service.setStatusName(this.statusName);
        service.setTasksCounterName(this.tasksCounterName);
        service.setTasksName(this.tasksName);
        service.setTerminationTopicName(this.terminationTopic.getChannelNames().get(0));
        service.setSchedulerChannelName(this.schedulerChannelName);
        service.setSchedulerQueueName(this.schedulerQueueName);
        service.setTasksExpirationTimeName(this.tasksExpirationTimeName);
        service.setTasksRetryIntervalName(this.tasksRetryIntervalName);
        if (options.getTasksInjector() != null) {
            service.setTasksInjector(options.getTasksInjector());
        }
        ExecutorService es = this.commandExecutor.getServiceManager().getExecutor();
        if (options.getExecutorService() != null) {
            es = options.getExecutorService();
        }
        this.remoteService.setListeners(options.getListeners());
        this.remoteService.setTaskTimeout(options.getTaskTimeout());
        this.remoteService.register(RemoteExecutorService.class, service, options.getWorkers(), es);
        this.workersGroupListenerId = this.workersTopic.addListener(String.class, new MessageListener<String>() {
            @Override
            public void onMessage(final CharSequence channel, final String id) {
                RedissonExecutorService.this.redisson.getAtomicLong(RedissonExecutorService.this.workersCounterName + ":" + id).getAndAdd(options.getWorkers());
                RedissonExecutorService.this.redisson.getSemaphore(RedissonExecutorService.this.workersSemaphoreName + ":" + id).release();
            }
        });
    }
    
    @Override
    public void registerWorkers(final int workers, final ExecutorService executor) {
        this.registerWorkers(WorkerOptions.defaults().workers(workers).executorService(executor));
    }
    
    @Override
    public void execute(final Runnable task) {
        this.check(task);
        final RemotePromise<Void> promise = (RemotePromise)this.asyncServiceWithoutResult.executeRunnable(this.createTaskParameters(task)).toCompletableFuture();
        this.syncExecute(promise);
    }
    
    @Override
    public void execute(final Runnable... tasks) {
        if (tasks.length == 0) {
            throw new NullPointerException("Tasks are not defined");
        }
        final TasksBatchService executorRemoteService = this.createBatchService();
        final RemoteExecutorServiceAsync asyncServiceWithoutResult = executorRemoteService.get(RemoteExecutorServiceAsync.class, RemoteInvocationOptions.defaults().noAck().noResult());
        for (final Runnable task : tasks) {
            this.check(task);
            asyncServiceWithoutResult.executeRunnable(this.createTaskParameters(task));
        }
        final List<Boolean> result = executorRemoteService.executeAdd();
        if (!result.get(0)) {
            throw new RejectedExecutionException("Tasks have been rejected. ExecutorService is in shutdown state");
        }
    }
    
    private TasksBatchService createBatchService() {
        final TasksBatchService executorRemoteService = new TasksBatchService(this.codec, this.getName(), this.commandExecutor, this.executorId);
        executorRemoteService.setTasksExpirationTimeName(this.tasksExpirationTimeName);
        executorRemoteService.setTerminationTopicName(this.terminationTopic.getChannelNames().get(0));
        executorRemoteService.setTasksCounterName(this.tasksCounterName);
        executorRemoteService.setStatusName(this.statusName);
        executorRemoteService.setTasksName(this.tasksName);
        executorRemoteService.setSchedulerChannelName(this.schedulerChannelName);
        executorRemoteService.setSchedulerQueueName(this.schedulerQueueName);
        executorRemoteService.setTasksRetryIntervalName(this.tasksRetryIntervalName);
        return executorRemoteService;
    }
    
    private byte[] encode(final Object task) {
        Injector.inject(task, null);
        ByteBuf buf = null;
        try {
            buf = this.codec.getValueEncoder().encode(task);
            final byte[] dst = new byte[buf.readableBytes()];
            buf.readBytes(dst);
            return dst;
        }
        catch (final IOException e) {
            throw new IllegalArgumentException(e);
        }
        finally {
            if (buf != null) {
                buf.release();
            }
        }
    }
    
    private ClassBody getClassBody(final Object task) {
        final Class<?> c = task.getClass();
        ClassBody result = this.class2body.get(c);
        if (result == null) {
            String className = c.getName();
            final String classAsPath = className.replace('.', '/') + ".class";
            InputStream classStream = c.getClassLoader().getResourceAsStream(classAsPath);
            byte[] lambdaBody = null;
            if (classStream == null) {
                final ByteArrayOutputStream os = new ByteArrayOutputStream();
                try {
                    final ObjectOutput oo = new ObjectOutputStream(os);
                    oo.writeObject(task);
                    oo.flush();
                    oo.close();
                }
                catch (final Exception e) {
                    throw new IllegalArgumentException("Unable to serialize lambda", e);
                }
                lambdaBody = os.toByteArray();
                SerializedLambda lambda;
                try {
                    final Method writeReplace = task.getClass().getDeclaredMethod("writeReplace", (Class<?>[])new Class[0]);
                    writeReplace.setAccessible(true);
                    lambda = (SerializedLambda)writeReplace.invoke(task, new Object[0]);
                }
                catch (final Exception ex) {
                    throw new IllegalArgumentException("Lambda should implement java.io.Serializable interface", ex);
                }
                className = lambda.getCapturingClass().replace('/', '.');
                classStream = task.getClass().getClassLoader().getResourceAsStream(lambda.getCapturingClass() + ".class");
            }
            byte[] classBody;
            try {
                final DataInputStream s = new DataInputStream(classStream);
                classBody = new byte[s.available()];
                s.readFully(classBody);
            }
            catch (final IOException e2) {
                throw new IllegalArgumentException(e2);
            }
            finally {
                try {
                    classStream.close();
                }
                catch (final IOException ex2) {}
            }
            result = new ClassBody(lambdaBody, classBody, className);
            this.class2body.put(c, result);
        }
        return result;
    }
    
    @Override
    public void deregisterWorkers() {
        this.queueTransferService.remove(this.getName());
        this.remoteService.deregister(RemoteExecutorService.class);
        if (this.workersGroupListenerId != 0) {
            this.workersTopic.removeListener(this.workersGroupListenerId);
        }
    }
    
    @Override
    public void shutdown() {
        this.deregisterWorkers();
        this.commandExecutor.get(this.commandExecutor.evalWriteAsync(this.getName(), LongCodec.INSTANCE, RedisCommands.EVAL_VOID, "if redis.call('exists', KEYS[2]) == 0 then if redis.call('get', KEYS[1]) == '0' or redis.call('exists', KEYS[1]) == 0 then redis.call('set', KEYS[2], ARGV[2]);redis.call('publish', KEYS[3], ARGV[2]);else redis.call('set', KEYS[2], ARGV[1]);end;end;", Arrays.asList(this.tasksCounterName, this.statusName, this.terminationTopic.getChannelNames().get(0), this.tasksRetryIntervalName), 1, 2));
    }
    
    @Override
    public String getName() {
        return this.commandExecutor.getServiceManager().getConfig().getNameMapper().unmap(this.name);
    }
    
    @Override
    public boolean delete() {
        return this.commandExecutor.get(this.deleteAsync());
    }
    
    @Override
    public RFuture<Boolean> deleteAsync() {
        final RFuture<Long> deleteFuture = this.redisson.getKeys().deleteAsync(this.requestQueueName, this.statusName, this.tasksCounterName, this.schedulerQueueName, this.tasksName, this.tasksRetryIntervalName);
        final CompletionStage<Boolean> f = deleteFuture.thenApply(res -> res > 0L);
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    @Override
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean isShutdown() {
        return this.checkState(1);
    }
    
    private boolean checkState(final int state) {
        return this.commandExecutor.get(this.commandExecutor.evalWriteAsync(this.getName(), this.codec, RedisCommands.EVAL_BOOLEAN, "if redis.call('exists', KEYS[1]) == 1 and tonumber(redis.call('get', KEYS[1])) >= tonumber(ARGV[1]) then return 1;end;return 0;", Arrays.asList(this.statusName), state));
    }
    
    @Override
    public boolean isTerminated() {
        return this.checkState(2);
    }
    
    @Override
    public boolean awaitTermination(final long timeout, final TimeUnit unit) throws InterruptedException {
        if (this.isTerminated()) {
            return true;
        }
        final CountDownLatch latch = new CountDownLatch(1);
        final MessageListener<Long> listener = new MessageListener<Long>() {
            @Override
            public void onMessage(final CharSequence channel, final Long msg) {
                if (msg == 2L) {
                    latch.countDown();
                }
            }
        };
        final int listenerId = this.terminationTopic.addListener(Long.class, listener);
        if (this.isTerminated()) {
            this.terminationTopic.removeListener(listenerId);
            return true;
        }
        final boolean res = latch.await(timeout, unit);
        this.terminationTopic.removeListener(listenerId);
        return res;
    }
    
    @Override
    public <T> RExecutorFuture<T> submit(final Callable<T> task) {
        final RemotePromise<T> promise = (RemotePromise)this.submitWithoutCheckAsync(this.idGenerator.generateId(), task).toCompletableFuture();
        this.syncExecute(promise);
        return this.createFuture(promise);
    }
    
    @Override
    public <T> RExecutorFuture<T> submit(final Callable<T> task, final long timeToLive, final TimeUnit timeUnit) {
        final RemotePromise<T> promise = (RemotePromise)this.submitWithoutCheckAsync(this.idGenerator.generateId(), task, Duration.ofMillis(timeUnit.toMillis(timeToLive))).toCompletableFuture();
        this.syncExecute(promise);
        return this.createFuture(promise);
    }
    
    @Override
    public <T> RExecutorFuture<T> submitAsync(final Callable<T> task, final long timeToLive, final TimeUnit timeUnit) {
        final RemotePromise<T> promise = (RemotePromise)this.submitWithoutCheckAsync(this.idGenerator.generateId(), task, Duration.ofMillis(timeUnit.toMillis(timeToLive))).toCompletableFuture();
        return this.createFuture(promise);
    }
    
    @Override
    public <T> RExecutorFuture<T> submitAsync(final Callable<T> task) {
        return this.submitWithoutCheckAsync(this.idGenerator.generateId(), task);
    }
    
    @Override
    public RExecutorBatchFuture submit(final Callable<?>... tasks) {
        if (tasks.length == 0) {
            throw new NullPointerException("Tasks are not defined");
        }
        final List<RExecutorFuture<?>> result = new ArrayList<RExecutorFuture<?>>();
        final TasksBatchService executorRemoteService = this.createBatchService();
        final RemoteExecutorServiceAsync asyncService = executorRemoteService.get(RemoteExecutorServiceAsync.class, RedissonExecutorService.RESULT_OPTIONS);
        for (final Callable<?> task : tasks) {
            this.check(task);
            final RemotePromise<?> promise = (RemotePromise)asyncService.executeCallable(this.createTaskParameters(task)).toCompletableFuture();
            final RedissonExecutorFuture<?> executorFuture = new RedissonExecutorFuture<Object>(promise);
            result.add(executorFuture);
        }
        final List<Boolean> addResult = executorRemoteService.executeAdd();
        if (!addResult.get(0)) {
            throw new RejectedExecutionException("Tasks have been rejected. ExecutorService is in shutdown state");
        }
        final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])result.stream().map((Function<? super Object, ?>)CompletionStage::toCompletableFuture).toArray(CompletableFuture[]::new));
        return new RedissonExecutorBatchFuture(future, result);
    }
    
    protected TaskParameters createTaskParameters(final Callable<?> task) {
        return this.createTaskParameters(this.idGenerator.generateId(), task);
    }
    
    protected TaskParameters createTaskParameters(final String taskId, final Callable<?> task) {
        final ClassBody classBody = this.getClassBody(task);
        final byte[] state = this.encode(task);
        final String id = taskId;
        return new TaskParameters(id, classBody.getClazzName(), classBody.getClazz(), classBody.getLambda(), state);
    }
    
    protected TaskParameters createTaskParameters(final Runnable task) {
        return this.createTaskParameters(this.idGenerator.generateId(), task);
    }
    
    protected TaskParameters createTaskParameters(final String taskId, final Runnable task) {
        final ClassBody classBody = this.getClassBody(task);
        final byte[] state = this.encode(task);
        final String id = taskId;
        return new TaskParameters(id, classBody.getClazzName(), classBody.getClazz(), classBody.getLambda(), state);
    }
    
    @Override
    public RExecutorBatchFuture submitAsync(final Callable<?>... tasks) {
        if (tasks.length == 0) {
            throw new NullPointerException("Tasks are not defined");
        }
        final TasksBatchService executorRemoteService = this.createBatchService();
        final RemoteExecutorServiceAsync asyncService = executorRemoteService.get(RemoteExecutorServiceAsync.class, RedissonExecutorService.RESULT_OPTIONS);
        final List<RExecutorFuture<?>> result = new ArrayList<RExecutorFuture<?>>();
        for (final Callable<?> task : tasks) {
            this.check(task);
            final RemotePromise<?> promise = (RemotePromise)asyncService.executeCallable(this.createTaskParameters(task)).toCompletableFuture();
            final RedissonExecutorFuture<?> executorFuture = new RedissonExecutorFuture<Object>(promise);
            result.add(executorFuture);
        }
        executorRemoteService.executeAddAsync().whenComplete((res, e) -> {
            if (e != null) {
                result.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final RExecutorFuture<?> executorFuture2 = iterator.next();
                    executorFuture2.toCompletableFuture().completeExceptionally(e);
                }
                return;
            }
            else {
                res.iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final Boolean bool = iterator2.next();
                    if (!bool) {
                        final RejectedExecutionException ex = new RejectedExecutionException("Task rejected. ExecutorService is in shutdown state");
                        result.iterator();
                        final Iterator iterator3;
                        while (iterator3.hasNext()) {
                            final RExecutorFuture<?> executorFuture3 = iterator3.next();
                            executorFuture3.toCompletableFuture().completeExceptionally(ex);
                        }
                        break;
                    }
                }
                return;
            }
        });
        final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])result.stream().map((Function<? super Object, ?>)CompletionStage::toCompletableFuture).toArray(CompletableFuture[]::new));
        return new RedissonExecutorBatchFuture(future, result);
    }
    
    private <T> void addListener(final RemotePromise<T> result) {
        result.getAddFuture().whenComplete((res, e) -> {
            if (e != null) {
                result.toCompletableFuture().completeExceptionally(e);
            }
            else if (!res) {
                result.toCompletableFuture().completeExceptionally(new RejectedExecutionException("Task rejected. ExecutorService is in shutdown state"));
            }
        });
    }
    
    private void check(final Object task) {
        if (task == null) {
            throw new NullPointerException("Task is not defined");
        }
        if (task.getClass().isAnonymousClass()) {
            throw new IllegalArgumentException("Task can't be created using anonymous class");
        }
        if (task.getClass().isMemberClass() && !Modifier.isStatic(task.getClass().getModifiers())) {
            throw new IllegalArgumentException("Task class is an inner class and it should be static");
        }
    }
    
    private <T> RedissonScheduledFuture<T> syncExecute(final RedissonScheduledFuture<T> future) {
        final RemotePromise<?> rp = future.getInnerPromise();
        this.syncExecute(rp);
        return future;
    }
    
    private <T> void syncExecute(final RemotePromise<T> promise) {
        final CompletableFuture<Boolean> addFuture = promise.getAddFuture();
        try {
            final Boolean res = addFuture.join();
            if (!res) {
                throw new RejectedExecutionException("Task rejected. ExecutorService is in shutdown state");
            }
        }
        catch (final CompletionException e) {
            throw (RuntimeException)e.getCause();
        }
    }
    
    @Override
    public <T> RExecutorFuture<T> submit(final Runnable task, final T result) {
        final RemotePromise<T> future = (RemotePromise)this.submit(task).toCompletableFuture();
        final CompletableFuture<T> f = future.thenApply(res -> result);
        return new RedissonExecutorFuture<T>(f, future.getRequestId());
    }
    
    @Override
    public RExecutorBatchFuture submit(final Runnable... tasks) {
        if (tasks.length == 0) {
            throw new NullPointerException("Tasks are not defined");
        }
        final List<RExecutorFuture<?>> result = new ArrayList<RExecutorFuture<?>>();
        final TasksBatchService executorRemoteService = this.createBatchService();
        final RemoteExecutorServiceAsync asyncService = executorRemoteService.get(RemoteExecutorServiceAsync.class, RedissonExecutorService.RESULT_OPTIONS);
        for (final Runnable task : tasks) {
            this.check(task);
            final RemotePromise<Void> promise = (RemotePromise)asyncService.executeRunnable(this.createTaskParameters(task)).toCompletableFuture();
            final RedissonExecutorFuture<Void> executorFuture = new RedissonExecutorFuture<Void>(promise);
            result.add(executorFuture);
        }
        final List<Boolean> addResult = executorRemoteService.executeAdd();
        if (!addResult.get(0)) {
            throw new RejectedExecutionException("Tasks have been rejected. ExecutorService is in shutdown state");
        }
        final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])result.stream().map((Function<? super Object, ?>)CompletionStage::toCompletableFuture).toArray(CompletableFuture[]::new));
        return new RedissonExecutorBatchFuture(future, result);
    }
    
    @Override
    public RExecutorBatchFuture submitAsync(final Runnable... tasks) {
        if (tasks.length == 0) {
            throw new NullPointerException("Tasks are not defined");
        }
        final TasksBatchService executorRemoteService = this.createBatchService();
        final RemoteExecutorServiceAsync asyncService = executorRemoteService.get(RemoteExecutorServiceAsync.class, RedissonExecutorService.RESULT_OPTIONS);
        final List<RExecutorFuture<?>> result = new ArrayList<RExecutorFuture<?>>();
        for (final Runnable task : tasks) {
            this.check(task);
            final RemotePromise<Void> promise = (RemotePromise)asyncService.executeRunnable(this.createTaskParameters(task)).toCompletableFuture();
            final RedissonExecutorFuture<Void> executorFuture = new RedissonExecutorFuture<Void>(promise);
            result.add(executorFuture);
        }
        executorRemoteService.executeAddAsync().whenComplete((res, e) -> {
            if (e != null) {
                result.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final RExecutorFuture<?> executorFuture2 = iterator.next();
                    executorFuture2.toCompletableFuture().completeExceptionally(e);
                }
                return;
            }
            else {
                res.iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final Boolean bool = iterator2.next();
                    if (!bool) {
                        final RejectedExecutionException ex = new RejectedExecutionException("Task rejected. ExecutorService is in shutdown state");
                        result.iterator();
                        final Iterator iterator3;
                        while (iterator3.hasNext()) {
                            final RExecutorFuture<?> executorFuture3 = iterator3.next();
                            executorFuture3.toCompletableFuture().completeExceptionally(ex);
                        }
                        break;
                    }
                }
                return;
            }
        });
        final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])result.stream().map((Function<? super Object, ?>)CompletionStage::toCompletableFuture).toArray(CompletableFuture[]::new));
        return new RedissonExecutorBatchFuture(future, result);
    }
    
    @Override
    public RExecutorFuture<?> submit(final Runnable task) {
        final RemotePromise<Void> promise = (RemotePromise)this.submitWithoutCheckAsync(this.idGenerator.generateId(), task).toCompletableFuture();
        this.syncExecute(promise);
        return this.createFuture((RemotePromise<?>)promise);
    }
    
    @Override
    public RExecutorFuture<?> submit(final Runnable task, final long timeToLive, final TimeUnit timeUnit) {
        final RemotePromise<Void> promise = (RemotePromise)this.submitWithoutCheckAsync(this.idGenerator.generateId(), task, Duration.ofMillis(timeUnit.toMillis(timeToLive))).toCompletableFuture();
        this.syncExecute(promise);
        return this.createFuture((RemotePromise<?>)promise);
    }
    
    @Override
    public RExecutorFuture<?> submitAsync(final Runnable task, final long timeToLive, final TimeUnit timeUnit) {
        return this.submitWithoutCheckAsync(this.idGenerator.generateId(), task, Duration.ofMillis(timeUnit.toMillis(timeToLive)));
    }
    
    @Override
    public RExecutorFuture<?> submitAsync(final Runnable task) {
        return this.submitWithoutCheckAsync(this.idGenerator.generateId(), task);
    }
    
    private void cancelResponseHandling(final String requestId) {
        this.responses.computeIfPresent(this.responseQueueName, (key, entry) -> {
            final List<ResponseEntry.Result> list = entry.getResponses().remove(requestId);
            if (list != null) {
                list.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final ResponseEntry.Result result = iterator.next();
                    result.cancelResponseTimeout();
                }
            }
            if (entry.getResponses().isEmpty()) {
                return null;
            }
            else {
                return (ResponseEntry)(ResponseEntry)entry;
            }
        });
    }
    
    @Override
    public RScheduledFuture<?> schedule(final Runnable task, final long delay, final TimeUnit unit) {
        return this.schedule(task, delay, unit, 0L, unit);
    }
    
    private <T> RExecutorFuture<T> createFuture(final RemotePromise<T> promise) {
        final RExecutorFuture<T> f = new RedissonExecutorFuture<T>(promise);
        this.storeReference(f, promise.getRequestId());
        return f;
    }
    
    private <T> RScheduledFuture<T> createFuture(final RemotePromise<T> promise, final long scheduledExecutionTime) {
        final RedissonScheduledFuture<T> f = new RedissonScheduledFuture<T>(promise, scheduledExecutionTime);
        this.storeReference(f, promise.getRequestId());
        return f;
    }
    
    private void storeReference(final RExecutorFuture<?> future, final String requestId) {
        while (true) {
            final RedissonExecutorFutureReference r = (RedissonExecutorFutureReference)this.referenceDueue.poll();
            if (r == null) {
                break;
            }
            this.references.remove(r);
            if (r.getPromise().getNumberOfDependents() != 0) {
                continue;
            }
            this.cancelResponseHandling(r.getRequestId());
        }
        final CompletableFuture<?> promise = ((CompletableFutureWrapper)future).toCompletableFuture();
        final RedissonExecutorFutureReference reference = new RedissonExecutorFutureReference(requestId, future, this.referenceDueue, promise);
        this.references.add(reference);
    }
    
    @Override
    public RScheduledFuture<?> scheduleAsync(final Runnable task, final long delay, final TimeUnit unit) {
        return this.scheduleAsync(task, delay, unit, 0L, unit);
    }
    
    @Override
    public <V> RScheduledFuture<V> schedule(final Callable<V> task, final long delay, final TimeUnit unit) {
        return this.schedule(task, delay, unit, 0L, unit);
    }
    
    @Override
    public <V> RScheduledFuture<V> scheduleAsync(final Callable<V> task, final long delay, final TimeUnit unit) {
        return this.scheduleWithoutCheckAsync(this.idGenerator.generateId(), task, Duration.ofMillis(unit.toMillis(delay)), Duration.ZERO);
    }
    
    @Override
    public RScheduledFuture<?> schedule(final Runnable command, final long delay, final TimeUnit unit, final long ttl, final TimeUnit ttlUnit) {
        final RedissonScheduledFuture<?> future = (RedissonScheduledFuture)this.scheduleWithoutCheckAsync(this.idGenerator.generateId(), command, Duration.ofMillis(unit.toMillis(delay)), Duration.ofMillis(ttlUnit.toMillis(ttl)));
        return this.syncExecute(future);
    }
    
    @Override
    public RScheduledFuture<?> scheduleAsync(final Runnable task, final long delay, final TimeUnit unit, final long timeToLive, final TimeUnit ttlUnit) {
        return this.scheduleWithoutCheckAsync(this.idGenerator.generateId(), task, Duration.ofMillis(unit.toMillis(delay)), Duration.ofMillis(ttlUnit.toMillis(timeToLive)));
    }
    
    @Override
    public <V> RScheduledFuture<V> schedule(final Callable<V> callable, final long delay, final TimeUnit unit, final long timeToLive, final TimeUnit ttlUnit) {
        final RedissonScheduledFuture<V> future = (RedissonScheduledFuture)this.scheduleWithoutCheckAsync(this.idGenerator.generateId(), callable, Duration.ofMillis(unit.toMillis(delay)), Duration.ofMillis(ttlUnit.toMillis(timeToLive)));
        return this.syncExecute(future);
    }
    
    @Override
    public <V> RScheduledFuture<V> scheduleAsync(final Callable<V> task, final long delay, final TimeUnit unit, final long timeToLive, final TimeUnit ttlUnit) {
        return this.scheduleWithoutCheckAsync(this.idGenerator.generateId(), task, Duration.ofMillis(unit.toMillis(delay)), Duration.ofMillis(ttlUnit.toMillis(timeToLive)));
    }
    
    private ScheduledParameters createScheduledParameters(final String id, final Duration timeToLive, final ClassBody classBody, final byte[] state, final long startTime) {
        final ScheduledParameters params = new ScheduledParameters(id, classBody.getClazzName(), classBody.getClazz(), classBody.getLambda(), state, startTime);
        if (timeToLive.toMillis() > 0L) {
            params.setTtl(timeToLive.toMillis());
        }
        return params;
    }
    
    @Override
    public RScheduledFuture<?> scheduleAtFixedRate(final Runnable task, final long initialDelay, final long period, final TimeUnit unit) {
        final RedissonScheduledFuture<?> future = (RedissonScheduledFuture)this.scheduleWithoutCheckAtFixedRateAsync(this.idGenerator.generateId(), task, Duration.ofMillis(unit.toMillis(initialDelay)), Duration.ofMillis(unit.toMillis(period)));
        return this.syncExecute(future);
    }
    
    @Override
    public RScheduledFuture<?> scheduleAtFixedRateAsync(final Runnable task, final long initialDelay, final long period, final TimeUnit unit) {
        return this.scheduleWithoutCheckAtFixedRateAsync(this.idGenerator.generateId(), task, Duration.ofMillis(unit.toMillis(initialDelay)), Duration.ofMillis(unit.toMillis(period)));
    }
    
    @Override
    public RScheduledFuture<?> schedule(final Runnable task, final CronSchedule cronSchedule) {
        final RedissonScheduledFuture<?> future = (RedissonScheduledFuture)this.scheduleWithoutCheckAsync(this.idGenerator.generateId(), task, cronSchedule);
        return this.syncExecute(future);
    }
    
    @Override
    public RScheduledFuture<?> scheduleAsync(final Runnable task, final CronSchedule cronSchedule) {
        return this.scheduleWithoutCheckAsync(this.idGenerator.generateId(), task, cronSchedule);
    }
    
    @Override
    public RScheduledFuture<?> scheduleWithFixedDelay(final Runnable task, final long initialDelay, final long delay, final TimeUnit unit) {
        final RedissonScheduledFuture<?> future = (RedissonScheduledFuture)this.scheduleWithoutCheckWithFixedDelayAsync(this.idGenerator.generateId(), task, Duration.ofMillis(unit.toMillis(initialDelay)), Duration.ofMillis(unit.toMillis(delay)));
        return this.syncExecute(future);
    }
    
    @Override
    public RScheduledFuture<?> scheduleWithFixedDelayAsync(final Runnable task, final long initialDelay, final long delay, final TimeUnit unit) {
        return this.scheduleWithoutCheckWithFixedDelayAsync(this.idGenerator.generateId(), task, Duration.ofMillis(unit.toMillis(initialDelay)), Duration.ofMillis(unit.toMillis(delay)));
    }
    
    @Override
    public Boolean cancelTask(final String taskId) {
        return this.commandExecutor.get(this.cancelTaskAsync(taskId));
    }
    
    @Override
    public RFuture<Boolean> cancelTaskAsync(final String taskId) {
        return this.scheduledRemoteService.cancelExecutionAsync(taskId);
    }
    
    private <T> T poll(final List<CompletableFuture<?>> futures, final long timeout, final TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        final CompletableFuture<Object> future = CompletableFuture.anyOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        try {
            if (timeout == -1L) {
                return (T)future.get();
            }
            return (T)future.get(timeout, timeUnit);
        }
        catch (final ExecutionException e) {
            throw this.commandExecutor.convertException(e);
        }
    }
    
    @Override
    public <T> T invokeAny(final Collection<? extends Callable<T>> tasks) throws InterruptedException, ExecutionException {
        try {
            return this.invokeAny(tasks, -1L, (TimeUnit)null);
        }
        catch (final TimeoutException cannotHappen) {
            return null;
        }
    }
    
    @Override
    public <T> T invokeAny(final Collection<? extends Callable<T>> tasks, final long timeout, final TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        if (tasks == null) {
            throw new NullPointerException();
        }
        final List<CompletableFuture<?>> futures = new ArrayList<CompletableFuture<?>>();
        for (final Callable<T> callable : tasks) {
            final RExecutorFuture<T> future = this.submit(callable);
            futures.add(future.toCompletableFuture());
        }
        final T result = this.poll(futures, timeout, unit);
        for (final CompletableFuture<?> f : futures) {
            f.cancel(true);
        }
        return result;
    }
    
    @Override
    public <T> List<Future<T>> invokeAll(final Collection<? extends Callable<T>> tasks) throws InterruptedException {
        if (tasks == null) {
            throw new NullPointerException();
        }
        final RExecutorBatchFuture future = this.submit((Callable<?>[])tasks.toArray(new Callable[0]));
        try {
            future.toCompletableFuture().join();
        }
        catch (final Exception ex) {}
        final List<?> futures = future.getTaskFutures();
        return (List<Future<T>>)futures;
    }
    
    @Override
    public <T> List<Future<T>> invokeAll(final Collection<? extends Callable<T>> tasks, final long timeout, final TimeUnit unit) throws InterruptedException {
        if (tasks == null || unit == null) {
            throw new NullPointerException();
        }
        final RExecutorBatchFuture future = this.submit((Callable<?>[])tasks.toArray(new Callable[0]));
        try {
            future.toCompletableFuture().get(timeout, unit);
        }
        catch (final ExecutionException e) {
            RedissonExecutorService.LOGGER.error(e.getMessage(), (Throwable)e);
        }
        catch (final TimeoutException | CancellationException ex) {}
        final List<?> futures = future.getTaskFutures();
        return (List<Future<T>>)futures;
    }
    
    @Override
    public <T> RExecutorFuture<T> submit(final String id, final Callable<T> task) {
        final RemotePromise<T> promise = (RemotePromise)this.submitAsync(id, (Callable<Object>)task).toCompletableFuture();
        this.syncExecute(promise);
        return this.createFuture(promise);
    }
    
    @Override
    public <T> RExecutorFuture<T> submitAsync(final String id, final Callable<T> task) {
        return this.executeWithCheckAsync(id, task, () -> {
            final TaskParameters params = this.createTaskParameters(id, task);
            return this.asyncService.executeCallable(params);
        });
    }
    
    private <T> RExecutorFuture<T> submitWithoutCheckAsync(final String id, final Callable<T> task) {
        this.check(task);
        final TaskParameters params = this.createTaskParameters(id, task);
        final RemotePromise<T> result = (RemotePromise)this.asyncService.executeCallable(params).toCompletableFuture();
        this.addListener(result);
        return this.createFuture(result);
    }
    
    @Override
    public <T> RExecutorFuture<T> submit(final String id, final Callable<T> task, final Duration timeToLive) {
        final RemotePromise<T> promise = (RemotePromise)this.submitAsync(id, (Callable<Object>)task, timeToLive).toCompletableFuture();
        this.syncExecute(promise);
        return this.createFuture(promise);
    }
    
    @Override
    public <T> RExecutorFuture<T> submitAsync(final String id, final Callable<T> task, final Duration timeToLive) {
        return this.executeWithCheckAsync(id, task, () -> {
            final TaskParameters taskParameters = this.createTaskParameters(id, task);
            taskParameters.setTtl(timeToLive.toMillis());
            return this.asyncService.executeCallable(taskParameters);
        });
    }
    
    private <T> RExecutorFuture<T> submitWithoutCheckAsync(final String id, final Callable<T> task, final Duration timeToLive) {
        this.check(task);
        final TaskParameters taskParameters = this.createTaskParameters(id, task);
        taskParameters.setTtl(timeToLive.toMillis());
        final RemotePromise<T> result = (RemotePromise)this.asyncService.executeCallable(taskParameters).toCompletableFuture();
        this.addListener(result);
        return this.createFuture(result);
    }
    
    @Override
    public RExecutorFuture<?> submit(final String id, final Runnable task, final Duration timeToLive) {
        final RemotePromise<Void> promise = (RemotePromise)this.submitAsync(id, task, timeToLive).toCompletableFuture();
        this.syncExecute(promise);
        return this.createFuture((RemotePromise<?>)promise);
    }
    
    @Override
    public RExecutorFuture<?> submitAsync(final String id, final Runnable task, final Duration timeToLive) {
        return this.executeWithCheckAsync(id, task, () -> {
            final TaskParameters taskParameters = this.createTaskParameters(id, task);
            taskParameters.setTtl(timeToLive.toMillis());
            return this.asyncService.executeRunnable(taskParameters);
        });
    }
    
    private RExecutorFuture<?> submitWithoutCheckAsync(final String id, final Runnable task, final Duration timeToLive) {
        this.check(task);
        final TaskParameters taskParameters = this.createTaskParameters(id, task);
        taskParameters.setTtl(timeToLive.toMillis());
        final RemotePromise<Void> result = (RemotePromise)this.asyncService.executeRunnable(taskParameters).toCompletableFuture();
        this.addListener(result);
        return this.createFuture((RemotePromise<?>)result);
    }
    
    @Override
    public RExecutorFuture<?> submit(final String id, final Runnable task) {
        final RemotePromise<Void> promise = (RemotePromise)this.submitAsync(id, task).toCompletableFuture();
        this.syncExecute(promise);
        return this.createFuture((RemotePromise<?>)promise);
    }
    
    @Override
    public RExecutorFuture<?> submitAsync(final String id, final Runnable task) {
        return this.executeWithCheckAsync(id, task, () -> {
            final TaskParameters params = this.createTaskParameters(id, task);
            return this.asyncService.executeRunnable(params);
        });
    }
    
    private <T> RScheduledFuture<T> executeWithCheckAsync(final String id, final Object task, final long starTime, final Supplier<RFuture<T>> function) {
        final RemotePromise<T> f = this.executeWithCheck(id, task, function);
        return this.createFuture(f, starTime);
    }
    
    private <T> RExecutorFuture<T> executeWithCheckAsync(final String id, final Object task, final Supplier<RFuture<T>> function) {
        final RemotePromise<T> f = this.executeWithCheck(id, task, function);
        return this.createFuture(f);
    }
    
    private <T> RemotePromise<T> executeWithCheck(final String id, final Object task, final Supplier<RFuture<T>> function) {
        this.check(task);
        final MasterSlaveServersConfig config = this.commandExecutor.getServiceManager().getConfig();
        int timeout = (config.getTimeout() + config.getRetryInterval()) * config.getRetryAttempts();
        timeout = Math.max(timeout, 1);
        final String taskName = this.tasksLatchName + ":" + id;
        final RFuture<Boolean> r = this.commandExecutor.evalWriteNoRetryAsync(this.getName(), LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('hexists', KEYS[1], ARGV[2]) == 0 then if redis.call('set', KEYS[2], 1, 'NX', 'PX', ARGV[1]) ~= nil then return 0; end;end;return 1; ", Arrays.asList(this.tasksName, taskName), timeout, id);
        final AtomicReference<RemotePromise<T>> ref = new AtomicReference<RemotePromise<T>>();
        final RemotePromise<T> promise = new RemotePromise<T>(id) {
            @Override
            public boolean cancel(final boolean mayInterruptIfRunning) {
                if (ref.get() != null) {
                    return ref.get().cancel(mayInterruptIfRunning);
                }
                return super.cancel(mayInterruptIfRunning);
            }
        };
        final CompletableFuture<Boolean> addFuture = new CompletableFuture<Boolean>();
        promise.setAddFuture(addFuture);
        r.whenComplete((v, e) -> {
            if (e != null) {
                addFuture.completeExceptionally(e);
                promise.completeExceptionally(e);
                return;
            }
            else if (v) {
                new IllegalArgumentException("Duplicated id: '" + id + "' is not allowed");
                final IllegalArgumentException ex;
                addFuture.completeExceptionally(ex);
                return;
            }
            else {
                final RemotePromise<Object> result = (RemotePromise)function.get().toCompletableFuture();
                this.addListener(result);
                ref.set(result);
                this.commandExecutor.getServiceManager().transfer(result, promise);
                this.commandExecutor.getServiceManager().transfer(result.getAddFuture(), addFuture);
                return;
            }
        });
        return promise;
    }
    
    private RExecutorFuture<?> submitWithoutCheckAsync(final String id, final Runnable task) {
        this.check(task);
        final RemotePromise<Void> result = (RemotePromise)this.asyncService.executeRunnable(this.createTaskParameters(id, task)).toCompletableFuture();
        this.addListener(result);
        return this.createFuture((RemotePromise<?>)result);
    }
    
    @Override
    public RScheduledFuture<?> schedule(final String id, final Runnable command, final Duration delay) {
        final RedissonScheduledFuture<?> future = (RedissonScheduledFuture)this.scheduleAsync(id, command, delay);
        return this.syncExecute(future);
    }
    
    @Override
    public RScheduledFuture<?> scheduleAsync(final String id, final Runnable task, final Duration delay) {
        return this.scheduleAsync(id, task, delay, Duration.ZERO);
    }
    
    @Override
    public RScheduledFuture<?> schedule(final String id, final Runnable command, final Duration delay, final Duration timeToLive) {
        final RedissonScheduledFuture<?> future = (RedissonScheduledFuture)this.scheduleAsync(id, command, delay, timeToLive);
        return this.syncExecute(future);
    }
    
    @Override
    public RScheduledFuture<?> scheduleAsync(final String id, final Runnable task, final Duration delay, final Duration timeToLive) {
        final long startTime = System.currentTimeMillis() + delay.toMillis();
        return this.executeWithCheckAsync(id, task, startTime, () -> {
            final ClassBody classBody = this.getClassBody(task);
            final byte[] state = this.encode(task);
            final ScheduledParameters params = this.createScheduledParameters(id, timeToLive, classBody, state, startTime);
            return this.asyncScheduledService.scheduleRunnable(params);
        });
    }
    
    private RScheduledFuture<?> scheduleWithoutCheckAsync(final String id, final Runnable task, final Duration delay, final Duration timeToLive) {
        this.check(task);
        final ClassBody classBody = this.getClassBody(task);
        final byte[] state = this.encode(task);
        final long startTime = System.currentTimeMillis() + delay.toMillis();
        final ScheduledParameters params = this.createScheduledParameters(id, timeToLive, classBody, state, startTime);
        final RemotePromise<Void> result = (RemotePromise)this.asyncScheduledService.scheduleRunnable(params).toCompletableFuture();
        this.addListener(result);
        return this.createFuture((RemotePromise<?>)result, startTime);
    }
    
    @Override
    public <V> RScheduledFuture<V> schedule(final String id, final Callable<V> callable, final Duration delay) {
        final RedissonScheduledFuture<V> future = (RedissonScheduledFuture)this.scheduleAsync(id, (Callable<Object>)callable, delay);
        return this.syncExecute(future);
    }
    
    @Override
    public <V> RScheduledFuture<V> scheduleAsync(final String id, final Callable<V> task, final Duration delay) {
        return this.scheduleAsync(id, task, delay, Duration.ZERO);
    }
    
    @Override
    public <V> RScheduledFuture<V> schedule(final String id, final Callable<V> callable, final Duration delay, final Duration timeToLive) {
        final RedissonScheduledFuture<V> future = (RedissonScheduledFuture)this.scheduleAsync(id, (Callable<Object>)callable, delay, timeToLive);
        return this.syncExecute(future);
    }
    
    @Override
    public <V> RScheduledFuture<V> scheduleAsync(final String id, final Callable<V> task, final Duration delay, final Duration timeToLive) {
        final long startTime = System.currentTimeMillis() + delay.toMillis();
        return this.executeWithCheckAsync(id, task, startTime, () -> {
            final ClassBody classBody = this.getClassBody(task);
            final byte[] state = this.encode(task);
            final ScheduledParameters params = this.createScheduledParameters(id, timeToLive, classBody, state, startTime);
            return this.asyncScheduledService.scheduleCallable(params);
        });
    }
    
    private <V> RScheduledFuture<V> scheduleWithoutCheckAsync(final String id, final Callable<V> task, final Duration delay, final Duration timeToLive) {
        this.check(task);
        final ClassBody classBody = this.getClassBody(task);
        final byte[] state = this.encode(task);
        final long startTime = System.currentTimeMillis() + delay.toMillis();
        final ScheduledParameters params = this.createScheduledParameters(id, timeToLive, classBody, state, startTime);
        final RemotePromise<V> result = (RemotePromise)this.asyncScheduledService.scheduleCallable(params).toCompletableFuture();
        this.addListener(result);
        return this.createFuture(result, startTime);
    }
    
    @Override
    public RScheduledFuture<?> scheduleAtFixedRate(final String id, final Runnable command, final Duration initialDelay, final Duration period) {
        final RedissonScheduledFuture<?> future = (RedissonScheduledFuture)this.scheduleAtFixedRateAsync(id, command, initialDelay, period);
        return this.syncExecute(future);
    }
    
    @Override
    public RScheduledFuture<?> scheduleAtFixedRateAsync(final String id, final Runnable task, final Duration initialDelay, final Duration period) {
        final long startTime = System.currentTimeMillis() + initialDelay.toMillis();
        return this.executeWithCheckAsync(id, task, startTime, () -> {
            final ClassBody classBody = this.getClassBody(task);
            final byte[] state = this.encode(task);
            final ScheduledAtFixedRateParameters params = new ScheduledAtFixedRateParameters(id);
            params.setClassName(classBody.getClazzName());
            params.setClassBody(classBody.getClazz());
            params.setLambdaBody(classBody.getLambda());
            params.setState(state);
            params.setStartTime(startTime);
            params.setPeriod(period.toMillis());
            params.setExecutorId(this.executorId);
            return this.asyncScheduledServiceAtFixed.scheduleAtFixedRate(params);
        });
    }
    
    private RScheduledFuture<?> scheduleWithoutCheckAtFixedRateAsync(final String id, final Runnable task, final Duration initialDelay, final Duration period) {
        this.check(task);
        final ClassBody classBody = this.getClassBody(task);
        final byte[] state = this.encode(task);
        final long startTime = System.currentTimeMillis() + initialDelay.toMillis();
        final String taskId = id;
        final ScheduledAtFixedRateParameters params = new ScheduledAtFixedRateParameters(taskId);
        params.setClassName(classBody.getClazzName());
        params.setClassBody(classBody.getClazz());
        params.setLambdaBody(classBody.getLambda());
        params.setState(state);
        params.setStartTime(startTime);
        params.setPeriod(period.toMillis());
        params.setExecutorId(this.executorId);
        final RemotePromise<Void> result = (RemotePromise)this.asyncScheduledServiceAtFixed.scheduleAtFixedRate(params).toCompletableFuture();
        this.addListener(result);
        return this.createFuture((RemotePromise<?>)result, startTime);
    }
    
    @Override
    public RScheduledFuture<?> scheduleWithFixedDelay(final String id, final Runnable command, final Duration initialDelay, final Duration delay) {
        final RedissonScheduledFuture<?> future = (RedissonScheduledFuture)this.scheduleWithFixedDelayAsync(id, command, initialDelay, delay);
        return this.syncExecute(future);
    }
    
    @Override
    public RScheduledFuture<?> scheduleWithFixedDelayAsync(final String id, final Runnable task, final Duration initialDelay, final Duration delay) {
        final long startTime = System.currentTimeMillis() + initialDelay.toMillis();
        return this.executeWithCheckAsync(id, task, startTime, () -> {
            final ClassBody classBody = this.getClassBody(task);
            final byte[] state = this.encode(task);
            final ScheduledWithFixedDelayParameters params = new ScheduledWithFixedDelayParameters(id);
            params.setClassName(classBody.getClazzName());
            params.setClassBody(classBody.getClazz());
            params.setLambdaBody(classBody.getLambda());
            params.setState(state);
            params.setStartTime(startTime);
            params.setDelay(delay.toMillis());
            params.setExecutorId(this.executorId);
            return this.asyncScheduledServiceAtFixed.scheduleWithFixedDelay(params);
        });
    }
    
    private RScheduledFuture<?> scheduleWithoutCheckWithFixedDelayAsync(final String id, final Runnable task, final Duration initialDelay, final Duration delay) {
        this.check(task);
        final ClassBody classBody = this.getClassBody(task);
        final byte[] state = this.encode(task);
        final long startTime = System.currentTimeMillis() + initialDelay.toMillis();
        final ScheduledWithFixedDelayParameters params = new ScheduledWithFixedDelayParameters(id);
        params.setClassName(classBody.getClazzName());
        params.setClassBody(classBody.getClazz());
        params.setLambdaBody(classBody.getLambda());
        params.setState(state);
        params.setStartTime(startTime);
        params.setDelay(delay.toMillis());
        params.setExecutorId(this.executorId);
        final RemotePromise<Void> result = (RemotePromise)this.asyncScheduledServiceAtFixed.scheduleWithFixedDelay(params).toCompletableFuture();
        this.addListener(result);
        return this.createFuture((RemotePromise<?>)result, startTime);
    }
    
    @Override
    public RScheduledFuture<?> schedule(final String id, final Runnable task, final CronSchedule cronSchedule) {
        final RedissonScheduledFuture<?> future = (RedissonScheduledFuture)this.scheduleAsync(id, task, cronSchedule);
        return this.syncExecute(future);
    }
    
    @Override
    public RScheduledFuture<?> scheduleAsync(final String id, final Runnable task, final CronSchedule cronSchedule) {
        final ClassBody classBody = this.getClassBody(task);
        final byte[] state = this.encode(task);
        final Date startDate = cronSchedule.getExpression().getNextValidTimeAfter(new Date());
        if (startDate == null) {
            throw new IllegalArgumentException("Wrong cron expression! Unable to calculate start date");
        }
        final long startTime = startDate.getTime();
        final RemotePromise<Void> r = this.executeWithCheck(id, task, () -> {
            final ScheduledCronExpressionParameters params = new ScheduledCronExpressionParameters(id);
            params.setClassName(classBody.getClazzName());
            params.setClassBody(classBody.getClazz());
            params.setLambdaBody(classBody.getLambda());
            params.setState(state);
            params.setStartTime(startTime);
            params.setCronExpression(cronSchedule.getExpression().getCronExpression());
            params.setTimezone(cronSchedule.getZoneId().toString());
            params.setExecutorId(this.executorId);
            return this.asyncScheduledServiceAtFixed.schedule(params);
        });
        final RedissonScheduledFuture<Void> f = new RedissonScheduledFuture<Void>(r, startTime) {
            @Override
            public long getDelay(final TimeUnit unit) {
                return unit.convert(startDate.getTime() - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
            }
        };
        this.storeReference(f, r.getRequestId());
        return f;
    }
    
    private RScheduledFuture<?> scheduleWithoutCheckAsync(final String id, final Runnable task, final CronSchedule cronSchedule) {
        this.check(task);
        final ClassBody classBody = this.getClassBody(task);
        final byte[] state = this.encode(task);
        final Date startDate = cronSchedule.getExpression().getNextValidTimeAfter(new Date());
        if (startDate == null) {
            throw new IllegalArgumentException("Wrong cron expression! Unable to calculate start date");
        }
        final long startTime = startDate.getTime();
        final ScheduledCronExpressionParameters params = new ScheduledCronExpressionParameters(id);
        params.setClassName(classBody.getClazzName());
        params.setClassBody(classBody.getClazz());
        params.setLambdaBody(classBody.getLambda());
        params.setState(state);
        params.setStartTime(startTime);
        params.setCronExpression(cronSchedule.getExpression().getCronExpression());
        params.setTimezone(cronSchedule.getZoneId().toString());
        params.setExecutorId(this.executorId);
        final RemotePromise<Void> result = (RemotePromise)this.asyncScheduledServiceAtFixed.schedule(params).toCompletableFuture();
        this.addListener(result);
        final RedissonScheduledFuture<Void> f = new RedissonScheduledFuture<Void>(result, startTime) {
            @Override
            public long getDelay(final TimeUnit unit) {
                return unit.convert(startDate.getTime() - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
            }
        };
        this.storeReference(f, result.getRequestId());
        return f;
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)RedissonExecutorService.class);
        RESULT_OPTIONS = RemoteInvocationOptions.defaults().noAck().expectResultWithin(1L, TimeUnit.HOURS);
    }
    
    public static class ClassBody
    {
        private byte[] lambda;
        private byte[] clazz;
        private String clazzName;
        
        public ClassBody(final byte[] lambda, final byte[] clazz, final String clazzName) {
            this.lambda = lambda;
            this.clazz = clazz;
            this.clazzName = clazzName;
        }
        
        public String getClazzName() {
            return this.clazzName;
        }
        
        public byte[] getClazz() {
            return this.clazz;
        }
        
        public byte[] getLambda() {
            return this.lambda;
        }
    }
}
