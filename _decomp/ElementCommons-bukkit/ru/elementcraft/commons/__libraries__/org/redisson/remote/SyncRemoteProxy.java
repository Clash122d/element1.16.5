// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.remote;

import java.lang.reflect.Proxy;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.CompletableFuture;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBucket;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RemotePromise;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationHandler;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RemoteInvocationOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class SyncRemoteProxy extends BaseRemoteProxy
{
    public SyncRemoteProxy(final CommandAsyncExecutor commandExecutor, final String name, final String responseQueueName, final Codec codec, final String executorId, final BaseRemoteService remoteService) {
        super(commandExecutor, name, responseQueueName, codec, executorId, remoteService);
    }
    
    public <T> T create(final Class<T> remoteInterface, final RemoteInvocationOptions options) {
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
                if (!optionsCopy.isResultExpected() && !method.getReturnType().equals(Void.class) && !method.getReturnType().equals(Void.TYPE)) {
                    throw new IllegalArgumentException("The noResult option only supports void return value");
                }
                final String requestId = SyncRemoteProxy.this.remoteService.generateRequestId(args);
                final String requestQueueName = SyncRemoteProxy.this.getRequestQueueName(remoteInterface);
                final RemoteServiceRequest request = new RemoteServiceRequest(SyncRemoteProxy.this.executorId, requestId, method.getName(), SyncRemoteProxy.this.remoteService.getMethodSignature(method), args, optionsCopy, System.currentTimeMillis());
                CompletableFuture<RemoteServiceAck> ackFuture;
                if (optionsCopy.isAckExpected()) {
                    ackFuture = SyncRemoteProxy.this.pollResponse(optionsCopy.getAckTimeoutInMillis(), requestId, false);
                }
                else {
                    ackFuture = null;
                }
                CompletableFuture<RRemoteServiceResponse> responseFuture;
                if (optionsCopy.isResultExpected()) {
                    final long timeout = SyncRemoteProxy.this.remoteService.getTimeout(optionsCopy.getExecutionTimeoutInMillis(), request);
                    responseFuture = SyncRemoteProxy.this.pollResponse(timeout, requestId, false);
                }
                else {
                    responseFuture = null;
                }
                final RemotePromise<Object> addPromise = new RemotePromise<Object>(requestId);
                final CompletableFuture<Boolean> futureAdd = SyncRemoteProxy.this.remoteService.addAsync(requestQueueName, request, addPromise);
                Boolean res;
                try {
                    res = futureAdd.join();
                }
                catch (final Exception e) {
                    if (responseFuture != null) {
                        responseFuture.cancel(false);
                    }
                    if (ackFuture != null) {
                        ackFuture.cancel(false);
                    }
                    throw e.getCause();
                }
                if (!res) {
                    if (responseFuture != null) {
                        responseFuture.cancel(false);
                    }
                    if (ackFuture != null) {
                        ackFuture.cancel(false);
                    }
                    throw new RedisException("Task hasn't been added");
                }
                if (ackFuture != null) {
                    final String ackName = SyncRemoteProxy.this.remoteService.getAckName(requestId);
                    RemoteServiceAck ack = null;
                    try {
                        ack = ackFuture.toCompletableFuture().get(optionsCopy.getAckTimeoutInMillis(), TimeUnit.MILLISECONDS);
                    }
                    catch (final ExecutionException | TimeoutException ex) {}
                    if (ack == null) {
                        final CompletionStage<RemoteServiceAck> ackFutureAttempt = SyncRemoteProxy.this.tryPollAckAgainAsync(optionsCopy, ackName, requestId);
                        try {
                            ack = ackFutureAttempt.toCompletableFuture().get(optionsCopy.getAckTimeoutInMillis(), TimeUnit.MILLISECONDS);
                        }
                        catch (final ExecutionException | TimeoutException ex2) {}
                        if (ack == null) {
                            throw new RemoteServiceAckTimeoutException("No ACK response after " + optionsCopy.getAckTimeoutInMillis() + "ms for request: " + request);
                        }
                    }
                    new RedissonBucket<Object>(SyncRemoteProxy.this.commandExecutor, ackName).delete();
                }
                if (responseFuture == null) {
                    return null;
                }
                RemoteServiceResponse response = null;
                try {
                    response = responseFuture.toCompletableFuture().join();
                }
                catch (final Exception ex3) {}
                if (response == null) {
                    throw new RemoteServiceTimeoutException("No response after " + optionsCopy.getExecutionTimeoutInMillis() + "ms for request: " + request);
                }
                if (response.getError() != null) {
                    throw response.getError();
                }
                if (!method.getReturnType().equals(Optional.class)) {
                    return response.getResult();
                }
                if (response.getResult() == null) {
                    return Optional.empty();
                }
                return Optional.of(response.getResult());
            }
        };
        return (T)Proxy.newProxyInstance(remoteInterface.getClassLoader(), new Class[] { remoteInterface }, handler);
    }
}
