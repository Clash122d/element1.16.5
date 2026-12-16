// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.remote;

import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBlockingQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBlockingQueue;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.Hash;
import io.netty.buffer.Unpooled;
import io.netty.util.CharsetUtil;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RemotePromise;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import io.netty.util.Timeout;
import io.netty.util.TimerTask;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonMap;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.CompositeCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RRemoteRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RRemoteReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RRemoteAsync;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RemoteInvocationOptions;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentMap;
import java.util.Map;

public abstract class BaseRemoteService
{
    private final Map<Class<?>, String> requestQueueNameCache;
    private final ConcurrentMap<Method, long[]> methodSignaturesCache;
    protected final Codec codec;
    protected final String name;
    protected final CommandAsyncExecutor commandExecutor;
    protected final String executorId;
    protected final String cancelRequestMapName;
    protected final String cancelResponseMapName;
    protected final String responseQueueName;
    
    public BaseRemoteService(final Codec codec, final String name, final CommandAsyncExecutor commandExecutor, final String executorId) {
        this.requestQueueNameCache = new ConcurrentHashMap<Class<?>, String>();
        this.methodSignaturesCache = new ConcurrentHashMap<Method, long[]>();
        this.codec = commandExecutor.getServiceManager().getCodec(codec);
        this.name = commandExecutor.getServiceManager().getConfig().getNameMapper().map(name);
        this.commandExecutor = commandExecutor;
        this.executorId = executorId;
        this.cancelRequestMapName = "{" + name + ":remote}:cancel-request";
        this.cancelResponseMapName = "{" + name + ":remote}:cancel-response";
        this.responseQueueName = this.getResponseQueueName(executorId);
    }
    
    public String getResponseQueueName(final String executorId) {
        return "{remote_response}:" + executorId;
    }
    
    protected String getAckName(final String requestId) {
        return "{" + this.name + ":remote}:" + requestId + ":ack";
    }
    
    public String getRequestQueueName(final Class<?> remoteInterface) {
        return this.requestQueueNameCache.computeIfAbsent(remoteInterface, k -> "{" + this.name + ":" + k.getName() + "}");
    }
    
    protected ByteBuf encode(final Object obj) {
        try {
            return this.codec.getValueEncoder().encode(obj);
        }
        catch (final IOException e) {
            throw new IllegalArgumentException(e);
        }
    }
    
    public <T> T get(final Class<T> remoteInterface) {
        return this.get(remoteInterface, RemoteInvocationOptions.defaults());
    }
    
    public <T> T get(final Class<T> remoteInterface, final long executionTimeout, final TimeUnit executionTimeUnit) {
        return this.get(remoteInterface, RemoteInvocationOptions.defaults().expectResultWithin(executionTimeout, executionTimeUnit));
    }
    
    public <T> T get(final Class<T> remoteInterface, final long executionTimeout, final TimeUnit executionTimeUnit, final long ackTimeout, final TimeUnit ackTimeUnit) {
        return this.get(remoteInterface, RemoteInvocationOptions.defaults().expectAckWithin(ackTimeout, ackTimeUnit).expectResultWithin(executionTimeout, executionTimeUnit));
    }
    
    public <T> T get(final Class<T> remoteInterface, final RemoteInvocationOptions options) {
        for (final Annotation annotation : remoteInterface.getAnnotations()) {
            if (annotation.annotationType() == RRemoteAsync.class) {
                final Class<T> syncInterface = (Class<T>)((RRemoteAsync)annotation).value();
                final AsyncRemoteProxy proxy = new AsyncRemoteProxy(this.commandExecutor, this.name, this.responseQueueName, this.codec, this.executorId, this.cancelRequestMapName, this);
                return proxy.create(remoteInterface, options, syncInterface);
            }
            if (annotation.annotationType() == RRemoteReactive.class) {
                final Class<T> syncInterface = (Class<T>)((RRemoteReactive)annotation).value();
                final ReactiveRemoteProxy proxy2 = new ReactiveRemoteProxy(this.commandExecutor, this.name, this.responseQueueName, this.codec, this.executorId, this.cancelRequestMapName, this);
                return proxy2.create(remoteInterface, options, syncInterface);
            }
            if (annotation.annotationType() == RRemoteRx.class) {
                final Class<T> syncInterface = (Class<T>)((RRemoteRx)annotation).value();
                final RxRemoteProxy proxy3 = new RxRemoteProxy(this.commandExecutor, this.name, this.responseQueueName, this.codec, this.executorId, this.cancelRequestMapName, this);
                return proxy3.create(remoteInterface, options, syncInterface);
            }
        }
        final SyncRemoteProxy proxy4 = new SyncRemoteProxy(this.commandExecutor, this.name, this.responseQueueName, this.codec, this.executorId, this);
        return proxy4.create(remoteInterface, options);
    }
    
    protected long getTimeout(final Long executionTimeoutInMillis, final RemoteServiceRequest request) {
        return executionTimeoutInMillis;
    }
    
    protected <K, V> RMap<K, V> getMap(final String name) {
        return new RedissonMap<K, V>(new CompositeCodec(StringCodec.INSTANCE, this.codec, this.codec), this.commandExecutor, name);
    }
    
    protected <T> void scheduleCheck(final String mapName, final String requestId, final CompletableFuture<T> cancelRequest) {
        this.commandExecutor.getServiceManager().newTimeout((TimerTask)new TimerTask() {
            public void run(final Timeout timeout) throws Exception {
                if (cancelRequest.isDone()) {
                    return;
                }
                final RMap<String, T> canceledRequests = BaseRemoteService.this.getMap(mapName);
                final RFuture<T> future = canceledRequests.removeAsync(requestId);
                future.whenComplete((request, ex) -> {
                    final Object val$cancelRequest = cancelRequest;
                    final Object val$mapName = mapName;
                    final Object val$requestId = requestId;
                    if (!cancelRequest.isDone()) {
                        if (ex != null) {
                            BaseRemoteService.this.scheduleCheck(mapName, requestId, (CompletableFuture<Object>)cancelRequest);
                        }
                        else if (request == null) {
                            BaseRemoteService.this.scheduleCheck(mapName, requestId, (CompletableFuture<Object>)cancelRequest);
                        }
                        else {
                            cancelRequest.complete(request);
                        }
                    }
                });
            }
        }, 3000L, TimeUnit.MILLISECONDS);
    }
    
    protected String generateRequestId(final Object[] args) {
        return this.commandExecutor.getServiceManager().generateId();
    }
    
    protected abstract CompletableFuture<Boolean> addAsync(final String p0, final RemoteServiceRequest p1, final RemotePromise<Object> p2);
    
    protected abstract CompletableFuture<Boolean> removeAsync(final String p0, final String p1);
    
    protected long[] getMethodSignature(final Method method) {
        return this.methodSignaturesCache.computeIfAbsent(method, m -> {
            final String str = Arrays.stream(m.getParameterTypes()).map(c -> c.getName()).collect((Collector<? super Object, ?, String>)Collectors.joining());
            final ByteBuf buf = Unpooled.copiedBuffer((CharSequence)str, CharsetUtil.UTF_8);
            final long[] result = Hash.hash128(buf);
            buf.release();
            return result;
        });
    }
    
    protected <V> RBlockingQueue<V> getBlockingQueue(final String name, final Codec codec) {
        return new RedissonBlockingQueue<V>(codec, this.commandExecutor, name);
    }
}
