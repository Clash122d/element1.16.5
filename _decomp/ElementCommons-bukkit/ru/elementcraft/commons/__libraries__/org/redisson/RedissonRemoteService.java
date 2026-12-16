// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.LoggerFactory;
import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueueAsync;
import java.util.concurrent.Future;
import java.time.Duration;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceResponse;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceCancelResponse;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceCancelRequest;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceMethod;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RList;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceAck;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RRemoteServiceResponse;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutorService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RemotePromise;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceRequest;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceKey;
import java.util.Map;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RRemoteService;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.BaseRemoteService;

public class RedissonRemoteService extends BaseRemoteService implements RRemoteService
{
    private static final Logger log;
    private final Map<Class<?>, Entry> remoteMap;
    private final Map<RemoteServiceKey, Method> methodsCache;
    
    public RedissonRemoteService(final Codec codec, final String name, final CommandAsyncExecutor commandExecutor, final String executorId) {
        super(codec, name, commandExecutor, executorId);
        this.remoteMap = new ConcurrentHashMap<Class<?>, Entry>();
        this.methodsCache = new ConcurrentHashMap<RemoteServiceKey, Method>();
    }
    
    public String getRequestTasksMapName(final Class<?> remoteInterface) {
        final String queue = this.getRequestQueueName(remoteInterface);
        return queue + ":tasks";
    }
    
    @Override
    protected CompletableFuture<Boolean> addAsync(final String requestQueueName, final RemoteServiceRequest request, final RemotePromise<Object> result) {
        final RFuture<Boolean> future = this.commandExecutor.evalWriteNoRetryAsync(this.name, LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "redis.call('hset', KEYS[2], ARGV[1], ARGV[2]);redis.call('rpush', KEYS[1], ARGV[1]); return 1;", Arrays.asList(requestQueueName, requestQueueName + ":tasks"), request.getId(), this.encode(request));
        result.setAddFuture(future.toCompletableFuture());
        return future.toCompletableFuture();
    }
    
