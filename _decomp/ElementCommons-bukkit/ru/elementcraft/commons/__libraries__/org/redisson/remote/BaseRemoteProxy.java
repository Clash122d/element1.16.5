// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.remote;

import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueue;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBlockingQueue;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import io.netty.util.Timeout;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RemoteInvocationOptions;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import org.slf4j.Logger;

public abstract class BaseRemoteProxy
{
    private final Logger log;
    final CommandAsyncExecutor commandExecutor;
    private final String name;
    final String responseQueueName;
    private final Map<String, ResponseEntry> responses;
    final Codec codec;
    final String executorId;
    final BaseRemoteService remoteService;
    private final Map<Class<?>, String> requestQueueNameCache;
    
    BaseRemoteProxy(final CommandAsyncExecutor commandExecutor, final String name, final String responseQueueName, final Codec codec, final String executorId, final BaseRemoteService remoteService) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.requestQueueNameCache = new ConcurrentHashMap<Class<?>, String>();
        this.commandExecutor = commandExecutor;
        this.name = name;
        this.responseQueueName = responseQueueName;
        this.responses = commandExecutor.getServiceManager().getResponses();
        this.codec = codec;
        this.executorId = executorId;
        this.remoteService = remoteService;
    }
    
    public String getRequestQueueName(final Class<?> remoteInterface) {
        return this.requestQueueNameCache.computeIfAbsent(remoteInterface, k -> "{" + this.name + ":" + k.getName() + "}");
    }
    
    protected CompletionStage<RemoteServiceAck> tryPollAckAgainAsync(final RemoteInvocationOptions optionsCopy, final String ackName, final String requestId) {
        final RFuture<Boolean> ackClientsFuture = this.commandExecutor.evalWriteNoRetryAsync(ackName, LongCodec.INSTANCE, RedisCommands.EVAL_BOOLEAN, "if redis.call('setnx', KEYS[1], 1) == 1 then redis.call('pexpire', KEYS[1], ARGV[1]);return 0;end;redis.call('del', KEYS[1]);return 1;", Arrays.asList(ackName), optionsCopy.getAckTimeoutInMillis());
        return ackClientsFuture.thenCompose(res -> {
            if (res) {
                return this.pollResponse(this.commandExecutor.getServiceManager().getConfig().getTimeout(), requestId, true);
            }
            else {
                return CompletableFuture.completedFuture((RRemoteServiceResponse)null);
            }
        });
    }
    
    protected final <T extends RRemoteServiceResponse> CompletableFuture<T> pollResponse(final long timeout, final String requestId, final boolean insertFirst) {
        final CompletableFuture<T> responseFuture = new CompletableFuture<T>();
        final ResponseEntry e = this.responses.compute(this.responseQueueName, (key, entry) -> {
            if (entry == null) {
                entry = new ResponseEntry();
            }
            this.addCancelHandling(requestId, (CompletableFuture<RRemoteServiceResponse>)responseFuture);
            final ResponseEntry.Result res = new ResponseEntry.Result(responseFuture);
            final Timeout responseTimeoutFuture = this.createResponseTimeout(timeout, requestId, (CompletableFuture<RRemoteServiceResponse>)responseFuture, res);
            res.setResponseTimeoutFuture(responseTimeoutFuture);
            final Map<String, List<ResponseEntry.Result>> entryResponses = entry.getResponses();
            final List<ResponseEntry.Result> list = entryResponses.computeIfAbsent(requestId, k -> new ArrayList(3));
            if (insertFirst) {
                list.add(0, res);
            }
            else {
                list.add(res);
            }
            return entry;
        });
        if (e.getStarted().compareAndSet(false, true)) {
            this.pollResponse();
        }
        return responseFuture;
    }
    
    private <T extends RRemoteServiceResponse> Timeout createResponseTimeout(final long timeout, final String requestId, final CompletableFuture<T> responseFuture, final ResponseEntry.Result res) {
        return this.commandExecutor.getServiceManager().newTimeout(t -> this.responses.computeIfPresent(this.responseQueueName, (k, entry) -> {
            new RemoteServiceTimeoutException("No response after " + timeout + "ms");
            final RemoteServiceTimeoutException ex2;
            final RemoteServiceTimeoutException ex = ex2;
            if (!responseFuture.completeExceptionally(ex)) {
                return entry;
            }
            else {
                final List<ResponseEntry.Result> list = entry.getResponses().get(requestId);
                list.remove(res);
                if (list.isEmpty()) {
                    entry.getResponses().remove(requestId);
                }
                if (entry.getResponses().isEmpty()) {
                    return null;
                }
                else {
                    return entry;
                }
            }
        }), timeout, TimeUnit.MILLISECONDS);
    }
    
    private <T extends RRemoteServiceResponse> void addCancelHandling(final String requestId, final CompletableFuture<T> responseFuture) {
        responseFuture.whenComplete((res, ex) -> {
            if (!(!responseFuture.isCancelled())) {
                this.responses.computeIfPresent(this.responseQueueName, (key, e) -> {
                    final List<ResponseEntry.Result> list = e.getResponses().get(requestId);
                    if (list == null) {
                        return (ResponseEntry)(ResponseEntry)e;
                    }
                    else {
                        final Iterator<ResponseEntry.Result> iterator = list.iterator();
                        while (iterator.hasNext()) {
                            final ResponseEntry.Result result = iterator.next();
                            if (result.getPromise() == responseFuture) {
                                result.cancelResponseTimeout();
                                iterator.remove();
                            }
                        }
                        if (list.isEmpty()) {
                            e.getResponses().remove(requestId);
                        }
                        if (e.getResponses().isEmpty()) {
                            return null;
                        }
                        else {
                            return (ResponseEntry)(ResponseEntry)e;
                        }
                    }
                });
            }
        });
    }
    
    private void pollResponse() {
        final RBlockingQueue<RRemoteServiceResponse> queue = new RedissonBlockingQueue<RRemoteServiceResponse>(this.codec, this.commandExecutor, this.responseQueueName);
        final RFuture<RRemoteServiceResponse> future = queue.pollAsync(60L, TimeUnit.SECONDS);
        future.whenComplete(this.createResponseListener());
    }
    
    private BiConsumer<RRemoteServiceResponse, Throwable> createResponseListener() {
        return (response, e) -> {
            if (e != null) {
                if (!this.commandExecutor.getServiceManager().isShuttingDown(e)) {
                    this.log.error("Can't get response from {}. Try to increase 'retryInterval' and/or 'retryAttempts' settings", (Object)this.responseQueueName, (Object)e);
                }
            }
            else if (response == null) {
                this.pollResponse();
            }
            else {
                final AtomicReference<CompletableFuture<RRemoteServiceResponse>> future = new AtomicReference<CompletableFuture<RRemoteServiceResponse>>();
                this.responses.computeIfPresent(this.responseQueueName, (k, entry) -> {
                    final String key = response.getId();
                    final List<ResponseEntry.Result> list = entry.getResponses().get(key);
                    if (list == null) {
                        this.pollResponse();
                        return (ResponseEntry)(ResponseEntry)entry;
                    }
                    else {
                        final ResponseEntry.Result res = list.remove(0);
                        if (list.isEmpty()) {
                            entry.getResponses().remove(key);
                        }
                        final CompletableFuture<RRemoteServiceResponse> f = res.getPromise();
                        res.cancelResponseTimeout();
                        future.set(f);
                        if (entry.getResponses().isEmpty()) {
                            return null;
                        }
                        else {
                            this.pollResponse();
                            return (ResponseEntry)(ResponseEntry)entry;
                        }
                    }
                });
                if (future.get() != null) {
                    future.get().complete(response);
                }
            }
        };
    }
}
