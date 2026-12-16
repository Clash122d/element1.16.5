// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.remote;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.org.redisson.WriteBehindService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.MapOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.CompositeCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBucket;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.Iterator;
import java.lang.reflect.Proxy;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RemotePromise;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationHandler;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RemoteInvocationOptions;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class AsyncRemoteProxy extends BaseRemoteProxy
{
    protected final String cancelRequestMapName;
    
    public AsyncRemoteProxy(final CommandAsyncExecutor commandExecutor, final String name, final String responseQueueName, final Codec codec, final String executorId, final String cancelRequestMapName, final BaseRemoteService remoteService) {
        super(commandExecutor, name, responseQueueName, codec, executorId, remoteService);
        this.cancelRequestMapName = cancelRequestMapName;
    }
    
    protected List<Class<?>> permittedClasses() {
        return (List<Class<?>>)Arrays.asList(RFuture.class);
    }
    
    public <T> T create(final Class<T> remoteInterface, final RemoteInvocationOptions options, final Class<?> syncInterface) {
        for (final Method m : remoteInterface.getMethods()) {
            try {
                syncInterface.getMethod(m.getName(), m.getParameterTypes());
            }
            catch (final NoSuchMethodException e) {
                throw new IllegalArgumentException("Method '" + m.getName() + "' with params '" + Arrays.toString(m.getParameterTypes()) + "' isn't defined in " + syncInterface);
            }
            catch (final SecurityException e2) {
                throw new IllegalArgumentException(e2);
            }
            boolean permitted = false;
            for (final Class<?> clazz : this.permittedClasses()) {
                if (clazz.isAssignableFrom(m.getReturnType())) {
                    permitted = true;
                    break;
                }
            }
            if (!permitted) {
                throw new IllegalArgumentException(m.getReturnType().getClass() + " isn't allowed as return type");
            }
        }
        final RemoteInvocationOptions optionsCopy = new RemoteInvocationOptions(options);
        final InvocationHandler handler = new InvocationHandler() {
            @Override
            public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
                if (method.getName().equals("toString")) {
                    return proxy.getClass().getName() + "-" + remoteInterface.getName();
                }
                if (method.getName().equals("equals")) {
                    return proxy == args[0];
                }
                if (method.getName().equals("hashCode")) {
                    return (proxy.getClass().getName() + "-" + remoteInterface.getName()).hashCode();
                }
                if (!optionsCopy.isResultExpected() && !method.getReturnType().equals(Void.class) && !method.getReturnType().equals(Void.TYPE) && !method.getReturnType().equals(RFuture.class)) {
                    throw new IllegalArgumentException("The noResult option only supports void return value");
                }
                final String requestId = AsyncRemoteProxy.this.remoteService.generateRequestId(args);
                final String requestQueueName = AsyncRemoteProxy.this.getRequestQueueName(syncInterface);
                final Long ackTimeout = optionsCopy.getAckTimeoutInMillis();
                final RemoteServiceRequest request = new RemoteServiceRequest(AsyncRemoteProxy.this.executorId, requestId, method.getName(), AsyncRemoteProxy.this.remoteService.getMethodSignature(method), args, optionsCopy, System.currentTimeMillis());
                CompletableFuture<RemoteServiceAck> ackFuture;
                if (optionsCopy.isAckExpected()) {
                    ackFuture = AsyncRemoteProxy.this.pollResponse(optionsCopy.getAckTimeoutInMillis(), requestId, false);
                }
                else {
                    ackFuture = null;
                }
                CompletableFuture<RRemoteServiceResponse> responseFuture;
                if (optionsCopy.isResultExpected()) {
                    final long timeout = AsyncRemoteProxy.this.remoteService.getTimeout(optionsCopy.getExecutionTimeoutInMillis(), request);
                    responseFuture = AsyncRemoteProxy.this.pollResponse(timeout, requestId, false);
                }
                else {
                    responseFuture = null;
                }
                final RemotePromise<Object> result = AsyncRemoteProxy.this.createResultPromise(optionsCopy, requestId, requestQueueName, ackTimeout);
                final CompletableFuture<Boolean> addFuture = AsyncRemoteProxy.this.remoteService.addAsync(requestQueueName, request, result);
                addFuture.whenComplete((res, e) -> {
                    final Object val$optionsCopy = optionsCopy;
                    if (e != null) {
                        if (responseFuture != null) {
                            responseFuture.cancel(false);
                        }
                        if (ackFuture != null) {
                            ackFuture.cancel(false);
                        }
                        result.completeExceptionally(e);
                        return;
                    }
                    else if (!res) {
                        result.completeExceptionally(new RedisException("Task hasn't been added"));
                        if (responseFuture != null) {
                            responseFuture.cancel(false);
                        }
                        if (ackFuture != null) {
                            ackFuture.cancel(false);
                        }
                        return;
                    }
                    else {
                        if (optionsCopy.isAckExpected()) {
                            ackFuture.whenComplete((ack, ex) -> {
                                if (ex != null) {
                                    if (responseFuture != null) {
                                        responseFuture.cancel(false);
                                    }
                                    result.completeExceptionally(ex);
                                }
                                else if (ack == null) {
                                    final String ackName = AsyncRemoteProxy.this.remoteService.getAckName(requestId);
                                    final CompletionStage<RemoteServiceAck> ackFutureAttempt = AsyncRemoteProxy.this.tryPollAckAgainAsync(optionsCopy, ackName, requestId);
                                    ackFutureAttempt.whenComplete((re, ex2) -> {
                                        if (ex2 != null) {
                                            result.completeExceptionally(ex2);
                                        }
                                        else if (re == null) {
                                            new RemoteServiceAckTimeoutException("No ACK response after " + optionsCopy.getAckTimeoutInMillis() + "ms for request: " + requestId);
                                            final RemoteServiceAckTimeoutException ex3;
                                            final Exception exc = ex3;
                                            result.completeExceptionally(exc);
                                        }
                                        else {
                                            AsyncRemoteProxy.this.awaitResultAsync(optionsCopy, result, ackName, responseFuture);
                                        }
                                    });
                                }
                                else {
                                    AsyncRemoteProxy.this.awaitResultAsync(optionsCopy, result, responseFuture);
                                }
                            });
                        }
                        else {
                            AsyncRemoteProxy.this.awaitResultAsync(optionsCopy, result, responseFuture);
                        }
                        return;
                    }
                });
                return AsyncRemoteProxy.this.convertResult(result, method.getReturnType());
            }
        };
        return (T)Proxy.newProxyInstance(remoteInterface.getClassLoader(), new Class[] { remoteInterface }, handler);
    }
    
    protected Object convertResult(final RemotePromise<Object> result, final Class<?> returnType) {
        return new CompletableFutureWrapper(result);
    }
    
    private void awaitResultAsync(final RemoteInvocationOptions optionsCopy, final RemotePromise<Object> result, final String ackName, final CompletableFuture<RRemoteServiceResponse> responseFuture) {
        final RFuture<Boolean> deleteFuture = new RedissonBucket<Object>(this.commandExecutor, ackName).deleteAsync();
        deleteFuture.whenComplete((res, e) -> {
            if (e != null) {
                result.completeExceptionally(e);
            }
            else {
                this.awaitResultAsync(optionsCopy, result, responseFuture);
            }
        });
    }
    
    protected void awaitResultAsync(final RemoteInvocationOptions optionsCopy, final RemotePromise<Object> result, final CompletionStage<RRemoteServiceResponse> responseFuture) {
        if (!optionsCopy.isResultExpected()) {
            return;
        }
        responseFuture.whenComplete((res, e) -> {
            if (e != null) {
                result.completeExceptionally(e);
            }
            else if (res == null) {
                new RemoteServiceTimeoutException("No response after " + optionsCopy.getExecutionTimeoutInMillis() + "ms for request: " + result.getRequestId());
                final RemoteServiceTimeoutException ex2;
                final RemoteServiceTimeoutException ex = ex2;
                result.completeExceptionally(ex);
            }
            else if (res instanceof RemoteServiceCancelResponse) {
                result.doCancel(true);
            }
            else {
                final RemoteServiceResponse response = (RemoteServiceResponse)res;
                if (response.getError() != null) {
                    result.completeExceptionally(response.getError());
                }
                else {
                    result.complete(response.getResult());
                }
            }
        });
    }
    
    private RemotePromise<Object> createResultPromise(final RemoteInvocationOptions optionsCopy, final String requestId, final String requestQueueName, final Long ackTimeout) {
        final RemotePromise<Object> result = new RemotePromise<Object>(requestId) {
            @Override
            public boolean cancel(final boolean mayInterruptIfRunning) {
                if (this.isCancelled()) {
                    return true;
                }
                if (this.isDone()) {
                    return false;
                }
                if (optionsCopy.isAckExpected()) {
                    final String ackName = AsyncRemoteProxy.this.remoteService.getAckName(requestId);
                    final RFuture<Boolean> future = AsyncRemoteProxy.this.commandExecutor.evalWriteAsync(AsyncRemoteProxy.this.responseQueueName, LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('setnx', KEYS[1], 1) == 1 then redis.call('pexpire', KEYS[1], ARGV[1]);return 1;end;return 0;", Arrays.asList(ackName), ackTimeout);
                    final boolean ackNotSent = AsyncRemoteProxy.this.commandExecutor.get(future);
                    if (ackNotSent) {
                        final RList<Object> list = new RedissonList<Object>(LongCodec.INSTANCE, AsyncRemoteProxy.this.commandExecutor, requestQueueName, null);
                        list.remove(requestId);
                        super.cancel(mayInterruptIfRunning);
                        return true;
                    }
                    return this.executeCancel(mayInterruptIfRunning);
                }
                else {
                    final Boolean removed = AsyncRemoteProxy.this.commandExecutor.get(AsyncRemoteProxy.this.remoteService.removeAsync(requestQueueName, requestId));
                    if (removed == null || removed) {
                        super.cancel(mayInterruptIfRunning);
                        return true;
                    }
                    return this.executeCancel(mayInterruptIfRunning);
                }
            }
            
            private boolean executeCancel(final boolean mayInterruptIfRunning) {
                if (this.isCancelled()) {
                    return true;
                }
                if (this.isDone()) {
                    return false;
                }
                AsyncRemoteProxy.this.cancelExecution(optionsCopy, mayInterruptIfRunning, this, AsyncRemoteProxy.this.cancelRequestMapName);
                try {
                    this.toCompletableFuture().get(60L, TimeUnit.SECONDS);
                }
                catch (final Exception ex) {}
                return this.isCancelled();
            }
            
            @Override
            public CompletableFuture<Boolean> cancelAsync(final boolean mayInterruptIfRunning) {
                return AsyncRemoteProxy.this.cancelAsync(optionsCopy, this, requestId, requestQueueName, ackTimeout, mayInterruptIfRunning);
            }
        };
        return result;
    }
    
    private CompletableFuture<Boolean> cancelAsync(final RemoteInvocationOptions optionsCopy, final RemotePromise<Object> promise, final String requestId, final String requestQueueName, final Long ackTimeout, final boolean mayInterruptIfRunning) {
        if (promise.isCancelled()) {
            return CompletableFuture.completedFuture(true);
        }
        if (promise.isDone()) {
            return CompletableFuture.completedFuture(false);
        }
        if (optionsCopy.isAckExpected()) {
            final String ackName = this.remoteService.getAckName(requestId);
            final RFuture<Boolean> f = this.commandExecutor.evalWriteNoRetryAsync(this.responseQueueName, LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('setnx', KEYS[1], 1) == 1 then redis.call('pexpire', KEYS[1], ARGV[1]);return 1;end;return 0;", Arrays.asList(ackName), ackTimeout);
            final CompletableFuture<Boolean> future = f.toCompletableFuture();
            return future.thenCompose(ackNotSent -> {
                if (ackNotSent) {
                    final RList<Object> list = new RedissonList<Object>(LongCodec.INSTANCE, this.commandExecutor, requestQueueName, null);
                    final CompletableFuture<Boolean> removeFuture2 = list.removeAsync(requestId).toCompletableFuture();
                    return removeFuture2.thenApply(res -> {
                        promise.doCancel(mayInterruptIfRunning);
                        return Boolean.valueOf(true);
                    });
                }
                else {
                    return (CompletableFuture<Object>)this.doCancelAsync(mayInterruptIfRunning, promise, optionsCopy);
                }
            });
        }
        final CompletableFuture<Boolean> removeFuture = this.remoteService.removeAsync(requestQueueName, requestId);
        return removeFuture.thenCompose(removed -> {
            if (removed == null || removed) {
                promise.doCancel(mayInterruptIfRunning);
            }
            return this.doCancelAsync(mayInterruptIfRunning, promise, optionsCopy);
        });
    }
    
    private CompletableFuture<Boolean> doCancelAsync(final boolean mayInterruptIfRunning, final RemotePromise<Object> promise, final RemoteInvocationOptions optionsCopy) {
        if (promise.isCancelled()) {
            return CompletableFuture.completedFuture(true);
        }
        if (promise.isDone()) {
            return CompletableFuture.completedFuture(false);
        }
        this.cancelExecution(optionsCopy, mayInterruptIfRunning, promise, this.cancelRequestMapName);
        return promise.toCompletableFuture().thenApply(r -> promise.isCancelled());
    }
    
    private void cancelExecution(final RemoteInvocationOptions optionsCopy, final boolean mayInterruptIfRunning, final RemotePromise<Object> remotePromise, final String cancelRequestMapName) {
        final RMap<String, RemoteServiceCancelRequest> canceledRequests = new RedissonMap<String, RemoteServiceCancelRequest>(new CompositeCodec(StringCodec.INSTANCE, this.codec, this.codec), this.commandExecutor, cancelRequestMapName, null, null, null);
        canceledRequests.fastPutAsync(remotePromise.getRequestId().toString(), new RemoteServiceCancelRequest(mayInterruptIfRunning, false));
        canceledRequests.expireAsync(60L, TimeUnit.SECONDS);
        if (!optionsCopy.isResultExpected()) {
            final RemoteInvocationOptions options = new RemoteInvocationOptions(optionsCopy);
            options.expectResultWithin(60L, TimeUnit.SECONDS);
            final CompletionStage<RRemoteServiceResponse> responseFuture = this.pollResponse(options.getExecutionTimeoutInMillis(), remotePromise.getRequestId(), false);
            this.awaitResultAsync(options, remotePromise, responseFuture);
        }
    }
}