    @Override
    protected CompletableFuture<Boolean> removeAsync(final String requestQueueName, final String taskId) {
        final RFuture<Boolean> f = this.commandExecutor.evalWriteNoRetryAsync(this.name, LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('lrem', KEYS[1], 1, ARGV[1]) > 0 then redis.call('hdel', KEYS[2], ARGV[1]);return 1;end;return 0;", Arrays.asList(requestQueueName, requestQueueName + ":tasks"), taskId);
        return f.toCompletableFuture();
    }
    
    @Override
    public <T> void register(final Class<T> remoteInterface, final T object) {
        this.register(remoteInterface, object, 1);
    }
    
    @Override
    public <T> void deregister(final Class<T> remoteInterface) {
        final Entry entry = this.remoteMap.remove(remoteInterface);
        if (entry != null && entry.getFuture() != null) {
            entry.getFuture().cancel(false);
        }
    }
    
    @Override
    public int getPendingInvocations(final Class<?> remoteInterface) {
        final String requestQueueName = this.getRequestQueueName(remoteInterface);
        final RBlockingQueue<String> requestQueue = this.getBlockingQueue(requestQueueName, StringCodec.INSTANCE);
        return requestQueue.size();
    }
    
    @Override
    public RFuture<Integer> getPendingInvocationsAsync(final Class<?> remoteInterface) {
        final String requestQueueName = this.getRequestQueueName(remoteInterface);
        final RBlockingQueue<String> requestQueue = this.getBlockingQueue(requestQueueName, StringCodec.INSTANCE);
        return requestQueue.sizeAsync();
    }
    
    @Override
    public int getFreeWorkers(final Class<?> remoteInterface) {
        final Entry entry = this.remoteMap.get(remoteInterface);
        if (entry == null) {
            return 0;
        }
        return entry.getFreeWorkers().get();
    }
    
    @Override
    public <T> void register(final Class<T> remoteInterface, final T object, final int workers) {
        this.register(remoteInterface, object, workers, this.commandExecutor.getServiceManager().getExecutor());
    }
    
    @Override
    public <T> void register(final Class<T> remoteInterface, final T object, final int workers, final ExecutorService executor) {
        if (workers < 1) {
            throw new IllegalArgumentException("executorsAmount can't be lower than 1");
        }
        if (this.remoteMap.putIfAbsent(remoteInterface, new Entry(workers)) != null) {
            return;
        }
        final String requestQueueName = this.getRequestQueueName(remoteInterface);
        final RBlockingQueue<String> requestQueue = this.getBlockingQueue(requestQueueName, StringCodec.INSTANCE);
        this.subscribe(remoteInterface, requestQueue, executor, object);
    }
    
    @Override
    public <T> boolean tryExecute(final Class<T> remoteInterface, final T object, final long timeout, final TimeUnit timeUnit) throws InterruptedException {
        return this.tryExecute(remoteInterface, object, this.commandExecutor.getServiceManager().getExecutor(), timeout, timeUnit);
    }
    
    @Override
    public <T> boolean tryExecute(final Class<T> remoteInterface, final T object, final ExecutorService executorService, final long timeout, final TimeUnit timeUnit) throws InterruptedException {
        final String requestQueueName = this.getRequestQueueName(remoteInterface);
        final RBlockingQueue<String> requestQueue = this.getBlockingQueue(requestQueueName, StringCodec.INSTANCE);
        final String requestId = requestQueue.poll(timeout, timeUnit);
        if (requestId == null) {
            return false;
        }
        final RMap<String, RemoteServiceRequest> tasks = this.getMap(((RedissonObject)requestQueue).getRawName() + ":tasks");
        final RFuture<RemoteServiceRequest> taskFuture = this.getTask(requestId, tasks);
        final RemoteServiceRequest request = this.commandExecutor.getInterrupted(taskFuture);
        if (request == null) {
            throw new IllegalStateException("Task can't be found for request: " + requestId);
        }
        final RFuture<RRemoteServiceResponse> r = this.executeMethod(remoteInterface, requestQueue, executorService, request, object);
        this.commandExecutor.getInterrupted(r);
        return true;
    }
    
    @Override
    public <T> RFuture<Boolean> tryExecuteAsync(final Class<T> remoteInterface, final T object, final long timeout, final TimeUnit timeUnit) {
        return this.tryExecuteAsync(remoteInterface, object, this.commandExecutor.getServiceManager().getExecutor(), timeout, timeUnit);
    }
    
    @Override
    public <T> RFuture<Boolean> tryExecuteAsync(final Class<T> remoteInterface, final T object, final ExecutorService executor, final long timeout, final TimeUnit timeUnit) {
        final String requestQueueName = this.getRequestQueueName(remoteInterface);
        final RBlockingQueue<String> requestQueue = this.getBlockingQueue(requestQueueName, StringCodec.INSTANCE);
        RFuture<String> pollFuture;
        if (timeout == -1L) {
            pollFuture = requestQueue.pollAsync();
        }
        else {
            pollFuture = requestQueue.pollAsync(timeout, timeUnit);
        }
        final CompletionStage<Boolean> f = pollFuture.thenCompose(requestId -> {
            if (requestId == null) {
                return CompletableFuture.completedFuture(false);
            }
            else {
                final RMap<String, RemoteServiceRequest> tasks = this.getMap(((RedissonObject)requestQueue).getRawName() + ":tasks");
                final RFuture<RemoteServiceRequest> taskFuture = this.getTask(requestId, tasks);
                return taskFuture.thenCompose(request -> {
                    if (request == null) {
                        new(java.util.concurrent.CompletionException.class)();
                        new IllegalStateException("Task can't be found for request: " + requestId);
                        final IllegalStateException cause;
                        new CompletionException(cause);
                        throw;
                    }
                    else {
                        final RFuture<RRemoteServiceResponse> future = this.executeMethod((Class<Object>)remoteInterface, requestQueue, executor, request, object);
                        return future.thenApply(r -> true);
                    }
                });
            }
        });
        return new CompletableFutureWrapper<Boolean>(f);
    }
    
    @Override
    public <T> RFuture<Boolean> tryExecuteAsync(final Class<T> remoteInterface, final T object) {
        return this.tryExecuteAsync(remoteInterface, object, -1L, null);
    }
    
    private <T> void subscribe(final Class<T> remoteInterface, final RBlockingQueue<String> requestQueue, final ExecutorService executor, final Object bean) {
        final Entry entry = this.remoteMap.get(remoteInterface);
        if (entry == null) {
            return;
        }
        RedissonRemoteService.log.debug("subscribe: {}, free workers: {}", (Object)remoteInterface, (Object)entry.getFreeWorkers());
        final RFuture<String> take = requestQueue.pollAsync(60L, TimeUnit.SECONDS);
        entry.setFuture(take);
        take.whenComplete((requestId, e) -> {
            final Entry entr = this.remoteMap.get(remoteInterface);
            if (entr != null) {
                if (e != null) {
                    if (!this.commandExecutor.getServiceManager().isShuttingDown(e)) {
                        RedissonRemoteService.log.error("Can't process the remote service request. A new attempt has been made.", e);
                        this.commandExecutor.getServiceManager().newTimeout(task -> this.subscribe((Class<Object>)remoteInterface, requestQueue, executor, bean), this.commandExecutor.getServiceManager().getConfig().getRetryInterval(), TimeUnit.MILLISECONDS);
                    }
                }
                else if (entry.getFreeWorkers().get() != 0) {
                    final int freeWorkers = entry.getFreeWorkers().decrementAndGet();
                    if (freeWorkers > 0) {
                        this.subscribe((Class<Object>)remoteInterface, requestQueue, executor, bean);
                    }
                    if (requestId == null) {
                        this.resubscribe((Class<Object>)remoteInterface, requestQueue, executor, bean);
                    }
                    else {
                        final RMap<String, RemoteServiceRequest> tasks = this.getMap(((RedissonObject)requestQueue).getRawName() + ":tasks");
                        final RFuture<RemoteServiceRequest> taskFuture = this.getTask(requestId, tasks);
                        taskFuture.whenComplete((request, exc) -> {
                            if (exc != null) {
                                if (!this.commandExecutor.getServiceManager().isShuttingDown(exc)) {
                                    RedissonRemoteService.log.error("Can't process the remote service request with id {}. Try to increase 'retryInterval' and/or 'retryAttempts' settings", (Object)requestId, (Object)exc);
                                    this.resubscribe((Class<Object>)remoteInterface, requestQueue, executor, bean);
                                }
                            }
                            else if (request == null) {
                                RedissonRemoteService.log.debug("Task can't be found for request: {}", (Object)requestId);
                                this.resubscribe((Class<Object>)remoteInterface, requestQueue, executor, bean);
                            }
                            else {
                                final long elapsedTime = System.currentTimeMillis() - request.getDate();
                                if (request.getOptions().isAckExpected() && elapsedTime > request.getOptions().getAckTimeoutInMillis()) {
                                    RedissonRemoteService.log.debug("request: {} has been skipped due to ackTimeout. Elapsed time: {}ms", (Object)request.getId(), (Object)elapsedTime);
                                    this.resubscribe((Class<Object>)remoteInterface, requestQueue, executor, bean);
                                }
                                else if (request.getOptions().isAckExpected()) {
                                    final String responseName = this.getResponseQueueName(request.getExecutorId());
                                    final String ackName = this.getAckName(request.getId());
                                    final RFuture<Boolean> ackClientsFuture = this.commandExecutor.evalWriteNoRetryAsync(responseName, LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('setnx', KEYS[1], 1) == 1 then redis.call('pexpire', KEYS[1], ARGV[1]);return 1;end;return 0;", Arrays.asList(ackName), request.getOptions().getAckTimeoutInMillis());
                                    ackClientsFuture.whenComplete((r, ex) -> {
                                        if (ex != null) {
                                            if (!this.commandExecutor.getServiceManager().isShuttingDown(ex)) {
                                                RedissonRemoteService.log.error("Can't send ack for request: {}. Try to increase 'retryInterval' and/or 'retryAttempts' settings", (Object)request, (Object)ex);
                                                this.resubscribe((Class<Object>)remoteInterface, requestQueue, executor, bean);
                                            }
                                        }
                                        else if (!r) {
                                            this.resubscribe((Class<Object>)remoteInterface, requestQueue, executor, bean);
                                        }
                                        else {
                                            final RList<Object> list = new RedissonList<Object>(this.codec, this.commandExecutor, responseName, null);
                                            final RFuture<Boolean> addFuture = list.addAsync(new RemoteServiceAck(request.getId()));
                                            addFuture.whenComplete((res, exce) -> {
                                                if (exce != null) {
                                                    if (!this.commandExecutor.getServiceManager().isShuttingDown(exce)) {
                                                        RedissonRemoteService.log.error("Can't send ack for request: {}. Try to increase 'retryInterval' and/or 'retryAttempts' settings", (Object)request, (Object)exce);
                                                        this.resubscribe((Class<Object>)remoteInterface, requestQueue, executor, bean);
                                                    }
                                                }
                                                else if (!res) {
                                                    this.resubscribe((Class<Object>)remoteInterface, requestQueue, executor, bean);
                                                }
                                                else {
                                                    this.executeMethod((Class<Object>)remoteInterface, requestQueue, executor, request, bean);
                                                }
                                            }).exceptionally(exack -> {
                                                if (this.commandExecutor.getServiceManager().isShuttingDown(exack)) {
                                                    return null;
                                                }
                                                else {
                                                    RedissonRemoteService.log.error("Can't send ack for request: {}", (Object)request, (Object)exack);
                                                    return null;
                                                }
                                            });
                                        }
                                    });
                                }
                                else {
                                    this.executeMethod((Class<Object>)remoteInterface, requestQueue, executor, request, bean);
                                }
                            }
                        }).exceptionally(exc -> {
                            if (this.commandExecutor.getServiceManager().isShuttingDown(exc)) {
                                return null;
                            }
                            else {
                                RedissonRemoteService.log.error("Can't process the remote service request with id {}", (Object)requestId, (Object)exc);
                                return null;
                            }
                        });
                    }
                }
            }
        });
    }
    
    private <T> RFuture<RRemoteServiceResponse> executeMethod(final Class<T> remoteInterface, final RBlockingQueue<String> requestQueue, final ExecutorService executor, final RemoteServiceRequest request, final Object bean) {
        final RemoteServiceKey key = new RemoteServiceKey(remoteInterface, request.getMethodName(), request.getSignature());
        final Method rm = this.methodsCache.computeIfAbsent(key, k -> Arrays.stream(k.getServiceInterface().getMethods()).filter(m -> m.getName().equals(k.getMethodName()) && Arrays.equals(this.getMethodSignature(m), k.getSignature())).findFirst().get());
        final RemoteServiceMethod method = new RemoteServiceMethod(rm, bean);
        final String responseName = this.getResponseQueueName(request.getExecutorId());
        final CompletableFuture<RRemoteServiceResponse> responsePromise = new CompletableFuture<RRemoteServiceResponse>();
        final CompletableFuture<RemoteServiceCancelRequest> cancelRequestFuture = new CompletableFuture<RemoteServiceCancelRequest>();
        this.scheduleCheck(this.cancelRequestMapName, request.getId(), cancelRequestFuture);
        responsePromise.whenComplete((result, e) -> {
            if (request.getOptions().isResultExpected() || result instanceof RemoteServiceCancelResponse) {
                long timeout = 60000L;
                if (request.getOptions().getExecutionTimeoutInMillis() != null) {
                    timeout = request.getOptions().getExecutionTimeoutInMillis();
                }
                final long tt = timeout;
                final RBlockingQueueAsync<RRemoteServiceResponse> queue = (RBlockingQueueAsync<RRemoteServiceResponse>)this.getBlockingQueue(responseName, this.codec);
                try {
                    RRemoteServiceResponse response;
                    if (result instanceof RemoteServiceResponse && ((RemoteServiceResponse)result).getResult() instanceof Optional) {
                        final Optional<?> o = (Optional<?>)((RemoteServiceResponse)result).getResult();
                        response = new RemoteServiceResponse(result.getId(), o.orElse(null));
                    }
                    else {
                        response = result;
                    }
                    final CompletionStage<?> clientsFuture = queue.putAsync(response).thenCompose(s -> queue.expireAsync(Duration.ofMillis(tt)));
                    clientsFuture.whenComplete((res, exc) -> {
                        if (exc != null) {
                            if (this.commandExecutor.getServiceManager().isShuttingDown(exc)) {
                                return;
                            }
                            else {
                                RedissonRemoteService.log.error("Can't send response: {} for request: {}. Try to increase 'retryInterval' and/or 'retryAttempts' settings", new Object[] { response, request, exc });
                            }
                        }
                        this.resubscribe((Class<Object>)remoteInterface, requestQueue, executor, method.getBean());
                    });
                }
                catch (final Exception ex) {
                    RedissonRemoteService.log.error("Can't send response: {} for request: {}", new Object[] { result, request, ex });
                }
            }
            else {
                this.resubscribe((Class<Object>)remoteInterface, requestQueue, executor, method.getBean());
            }
            return;
        });
        final Future<?> submitFuture = executor.submit(() -> {
            if (this.commandExecutor.getServiceManager().isShuttingDown()) {
                return;
            }
            else {
                RedissonRemoteService.log.debug("start execution. requestId: {}, method: {}", (Object)request.getId(), (Object)method);
                this.invokeMethod(request, method, cancelRequestFuture, responsePromise);
                RedissonRemoteService.log.debug("end execution. requestId: {}, method: {}", (Object)request.getId(), (Object)method);
                return;
            }
        });
        RedissonRemoteService.log.debug("task submitted. requestId: {}, method: {}", (Object)request.getId(), (Object)method);
        cancelRequestFuture.thenAccept(r -> {
            final boolean res = submitFuture.cancel(r.isMayInterruptIfRunning());
            if (res) {
                RemoteServiceCancelResponse response2 = new RemoteServiceCancelResponse(request.getId(), true);
                if (!responsePromise.complete(response2)) {
                    response2 = new RemoteServiceCancelResponse(request.getId(), false);
                }
                if (r.isSendResponse()) {
                    final RMap<String, RemoteServiceCancelResponse> map = this.getMap(this.cancelResponseMapName);
                    map.fastPutAsync(request.getId(), response2);
                    map.expireAsync(60L, TimeUnit.SECONDS);
                }
            }
            return;
        });
        return new CompletableFutureWrapper<RRemoteServiceResponse>(responsePromise);
    }
    
    protected <T> void invokeMethod(final RemoteServiceRequest request, final RemoteServiceMethod method, final CompletableFuture<RemoteServiceCancelRequest> cancelRequestFuture, final CompletableFuture<RRemoteServiceResponse> responsePromise) {
        try {
            final Object result = method.getMethod().invoke(method.getBean(), request.getArgs());
            final RemoteServiceResponse response = new RemoteServiceResponse(request.getId(), result);
            responsePromise.complete(response);
        }
        catch (final Exception e) {
            final RemoteServiceResponse response = new RemoteServiceResponse(request.getId(), e.getCause());
            responsePromise.complete(response);
            RedissonRemoteService.log.error("Can't execute: {}", (Object)request, (Object)e);
        }
        if (cancelRequestFuture != null) {
            cancelRequestFuture.cancel(false);
        }
    }
    
    private <T> void resubscribe(final Class<T> remoteInterface, final RBlockingQueue<String> requestQueue, final ExecutorService executor, final Object bean) {
        final Entry entry = this.remoteMap.get(remoteInterface);
        RedissonRemoteService.log.debug("resubscribe: {}, queue: {}", (Object)remoteInterface, (Object)requestQueue.getName());
        if (entry != null && entry.getFreeWorkers().getAndIncrement() == 0) {
            this.subscribe((Class<Object>)remoteInterface, requestQueue, executor, bean);
        }
    }
    
    protected RFuture<RemoteServiceRequest> getTask(final String requestId, final RMap<String, RemoteServiceRequest> tasks) {
        return tasks.removeAsync(requestId);
    }
    
    static {
        log = LoggerFactory.getLogger((Class)RedissonRemoteService.class);
    }
    
    public static class Entry
    {
        RFuture<String> future;
        final AtomicInteger freeWorkers;
        
        public Entry(final int workers) {
            this.freeWorkers = new AtomicInteger(workers);
        }
        
        public void setFuture(final RFuture<String> future) {
            this.future = future;
        }
        
        public RFuture<String> getFuture() {
            return this.future;
        }
        
        public AtomicInteger getFreeWorkers() {
            return this.freeWorkers;
        }
    }
}
