// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.command;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ClientConnectionsEntry;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisNodeNotFoundException;
import java.util.concurrent.CompletionException;
import java.util.function.Supplier;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonReference;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchResult;
import java.util.function.Function;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.SlotCallback;
import io.netty.util.ReferenceCountUtil;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import java.util.regex.Matcher;
import ru.elementcraft.commons.__libraries__.org.redisson.config.DefaultCommandMapper;
import java.util.Arrays;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import io.netty.buffer.ByteBuf;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.NodeSource;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.concurrent.ExecutionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.ObjectParams;
import java.util.regex.Pattern;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import org.slf4j.Logger;

public class CommandAsyncService implements CommandAsyncExecutor
{
    static final Logger log;
    final Codec codec;
    final ConnectionManager connectionManager;
    final RedissonObjectBuilder objectBuilder;
    final RedissonObjectBuilder.ReferenceType referenceType;
    private final int retryAttempts;
    private final int retryInterval;
    private final int responseTimeout;
    private final boolean trackChanges;
    private static final AtomicBoolean EVAL_SHA_RO_SUPPORTED;
    private static final AtomicReference<Boolean> WAIT_SUPPORTED;
    private static final Pattern COMMANDS_PATTERN;
    private static final AtomicBoolean SORT_RO_SUPPORTED;
    
    @Override
    public CommandAsyncExecutor copy(final boolean trackChanges) {
        return new CommandAsyncService(this, trackChanges);
    }
    
    protected CommandAsyncService(final CommandAsyncExecutor executor, final boolean trackChanges) {
        final CommandAsyncService service = (CommandAsyncService)executor;
        this.codec = service.codec;
        this.connectionManager = service.connectionManager;
        this.objectBuilder = service.objectBuilder;
        this.referenceType = service.referenceType;
        this.retryAttempts = service.retryAttempts;
        this.retryInterval = service.retryInterval;
        this.responseTimeout = service.responseTimeout;
        this.trackChanges = trackChanges;
    }
    
    @Override
    public CommandAsyncExecutor copy(final ObjectParams objectParams) {
        return new CommandAsyncService(this, objectParams);
    }
    
    protected CommandAsyncService(final CommandAsyncExecutor executor, final ObjectParams objectParams) {
        final CommandAsyncService service = (CommandAsyncService)executor;
        this.codec = service.codec;
        this.connectionManager = service.connectionManager;
        this.objectBuilder = service.objectBuilder;
        this.referenceType = service.referenceType;
        if (objectParams.getRetryAttempts() >= 0) {
            this.retryAttempts = objectParams.getRetryAttempts();
        }
        else {
            this.retryAttempts = this.connectionManager.getServiceManager().getConfig().getRetryAttempts();
        }
        if (objectParams.getRetryInterval() > 0) {
            this.retryInterval = objectParams.getRetryInterval();
        }
        else {
            this.retryInterval = this.connectionManager.getServiceManager().getConfig().getRetryInterval();
        }
        if (objectParams.getTimeout() > 0) {
            this.responseTimeout = objectParams.getTimeout();
        }
        else {
            this.responseTimeout = this.connectionManager.getServiceManager().getConfig().getTimeout();
        }
        this.trackChanges = false;
    }
    
    protected CommandAsyncService(final ConnectionManager connectionManager, final RedissonObjectBuilder objectBuilder, final RedissonObjectBuilder.ReferenceType referenceType) {
        this.connectionManager = connectionManager;
        this.objectBuilder = objectBuilder;
        this.referenceType = referenceType;
        this.codec = connectionManager.getServiceManager().getCfg().getCodec();
        this.retryAttempts = connectionManager.getServiceManager().getConfig().getRetryAttempts();
        this.retryInterval = connectionManager.getServiceManager().getConfig().getRetryInterval();
        this.responseTimeout = connectionManager.getServiceManager().getConfig().getTimeout();
        this.trackChanges = false;
    }
    
    @Override
    public ConnectionManager getConnectionManager() {
        return this.connectionManager;
    }
    
    private boolean isRedissonReferenceSupportEnabled() {
        return this.objectBuilder != null;
    }
    
    @Override
    public <V> V getNow(final CompletableFuture<V> future) {
        try {
            return future.getNow(null);
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    @Override
    public <V> void transfer(final CompletionStage<V> future1, final CompletableFuture<V> future2) {
        future1.whenComplete((res, e) -> {
            if (e != null) {
                future2.completeExceptionally(e);
            }
            else {
                future2.complete(res);
            }
        });
    }
    
    @Override
    public <V> V get(final RFuture<V> future) {
        if (Thread.currentThread().getName().startsWith("redisson-netty")) {
            throw new IllegalStateException("Sync methods can't be invoked from async/rx/reactive listeners");
        }
        try {
            return future.toCompletableFuture().get();
        }
        catch (final InterruptedException e) {
            future.cancel(true);
            Thread.currentThread().interrupt();
            throw new RedisException(e);
        }
        catch (final ExecutionException e2) {
            throw this.convertException(e2);
        }
    }
    
    @Override
    public <V> V get(final CompletableFuture<V> future) {
        if (Thread.currentThread().getName().startsWith("redisson-netty")) {
            throw new IllegalStateException("Sync methods can't be invoked from async/rx/reactive listeners");
        }
        try {
            return future.get();
        }
        catch (final InterruptedException e) {
            future.cancel(true);
            Thread.currentThread().interrupt();
            throw new RedisException(e);
        }
        catch (final ExecutionException e2) {
            throw this.convertException(e2);
        }
    }
    
    @Override
    public <V> V getInterrupted(final RFuture<V> future) throws InterruptedException {
        try {
            return future.toCompletableFuture().get();
        }
        catch (final InterruptedException e) {
            future.toCompletableFuture().completeExceptionally(e);
            throw e;
        }
        catch (final ExecutionException e2) {
            throw this.convertException(e2);
        }
    }
    
    @Override
    public <V> V getInterrupted(final CompletableFuture<V> future) throws InterruptedException {
        try {
            return future.get();
        }
        catch (final InterruptedException e) {
            future.completeExceptionally(e);
            throw e;
        }
        catch (final ExecutionException e2) {
            throw this.convertException(e2);
        }
    }
    
    protected <R> CompletableFuture<R> createPromise() {
        return new CompletableFuture<R>();
    }
    
    @Override
    public <T, R> RFuture<R> readAsync(final RedisClient client, final MasterSlaveEntry entry, final Codec codec, final RedisCommand<T> command, final Object... params) {
        return this.async(true, new NodeSource(entry, client), codec, command, params, false, false);
    }
    
    @Override
    public <T, R> RFuture<R> readAsync(final RedisClient client, final String name, final Codec codec, final RedisCommand<T> command, final Object... params) {
        final int slot = this.connectionManager.calcSlot(name);
        return this.async(true, new NodeSource(slot, client), codec, command, params, false, false);
    }
    
    @Override
    public <T, R> RFuture<R> readAsync(final RedisClient client, final byte[] key, final Codec codec, final RedisCommand<T> command, final Object... params) {
        final int slot = this.connectionManager.calcSlot(key);
        return this.async(true, new NodeSource(slot, client), codec, command, params, false, false);
    }
    
    @Override
    public <T, R> RFuture<R> readAsync(final RedisClient client, final Codec codec, final RedisCommand<T> command, final Object... params) {
        return this.async(true, new NodeSource(client), codec, command, params, false, false);
    }
    
    @Override
    public <T, R> RFuture<R> readRandomAsync(final Codec codec, final RedisCommand<T> command, final Object... params) {
        final CompletableFuture<R> mainPromise = this.createPromise();
        final List<RedisClient> nodes = this.connectionManager.getEntrySet().stream().map(e -> e.getClient()).collect((Collector<? super Object, ?, List<RedisClient>>)Collectors.toList());
        Collections.shuffle(nodes);
        this.retryReadRandomAsync(codec, command, mainPromise, nodes, params);
        return new CompletableFutureWrapper<R>(mainPromise);
    }
    
    @Override
    public <T, R> RFuture<R> readRandomAsync(final RedisClient client, final Codec codec, final RedisCommand<T> command, final Object... params) {
        final CompletableFuture<R> mainPromise = this.createPromise();
        final List<RedisClient> list = new ArrayList<RedisClient>(1);
        list.add(client);
        this.retryReadRandomAsync(codec, command, mainPromise, list, params);
        return new CompletableFutureWrapper<R>(mainPromise);
    }
    
    private <R, T> void retryReadRandomAsync(final Codec codec, final RedisCommand<T> command, final CompletableFuture<R> mainPromise, final List<RedisClient> nodes, final Object... params) {
        final RedisClient client = nodes.remove(0);
        final MasterSlaveEntry masterSlaveEntry = this.connectionManager.getEntry(client);
        final RFuture<R> attemptPromise = this.async(true, new NodeSource(masterSlaveEntry, client), codec, command, params, false, false);
        attemptPromise.whenComplete((res, e) -> {
            if (e == null) {
                if (res == null) {
                    if (nodes.isEmpty()) {
                        mainPromise.complete(null);
                    }
                    else {
                        this.retryReadRandomAsync(codec, (RedisCommand<Object>)command, (CompletableFuture<Object>)mainPromise, nodes, params);
                    }
                }
                else {
                    mainPromise.complete(res);
                }
            }
            else {
                mainPromise.completeExceptionally(e);
            }
        });
    }
    
    @Override
    public <T> RFuture<Void> writeAllVoidAsync(final RedisCommand<T> command, final Object... params) {
        final List<CompletableFuture<Void>> futures = this.writeAllAsync(StringCodec.INSTANCE, command, params);
        final CompletableFuture<Void> f = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public <R> List<CompletableFuture<R>> writeAllAsync(final RedisCommand<?> command, final Object... params) {
        return this.writeAllAsync(this.codec, command, params);
    }
    
    @Override
    public <R> List<CompletableFuture<R>> writeAllAsync(final Codec codec, final RedisCommand<?> command, final Object... params) {
        final List<CompletableFuture<R>> futures = this.connectionManager.getEntrySet().stream().map(e -> {
            final RFuture<R> f = this.async(false, new NodeSource(e), codec, (RedisCommand<Object>)command, params, true, false);
            return f.toCompletableFuture();
        }).collect((Collector<? super Object, ?, List<CompletableFuture<R>>>)Collectors.toList());
        return futures;
    }
    
    @Override
    public <R> List<CompletableFuture<R>> readAllAsync(final Codec codec, final RedisCommand<?> command, final Object... params) {
        final List<CompletableFuture<R>> futures = this.connectionManager.getEntrySet().stream().map(e -> {
            final RFuture<R> f = this.async(true, new NodeSource(e), codec, (RedisCommand<Object>)command, params, true, false);
            return f.toCompletableFuture();
        }).collect((Collector<? super Object, ?, List<CompletableFuture<R>>>)Collectors.toList());
        return futures;
    }
    
    @Override
    public <R> List<CompletableFuture<R>> readAllAsync(final RedisCommand<?> command, final Object... params) {
        return this.readAllAsync(this.codec, command, params);
    }
    
    @Override
    public <R> List<CompletableFuture<R>> executeAllAsync(final MasterSlaveEntry entry, final RedisCommand<?> command, final Object... params) {
        final List<CompletableFuture<R>> futures = new ArrayList<CompletableFuture<R>>();
        final RFuture<R> promise = this.async(false, new NodeSource(entry), this.codec, command, params, true, false);
        futures.add(promise.toCompletableFuture());
        entry.getAllEntries().stream().filter(c -> c.getNodeType() == NodeType.SLAVE && !c.isFreezed()).forEach(c -> {
            final RFuture<R> slavePromise = this.async(true, new NodeSource(entry, c.getClient()), this.codec, (RedisCommand<Object>)command, params, true, false);
            futures.add(slavePromise.toCompletableFuture());
            return;
        });
        return futures;
    }
    
    @Override
    public <R> List<CompletableFuture<R>> executeAllAsync(final RedisCommand<?> command, final Object... params) {
        final Collection<MasterSlaveEntry> nodes = this.connectionManager.getEntrySet();
        final List<CompletableFuture<R>> futures = new ArrayList<CompletableFuture<R>>();
        nodes.forEach(e -> {
            final RFuture<R> promise = this.async(false, new NodeSource(e), this.codec, (RedisCommand<Object>)command, params, true, false);
            futures.add(promise.toCompletableFuture());
            e.getAllEntries().stream().filter(c -> c.getNodeType() == NodeType.SLAVE && !c.isFreezed()).forEach(c -> {
                final RFuture<R> slavePromise = this.async(true, new NodeSource(e, c.getClient()), this.codec, (RedisCommand<Object>)command, params, true, false);
                futures.add(slavePromise.toCompletableFuture());
            });
            return;
        });
        return futures;
    }
    
    @Override
    public RedisException convertException(final ExecutionException e) {
        if (e.getCause() instanceof RedisException) {
            return (RedisException)e.getCause();
        }
        return new RedisException("Unexpected exception while processing command", e.getCause());
    }
    
    private NodeSource getNodeSource(final String key) {
        final int slot = this.connectionManager.calcSlot(key);
        return new NodeSource(slot);
    }
    
    private NodeSource getNodeSource(final byte[] key) {
        final int slot = this.connectionManager.calcSlot(key);
        return new NodeSource(slot);
    }
    
    private NodeSource getNodeSource(final ByteBuf key) {
        final int slot = this.connectionManager.calcSlot(key);
        return new NodeSource(slot);
    }
    
    @Override
    public <T, R> RFuture<R> readAsync(final String key, final Codec codec, final RedisCommand<T> command, final Object... params) {
        final NodeSource source = this.getNodeSource(key);
        return this.async(true, source, codec, command, params, false, false);
    }
    
    @Override
    public <T, R> RFuture<R> readAsync(final byte[] key, final Codec codec, final RedisCommand<T> command, final Object... params) {
        final NodeSource source = this.getNodeSource(key);
        return this.async(true, source, codec, command, params, false, false);
    }
    
    @Override
    public <T, R> RFuture<R> readAsync(final ByteBuf key, final Codec codec, final RedisCommand<T> command, final Object... params) {
        final NodeSource source = this.getNodeSource(key);
        return this.async(true, source, codec, command, params, false, false);
    }
    
    @Override
    public <T, R> RFuture<R> readAsync(final MasterSlaveEntry entry, final Codec codec, final RedisCommand<T> command, final Object... params) {
        return this.async(true, new NodeSource(entry), codec, command, params, false, false);
    }
    
    @Override
    public <T, R> RFuture<R> writeAsync(final RedisClient client, final Codec codec, final RedisCommand<T> command, final Object... params) {
        final MasterSlaveEntry entry = this.getConnectionManager().getEntry(client);
        return this.writeAsync(entry, codec, command, params);
    }
    
    @Override
    public <T, R> RFuture<R> writeAsync(final MasterSlaveEntry entry, final Codec codec, final RedisCommand<T> command, final Object... params) {
        return this.async(false, new NodeSource(entry), codec, command, params, false, false);
    }
    
    @Override
    public <T, R> RFuture<R> readAsync(final String key, final RedisCommand<T> command, final Object... params) {
        return this.readAsync(key, this.codec, command, params);
    }
    
    @Override
    public <T, R> RFuture<R> evalReadAsync(final String key, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        final NodeSource source = this.getNodeSource(key);
        return this.evalAsync(source, true, codec, evalCommandType, script, keys, false, params);
    }
    
    @Override
    public <T, R> RFuture<R> evalReadAsync(final MasterSlaveEntry entry, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        return this.evalAsync(new NodeSource(entry), true, codec, evalCommandType, script, keys, false, params);
    }
    
    @Override
    public <T, R> RFuture<R> evalReadAsync(final RedisClient client, final String name, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        final int slot = this.connectionManager.calcSlot(name);
        return this.evalAsync(new NodeSource(slot, client), true, codec, evalCommandType, script, keys, false, params);
    }
    
    @Override
    public <T, R> RFuture<R> evalReadAsync(final RedisClient client, final MasterSlaveEntry entry, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        return this.evalAsync(new NodeSource(entry, client), true, codec, evalCommandType, script, keys, false, params);
    }
    
    @Override
    public <T, R> RFuture<R> evalWriteAsync(final String key, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        final NodeSource source = this.getNodeSource(key);
        return this.evalAsync(source, false, codec, evalCommandType, script, keys, false, params);
    }
    
    @Override
    public <T, R> RFuture<R> evalWriteAsync(final ByteBuf key, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        final NodeSource source = this.getNodeSource(key);
        return this.evalAsync(source, false, codec, evalCommandType, script, keys, false, params);
    }
    
    @Override
    public <T, R> RFuture<R> evalReadAsync(final ByteBuf key, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        final NodeSource source = this.getNodeSource(key);
        return this.evalAsync(source, true, codec, evalCommandType, script, keys, false, params);
    }
    
    @Override
    public <T, R> RFuture<R> evalWriteNoRetryAsync(final String key, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        final NodeSource source = this.getNodeSource(key);
        return this.evalAsync(source, false, codec, evalCommandType, script, keys, true, params);
    }
    
    @Override
    public <T, R> RFuture<R> evalWriteAsync(final MasterSlaveEntry entry, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        return this.evalAsync(new NodeSource(entry), false, codec, evalCommandType, script, keys, false, params);
    }
    
    private RFuture<String> loadScript(final RedisClient client, final String script) {
        final MasterSlaveEntry entry = this.getConnectionManager().getEntry(client);
        if (entry.getClient().equals(client)) {
            return this.writeAsync(entry, StringCodec.INSTANCE, RedisCommands.SCRIPT_LOAD, script);
        }
        return this.readAsync(client, StringCodec.INSTANCE, RedisCommands.SCRIPT_LOAD, script);
    }
    
    protected boolean isEvalCacheActive() {
        return this.connectionManager.getServiceManager().getCfg().isUseScriptCache();
    }
    
    protected final List<Object> copy(final List<Object> params) {
        final List<Object> result = new ArrayList<Object>(params.size());
        for (final Object object : params) {
            if (object instanceof ByteBuf) {
                final ByteBuf b = (ByteBuf)object;
                final ByteBuf nb = b.copy();
                result.add(nb);
            }
            else {
                result.add(object);
            }
        }
        return result;
    }
    
    protected final Object[] copy(final Object[] params) {
        return this.copy(Arrays.asList(params)).toArray();
    }
    
    @Override
    public boolean isEvalShaROSupported() {
        return CommandAsyncService.EVAL_SHA_RO_SUPPORTED.get();
    }
    
    @Override
    public void setEvalShaROSupported(final boolean value) {
        CommandAsyncService.EVAL_SHA_RO_SUPPORTED.set(value);
    }
    
    private String map(String script) {
        if (this.getServiceManager().getConfig().getCommandMapper() instanceof DefaultCommandMapper) {
            return script;
        }
        final Matcher matcher = CommandAsyncService.COMMANDS_PATTERN.matcher(script);
        while (matcher.find()) {
            final String command = matcher.group(1);
            final String mapped = this.getServiceManager().getConfig().getCommandMapper().map(command);
            if (!command.equalsIgnoreCase(mapped)) {
                script = script.replace(command, mapped);
            }
        }
        return script;
    }
    
    public <T, R> RFuture<R> evalAsync(final NodeSource nodeSource, final boolean readOnlyMode, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final boolean noRetry, final Object... params) {
        final String mappedScript = this.map(script);
        if (this.isEvalCacheActive() && evalCommandType.getName().equals("EVAL")) {
            final CompletableFuture<R> mainPromise = new CompletableFuture<R>();
            final List<Object> keysCopy = this.copy(keys);
            final Object[] paramsCopy = this.copy(params);
            final CompletableFuture<R> promise = new CompletableFuture<R>();
            final String sha1 = this.getServiceManager().calcSHA(mappedScript);
            RedisCommand cmd;
            if (readOnlyMode && CommandAsyncService.EVAL_SHA_RO_SUPPORTED.get()) {
                cmd = new RedisCommand((RedisCommand<R>)evalCommandType, "EVALSHA_RO");
            }
            else {
                cmd = new RedisCommand((RedisCommand<R>)evalCommandType, "EVALSHA");
            }
            final List<Object> args = new ArrayList<Object>(2 + keys.size() + params.length);
            args.add(sha1);
            args.add(keys.size());
            args.addAll(keys);
            args.addAll(Arrays.asList(params));
            final RedisExecutor<T, R> executor = new RedisExecutor<T, R>(readOnlyMode, nodeSource, codec, cmd, args.toArray(), promise, false, this.connectionManager, this.objectBuilder, this.referenceType, noRetry, this.retryAttempts, this.retryInterval, this.responseTimeout, this.trackChanges);
            executor.execute();
            promise.whenComplete((res, e) -> {
                if (e != null) {
                    if (e.getMessage().startsWith("ERR unknown command")) {
                        CommandAsyncService.EVAL_SHA_RO_SUPPORTED.set(false);
                        final RFuture<R> future = this.evalAsync(nodeSource, readOnlyMode, codec, (RedisCommand<Object>)evalCommandType, mappedScript, keysCopy, noRetry, paramsCopy);
                        this.transfer(future.toCompletableFuture(), mainPromise);
                    }
                    else if (e.getMessage().startsWith("NOSCRIPT")) {
                        final RFuture<String> loadFuture = this.loadScript(executor.getRedisClient(), mappedScript);
                        loadFuture.whenComplete((r, ex) -> {
                            if (ex != null) {
                                this.free(keysCopy);
                                this.free(paramsCopy);
                                mainPromise.completeExceptionally(ex);
                            }
                            else {
                                final List<Object> newargs = new ArrayList<Object>(2 + keys.size() + params.length);
                                newargs.add(sha1);
                                newargs.add(keys.size());
                                newargs.addAll(keysCopy);
                                newargs.addAll(Arrays.asList(paramsCopy));
                                NodeSource ns = nodeSource;
                                if (ns.getRedisClient() == null) {
                                    ns = new NodeSource(nodeSource, executor.getRedisClient());
                                }
                                final RFuture<R> future2 = this.async(readOnlyMode, ns, codec, (RedisCommand<Object>)cmd, newargs.toArray(), false, noRetry);
                                this.transfer(future2.toCompletableFuture(), mainPromise);
                            }
                        });
                    }
                    else {
                        this.free(keysCopy);
                        this.free(paramsCopy);
                        mainPromise.completeExceptionally(e);
                    }
                    return;
                }
                else {
                    this.free(keysCopy);
                    this.free(paramsCopy);
                    mainPromise.complete(res);
                    return;
                }
            });
            return new CompletableFutureWrapper<R>(mainPromise);
        }
        final List<Object> args2 = new ArrayList<Object>(2 + keys.size() + params.length);
        args2.add(mappedScript);
        args2.add(keys.size());
        args2.addAll(keys);
        args2.addAll(Arrays.asList(params));
        return this.async(readOnlyMode, nodeSource, codec, evalCommandType, args2.toArray(), false, noRetry);
    }
    
    @Override
    public <T, R> RFuture<R> writeAsync(final String key, final RedisCommand<T> command, final Object... params) {
        return this.writeAsync(key, this.codec, command, params);
    }
    
    @Override
    public <T, R> RFuture<R> writeAsync(final String key, final Codec codec, final RedisCommand<T> command, final Object... params) {
        final NodeSource source = this.getNodeSource(key);
        return this.async(false, source, codec, command, params, false, false);
    }
    
    @Override
    public <T, R> RFuture<R> writeAsync(final byte[] key, final Codec codec, final RedisCommand<T> command, final Object... params) {
        final NodeSource source = this.getNodeSource(key);
        return this.async(false, source, codec, command, params, false, false);
    }
    
    @Override
    public <T, R> RFuture<R> writeAsync(final ByteBuf key, final Codec codec, final RedisCommand<T> command, final Object... params) {
        final NodeSource source = this.getNodeSource(key);
        return this.async(false, source, codec, command, params, false, false);
    }
    
    public <V, R> RFuture<R> async(boolean readOnlyMode, final NodeSource source, final Codec codec, final RedisCommand<V> command, final Object[] params, final boolean ignoreRedirect, final boolean noRetry) {
        final RedisCommand<V> cmnd = this.getServiceManager().resp3(command);
        if (readOnlyMode && cmnd.getName().equals("SORT") && !CommandAsyncService.SORT_RO_SUPPORTED.get()) {
            readOnlyMode = false;
        }
        else if (readOnlyMode && cmnd.getName().equals("SORT") && CommandAsyncService.SORT_RO_SUPPORTED.get()) {
            final RedisCommand cmd = new RedisCommand("SORT_RO", (MultiDecoder<R>)cmnd.getReplayMultiDecoder());
            final CompletableFuture<R> mainPromise = this.createPromise();
            final RedisExecutor<V, R> executor = new RedisExecutor<V, R>(readOnlyMode, source, codec, cmd, params, mainPromise, ignoreRedirect, this.connectionManager, this.objectBuilder, this.referenceType, noRetry, this.retryAttempts, this.retryInterval, this.responseTimeout, this.trackChanges);
            executor.execute();
            final CompletableFuture<R> result = new CompletableFuture<R>();
            mainPromise.whenComplete((r, e) -> {
                if (e != null && e.getMessage().startsWith("ERR unknown command")) {
                    CommandAsyncService.SORT_RO_SUPPORTED.set(false);
                    final RFuture<R> future = this.async(false, source, codec, (RedisCommand<Object>)command, params, ignoreRedirect, noRetry);
                    this.transfer(future.toCompletableFuture(), result);
                    return;
                }
                else {
                    this.transfer(mainPromise, (CompletableFuture<Object>)result);
                    return;
                }
            });
            return new CompletableFutureWrapper<R>(result);
        }
        final CompletableFuture<R> mainPromise2 = this.createPromise();
        final RedisExecutor<V, R> executor2 = new RedisExecutor<V, R>(readOnlyMode, source, codec, cmnd, params, mainPromise2, ignoreRedirect, this.connectionManager, this.objectBuilder, this.referenceType, noRetry, this.retryAttempts, this.retryInterval, this.responseTimeout, this.trackChanges);
        executor2.execute();
        return new CompletableFutureWrapper<R>(mainPromise2);
    }
    
    private void free(final Object[] params) {
        for (final Object obj : params) {
            ReferenceCountUtil.safeRelease(obj);
        }
    }
    
    private void free(final List<Object> params) {
        for (final Object obj : params) {
            ReferenceCountUtil.safeRelease(obj);
        }
    }
    
    @Override
    public <T, R> RFuture<R> readBatchedAsync(final Codec codec, final RedisCommand<T> command, final SlotCallback<T, R> callback, final Object... keys) {
        return this.executeBatchedAsync(true, codec, command, callback, keys);
    }
    
    @Override
    public <T, R> RFuture<R> writeBatchedAsync(final Codec codec, final RedisCommand<T> command, final SlotCallback<T, R> callback, final Object... keys) {
        return this.executeBatchedAsync(false, codec, command, callback, keys);
    }
    
    @Override
    public <T, R> RFuture<R> evalWriteBatchedAsync(final Codec codec, final RedisCommand<T> command, final String script, final List<Object> keys, final SlotCallback<T, R> callback) {
        return this.evalBatchedAsync(false, codec, command, script, keys, callback);
    }
    
    @Override
    public <T, R> RFuture<R> evalReadBatchedAsync(final Codec codec, final RedisCommand<T> command, final String script, final List<Object> keys, final SlotCallback<T, R> callback) {
        return this.evalBatchedAsync(true, codec, command, script, keys, callback);
    }
    
    private <T, R> RFuture<R> evalBatchedAsync(final boolean readOnly, final Codec codec, final RedisCommand<T> command, final String script, final List<Object> keys, final SlotCallback<T, R> callback) {
        if (this.getServiceManager().getCfg().isClusterConfig()) {
            Map<MasterSlaveEntry, Map<Integer, List<Object>>> entry2keys;
            if (keys.isEmpty()) {
                entry2keys = this.connectionManager.getEntrySet().stream().collect(Collectors.toMap((Function<? super MasterSlaveEntry, ? extends MasterSlaveEntry>)Function.identity(), e -> Collections.singletonMap(0, new ArrayList())));
            }
            else {
                entry2keys = keys.stream().collect((Collector<? super Object, ?, Map<MasterSlaveEntry, Map<Integer, List<Object>>>>)Collectors.groupingBy(k -> {
                    int slot;
                    if (k instanceof String) {
                        slot = this.connectionManager.calcSlot((String)k);
                    }
                    else if (k instanceof ByteBuf) {
                        slot = this.connectionManager.calcSlot((ByteBuf)k);
                    }
                    else {
                        throw new IllegalArgumentException();
                    }
                    return this.connectionManager.getWriteEntry(slot);
                }, Collectors.groupingBy(k -> {
                    if (k instanceof String) {
                        return Integer.valueOf(this.connectionManager.calcSlot((String)k));
                    }
                    else if (k instanceof ByteBuf) {
                        return Integer.valueOf(this.connectionManager.calcSlot((ByteBuf)k));
                    }
                    else {
                        throw new IllegalArgumentException();
                    }
                }, (Collector<? super Object, ?, List<? super Object>>)Collectors.toList())));
            }
            final List<CompletableFuture<?>> futures = new ArrayList<CompletableFuture<?>>();
            for (final Map.Entry<MasterSlaveEntry, Map<Integer, List<Object>>> entry : entry2keys.entrySet()) {
                CommandBatchService executorService;
                if (this instanceof CommandBatchService) {
                    executorService = (CommandBatchService)this;
                }
                else {
                    executorService = new CommandBatchService(this);
                }
                for (final List<Object> groupedKeys : entry.getValue().values()) {
                    RedisCommand<T> c = command;
                    final RedisCommand<T> newCommand = callback.createCommand(groupedKeys);
                    if (newCommand != null) {
                        c = newCommand;
                    }
                    final Object[] keysArray = callback.createKeys(entry.getKey(), groupedKeys);
                    final Object[] paramsArray = callback.createParams(Collections.emptyList());
                    RFuture<T> f;
                    if (readOnly) {
                        f = executorService.evalReadAsync(entry.getKey(), codec, c, script, Arrays.asList(keysArray), paramsArray);
                    }
                    else {
                        f = executorService.evalWriteAsync(entry.getKey(), codec, c, script, Arrays.asList(keysArray), paramsArray);
                    }
                    futures.add(f.toCompletableFuture());
                }
                if (!(this instanceof CommandBatchService)) {
                    executorService.executeAsync();
                }
            }
            final CompletableFuture<Void> future = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
            final CompletableFuture<R> result = future.thenApply(r -> {
                final List<Object> res = (List<Object>)futures.stream().map(e -> e.join()).collect(Collectors.toList());
                return callback.onResult(res);
            });
            return new CompletableFutureWrapper<R>(result);
        }
        final Object[] keysArray2 = callback.createKeys(null, keys);
        final Object[] paramsArray2 = callback.createParams(Collections.emptyList());
        if (readOnly) {
            return this.evalReadAsync((String)null, codec, command, script, Arrays.asList(keysArray2), paramsArray2);
        }
        return this.evalWriteAsync((String)null, codec, command, script, Arrays.asList(keysArray2), paramsArray2);
    }
    
    private <T, R> RFuture<R> executeBatchedAsync(final boolean readOnly, final Codec codec, final RedisCommand<T> command, final SlotCallback<T, R> callback, final Object[] keys) {
        if (!this.getServiceManager().getCfg().isClusterConfig()) {
            final Object[] params = callback.createParams(Arrays.asList(keys));
            CompletionStage<R> f;
            if (readOnly) {
                f = (CompletionStage<R>)this.readAsync((String)null, codec, command, params);
            }
            else {
                f = (CompletionStage<R>)this.writeAsync((String)null, codec, command, params);
            }
            f = f.thenApply(r -> callback.onResult(Collections.singletonList(r)));
            return new CompletableFutureWrapper<R>(f);
        }
        final Map<MasterSlaveEntry, Map<Integer, List<Object>>> entry2keys = Arrays.stream(keys).collect((Collector<? super Object, ?, Map<MasterSlaveEntry, Map<Integer, List<Object>>>>)Collectors.groupingBy(k -> {
            int slot;
            if (k instanceof String) {
                slot = this.connectionManager.calcSlot((String)k);
            }
            else if (k instanceof ByteBuf) {
                slot = this.connectionManager.calcSlot((ByteBuf)k);
            }
            else {
                throw new IllegalArgumentException();
            }
            return this.connectionManager.getWriteEntry(slot);
        }, Collectors.groupingBy(k -> {
            if (k instanceof String) {
                return Integer.valueOf(this.connectionManager.calcSlot((String)k));
            }
            else if (k instanceof ByteBuf) {
                return Integer.valueOf(this.connectionManager.calcSlot((ByteBuf)k));
            }
            else {
                throw new IllegalArgumentException();
            }
        }, (Collector<? super Object, ?, List<? super Object>>)Collectors.toList())));
        final List<CompletableFuture<?>> futures = new ArrayList<CompletableFuture<?>>();
        final List<CompletableFuture<?>> mainFutures = new ArrayList<CompletableFuture<?>>();
        for (final Map.Entry<MasterSlaveEntry, Map<Integer, List<Object>>> entry : entry2keys.entrySet()) {
            CommandBatchService executorService;
            if (this instanceof CommandBatchService) {
                executorService = (CommandBatchService)this;
            }
            else {
                executorService = new CommandBatchService(this);
            }
            for (final List<Object> groupedKeys : entry.getValue().values()) {
                RedisCommand<T> c = command;
                final RedisCommand<T> newCommand = callback.createCommand(groupedKeys);
                if (newCommand != null) {
                    c = newCommand;
                }
                final Object[] params2 = callback.createParams(groupedKeys);
                RFuture<T> f2;
                if (readOnly) {
                    f2 = executorService.readAsync(entry.getKey(), codec, c, params2);
                }
                else {
                    f2 = executorService.writeAsync(entry.getKey(), codec, c, params2);
                }
                futures.add(f2.toCompletableFuture());
            }
            if (!(this instanceof CommandBatchService)) {
                final RFuture<BatchResult<?>> f3 = executorService.executeAsync();
                mainFutures.add(f3.toCompletableFuture());
            }
        }
        CompletableFuture<Void> future;
        if (!mainFutures.isEmpty()) {
            future = CompletableFuture.allOf((CompletableFuture<?>[])mainFutures.toArray(new CompletableFuture[0]));
        }
        else {
            future = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        }
        final CompletableFuture<R> result = future.thenApply(r -> {
            final List<Object> res = (List<Object>)futures.stream().filter(e -> !e.isCompletedExceptionally() && e.getNow(null) != null).map(e -> e.join()).collect(Collectors.toList());
            return callback.onResult(res);
        });
        return new CompletableFutureWrapper<R>(result);
    }
    
    @Override
    public RedissonObjectBuilder getObjectBuilder() {
        return this.objectBuilder;
    }
    
    @Override
    public ServiceManager getServiceManager() {
        return this.connectionManager.getServiceManager();
    }
    
    @Override
    public ByteBuf encode(final Codec codec, Object value) {
        if (this.isRedissonReferenceSupportEnabled()) {
            final RedissonReference reference = this.getObjectBuilder().toReference(value);
            if (reference != null) {
                value = reference;
            }
        }
        try {
            return codec.getValueEncoder().encode(value);
        }
        catch (final IOException e) {
            throw new IllegalArgumentException(e);
        }
    }
    
    @Override
    public ByteBuf encodeMapKey(final Codec codec, Object value) {
        if (this.isRedissonReferenceSupportEnabled()) {
            final RedissonReference reference = this.getObjectBuilder().toReference(value);
            if (reference != null) {
                value = reference;
            }
        }
        try {
            return codec.getMapKeyEncoder().encode(value);
        }
        catch (final IOException e) {
            throw new IllegalArgumentException(e);
        }
    }
    
    @Override
    public ByteBuf encodeMapValue(final Codec codec, Object value) {
        if (this.isRedissonReferenceSupportEnabled()) {
            final RedissonReference reference = this.getObjectBuilder().toReference(value);
            if (reference != null) {
                value = reference;
            }
        }
        try {
            return codec.getMapValueEncoder().encode(value);
        }
        catch (final IOException e) {
            throw new IllegalArgumentException(e);
        }
    }
    
    @Override
    public <V> RFuture<V> pollFromAnyAsync(final String name, final Codec codec, final RedisCommand<?> command, final long secondsTimeout, final String... queueNames) {
        final List<String> mappedNames = Arrays.stream(queueNames).map(m -> this.connectionManager.getServiceManager().getConfig().getNameMapper().map(m)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        if (this.getServiceManager().getCfg().isClusterConfig() && queueNames.length > 0) {
            final AtomicReference<Iterator<String>> ref = new AtomicReference<Iterator<String>>();
            final List<String> names = new ArrayList<String>();
            names.add(name);
            names.addAll(mappedNames);
            ref.set(names.iterator());
            final AtomicLong counter = new AtomicLong(secondsTimeout);
            final CompletionStage<V> result = this.poll(codec, ref, names, counter, command);
            return new CompletableFutureWrapper<V>(result);
        }
        final List<Object> params = new ArrayList<Object>(queueNames.length + 1);
        params.add(name);
        params.addAll(mappedNames);
        params.add(secondsTimeout);
        return this.writeAsync(name, codec, command, params.toArray());
    }
    
    private <V> CompletionStage<V> poll(final Codec codec, final AtomicReference<Iterator<String>> ref, final List<String> names, final AtomicLong counter, final RedisCommand<?> command) {
        if (ref.get().hasNext()) {
            final String currentName = ref.get().next();
            final RFuture<V> future = this.writeAsync(currentName, codec, command, currentName, 1);
            return future.thenCompose(res -> {
                if (res != null) {
                    return CompletableFuture.completedFuture(res);
                }
                else if (counter.decrementAndGet() == 0L) {
                    return CompletableFuture.completedFuture((Object)null);
                }
                else {
                    return this.poll(codec, ref, names, counter, command);
                }
            });
        }
        ref.set(names.iterator());
        return (CompletionStage<V>)this.poll(codec, ref, names, counter, command);
    }
    
    @Override
    public <T> CompletionStage<T> handleNoSync(final CompletionStage<T> stage, final Supplier<CompletionStage<?>> supplier) {
        final CompletionStage<T> s = stage.handle((r, ex) -> {
            if (ex != null) {
                if (ex.getCause() != null && ex.getCause().getMessage() != null && ex.getCause().getMessage().equals("None of slaves were synced")) {
                    return supplier.get().handle((r1, e) -> {
                        if (e != null) {
                            if (e.getCause() != null && e.getCause().getMessage() != null && e.getCause().getMessage().equals("None of slaves were synced")) {
                                throw new CompletionException(ex.getCause());
                            }
                            else if (e.getCause() != null) {
                                e.getCause().addSuppressed(ex.getCause());
                            }
                            else {
                                e.addSuppressed(ex.getCause());
                            }
                        }
                        throw new CompletionException(ex.getCause());
                    });
                }
                else if (ex.getCause() != null) {
                    throw new CompletionException(ex.getCause());
                }
                else {
                    throw new CompletionException(ex);
                }
            }
            else {
                return CompletableFuture.completedFuture(r);
            }
        }).thenCompose(f -> f);
        return s;
    }
    
    @Override
    public <T> RFuture<T> syncedEvalWithRetry(final String key, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        return this.getServiceManager().execute(() -> this.syncedEval(key, codec, (RedisCommand<Object>)evalCommandType, script, keys, params));
    }
    
    @Override
    public <T> RFuture<T> syncedEvalNoRetry(final String key, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        return this.syncedEval(false, key, codec, evalCommandType, script, keys, params);
    }
    
    @Override
    public <T> RFuture<T> syncedEval(final String key, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        return this.syncedEval(true, key, codec, evalCommandType, script, keys, params);
    }
    
    private <T> RFuture<T> syncedEval(final boolean retry, final String key, final Codec codec, final RedisCommand<T> evalCommandType, final String script, final List<Object> keys, final Object... params) {
        if (!this.getServiceManager().getCfg().isSingleConfig() && !(this instanceof CommandBatchService) && (CommandAsyncService.WAIT_SUPPORTED.get() == null || CommandAsyncService.WAIT_SUPPORTED.get())) {
            CompletionStage<Integer> waitFuture = CompletableFuture.completedFuture(0);
            if (CommandAsyncService.WAIT_SUPPORTED.get() == null) {
                waitFuture = (CompletionStage<Integer>)this.writeAsync(key, RedisCommands.WAIT, 0, 0);
            }
            final CompletionStage<T> resFuture = waitFuture.handle((r2, ex2) -> {
                if (ex2 != null) {
                    if (ex2.getMessage().startsWith("ERR unknown command")) {
                        CommandAsyncService.WAIT_SUPPORTED.set(false);
                        final CompletionStage<Object> f = this.evalWriteAsync(key, codec, (RedisCommand<Object>)evalCommandType, script, keys, params);
                        return f;
                    }
                    else {
                        throw new CompletionException(ex2);
                    }
                }
                else {
                    CommandAsyncService.WAIT_SUPPORTED.set(true);
                    final MasterSlaveEntry e = this.connectionManager.getEntry(key);
                    if (e == null) {
                        new(java.util.concurrent.CompletionException.class)();
                        new RedisNodeNotFoundException("entry for " + key + " hasn't been discovered yet");
                        final RedisNodeNotFoundException cause;
                        new CompletionException(cause);
                        throw;
                    }
                    else {
                        final int slaves = e.getAvailableSlaves();
                        CompletionStage<Map<String, String>> replicationFuture;
                        if (slaves != -1) {
                            replicationFuture = CompletableFuture.completedFuture(Collections.singletonMap("connected_slaves", "" + slaves));
                        }
                        else {
                            replicationFuture = (CompletionStage<Map<String, String>>)this.writeAsync(e, StringCodec.INSTANCE, RedisCommands.INFO_REPLICATION, new Object[0]);
                        }
                        final CompletionStage<Object> resultFuture = replicationFuture.thenCompose(r -> {
                            final int availableSlaves = Integer.parseInt(r.getOrDefault("connected_slaves", "0"));
                            e.setAvailableSlaves(availableSlaves);
                            final CommandBatchService executorService = this.createCommandBatchService(availableSlaves);
                            final RFuture<Object> result = executorService.evalWriteAsync(key, codec, (RedisCommand<Object>)evalCommandType, script, keys, params);
                            if (executorService == this) {
                                return result;
                            }
                            else {
                                final RFuture<BatchResult<?>> future = executorService.executeAsync();
                                final CompletionStage<Object> f2 = future.handle((res, ex) -> {
                                    if (ex != null) {
                                        throw new CompletionException(ex);
                                    }
                                    else {
                                        if (res.getSyncedSlaves() < availableSlaves) {
                                            e.setAvailableSlaves(-1);
                                        }
                                        if (this.getServiceManager().getCfg().isCheckLockSyncedSlaves() && res.getSyncedSlaves() == 0 && availableSlaves > 0) {
                                            new CompletionException(new IllegalStateException("None of slaves were synced. Try to increase slavesSyncTimeout setting or set checkLockSyncedSlaves = false."));
                                            throw;
                                        }
                                        else {
                                            return this.getNow((CompletableFuture<CompletionStage<Object>>)result.toCompletableFuture());
                                        }
                                    }
                                });
                                return f2;
                            }
                        });
                        return resultFuture;
                    }
                }
            }).thenCompose(f -> f);
            return new CompletableFutureWrapper<T>(resFuture);
        }
        if (retry) {
            return this.evalWriteAsync(key, codec, evalCommandType, script, keys, params);
        }
        return this.evalWriteNoRetryAsync(key, codec, evalCommandType, script, keys, params);
    }
    
    protected CommandBatchService createCommandBatchService(final int availableSlaves) {
        final BatchOptions options = BatchOptions.defaults().sync(availableSlaves, Duration.ofMillis(this.getServiceManager().getCfg().getSlavesSyncTimeout()));
        return this.createCommandBatchService(options);
    }
    
    @Override
    public CommandBatchService createCommandBatchService(final BatchOptions options) {
        return new CommandBatchService(this, options);
    }
    
    @Override
    public boolean isTrackChanges() {
        return this.trackChanges;
    }
    
    static {
        log = LoggerFactory.getLogger((Class)CommandAsyncService.class);
        EVAL_SHA_RO_SUPPORTED = new AtomicBoolean(true);
        WAIT_SUPPORTED = new AtomicReference<Boolean>();
        COMMANDS_PATTERN = Pattern.compile("redis\\.call\\(['\"]{1}([\\w.]+)['\"]{1}");
        SORT_RO_SUPPORTED = new AtomicBoolean(true);
    }
}
