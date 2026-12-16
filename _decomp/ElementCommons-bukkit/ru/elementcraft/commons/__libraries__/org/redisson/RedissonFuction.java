// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import java.util.Arrays;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.FunctionStats;
import ru.elementcraft.commons.__libraries__.org.redisson.api.FunctionResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.FunctionMode;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.FunctionLibrary;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.ByteArrayCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFunction;

public class RedissonFuction implements RFunction
{
    private final Codec codec;
    private final CommandAsyncExecutor commandExecutor;
    
    public RedissonFuction(final CommandAsyncExecutor commandExecutor) {
        this.commandExecutor = commandExecutor;
        this.codec = commandExecutor.getServiceManager().getCfg().getCodec();
    }
    
    public RedissonFuction(final CommandAsyncExecutor commandExecutor, final Codec codec) {
        this.commandExecutor = commandExecutor;
        this.codec = commandExecutor.getServiceManager().getCodec(codec);
    }
    
    @Override
    public void delete(final String libraryName) {
        this.commandExecutor.get(this.deleteAsync(libraryName));
    }
    
    @Override
    public RFuture<Void> deleteAsync(final String libraryName) {
        return this.commandExecutor.writeAllVoidAsync(RedisCommands.FUNCTION_DELETE, libraryName);
    }
    
    @Override
    public byte[] dump() {
        return this.commandExecutor.get(this.dumpAsync());
    }
    
    @Override
    public RFuture<byte[]> dumpAsync() {
        return this.commandExecutor.readAsync((String)null, ByteArrayCodec.INSTANCE, RedisCommands.FUNCTION_DUMP, new Object[0]);
    }
    
    @Override
    public void flush() {
        this.commandExecutor.get(this.flushAsync());
    }
    
    @Override
    public RFuture<Void> flushAsync() {
        return this.commandExecutor.writeAllVoidAsync(RedisCommands.FUNCTION_FLUSH, new Object[0]);
    }
    
    @Override
    public void kill() {
        this.commandExecutor.get(this.killAsync());
    }
    
    @Override
    public RFuture<Void> killAsync() {
        final List<CompletableFuture<Void>> futures = this.commandExecutor.executeAllAsync(RedisCommands.FUNCTION_KILL, new Object[0]);
        final CompletableFuture<Void> f = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public List<FunctionLibrary> list() {
        return this.commandExecutor.get(this.listAsync());
    }
    
    @Override
    public RFuture<List<FunctionLibrary>> listAsync() {
        return this.commandExecutor.readAsync((String)null, ByteArrayCodec.INSTANCE, RedisCommands.FUNCTION_LIST, new Object[0]);
    }
    
    @Override
    public List<FunctionLibrary> list(final String namePattern) {
        return this.commandExecutor.get(this.listAsync(namePattern));
    }
    
    @Override
    public RFuture<List<FunctionLibrary>> listAsync(final String namePattern) {
        return this.commandExecutor.readAsync((String)null, ByteArrayCodec.INSTANCE, RedisCommands.FUNCTION_LIST, "LIBRARYNAME", namePattern);
    }
    
    @Override
    public void load(final String libraryName, final String code) {
        this.commandExecutor.get(this.loadAsync(libraryName, code));
    }
    
    @Override
    public RFuture<Void> loadAsync(final String libraryName, final String code) {
        return this.commandExecutor.writeAllVoidAsync(RedisCommands.FUNCTION_LOAD, "#!lua name=" + libraryName + " \n " + code);
    }
    
    @Override
    public void loadAndReplace(final String libraryName, final String code) {
        this.commandExecutor.get(this.loadAndReplaceAsync(libraryName, code));
    }
    
    @Override
    public RFuture<Void> loadAndReplaceAsync(final String libraryName, final String code) {
        return this.commandExecutor.writeAllVoidAsync(RedisCommands.FUNCTION_LOAD, "REPLACE", "#!lua name=" + libraryName + " \n " + code);
    }
    
    @Override
    public void restore(final byte[] payload) {
        this.commandExecutor.get(this.restoreAsync(payload));
    }
    
    @Override
    public RFuture<Void> restoreAsync(final byte[] payload) {
        return this.commandExecutor.writeAllVoidAsync(RedisCommands.FUNCTION_RESTORE, payload);
    }
    
    @Override
    public void restoreAndReplace(final byte[] payload) {
        this.commandExecutor.get(this.restoreAndReplaceAsync(payload));
    }
    
    @Override
    public RFuture<Void> restoreAndReplaceAsync(final byte[] payload) {
        return this.commandExecutor.writeAllVoidAsync(RedisCommands.FUNCTION_RESTORE, payload, "REPLACE");
    }
    
    @Override
    public void restoreAfterFlush(final byte[] payload) {
        this.commandExecutor.get(this.restoreAfterFlushAsync(payload));
    }
    
    @Override
    public RFuture<Void> restoreAfterFlushAsync(final byte[] payload) {
        return this.commandExecutor.writeAllVoidAsync(RedisCommands.FUNCTION_RESTORE, payload, "FLUSH");
    }
    
    private List<Object> encode(final Collection<?> values, final Codec codec) {
        final List<Object> result = new ArrayList<Object>(values.size());
        for (final Object object : values) {
            result.add(this.commandExecutor.encode(codec, object));
        }
        return result;
    }
    
    @Override
    public <R> R call(final String key, final FunctionMode mode, final String name, final FunctionResult returnType, final List<Object> keys, final Object... values) {
        return this.commandExecutor.get(this.callAsync(key, mode, name, returnType, keys, values));
    }
    
    @Override
    public <R> R call(final FunctionMode mode, final String name, final FunctionResult returnType, final List<Object> keys, final Object... values) {
        return this.commandExecutor.get(this.callAsync(mode, name, returnType, keys, values));
    }
    
    @Override
    public <R> R call(final FunctionMode mode, final String name, final FunctionResult returnType) {
        return this.commandExecutor.get(this.callAsync(mode, name, returnType));
    }
    
    @Override
    public FunctionStats stats() {
        return this.commandExecutor.get(this.statsAsync());
    }
    
    @Override
    public RFuture<FunctionStats> statsAsync() {
        return this.commandExecutor.readAsync((String)null, StringCodec.INSTANCE, RedisCommands.FUNCTION_STATS, new Object[0]);
    }
    
    @Override
    public <R> RFuture<R> callAsync(final String key, final FunctionMode mode, final String name, final FunctionResult returnType, final List<Object> keys, final Object... values) {
        final List<Object> args = new ArrayList<Object>();
        args.add(name);
        args.add(keys.size());
        if (!keys.isEmpty()) {
            args.addAll(keys.stream().map(k -> {
                if (k instanceof String) {
                    return this.commandExecutor.getServiceManager().getConfig().getNameMapper().map(k.toString());
                }
                else {
                    return k;
                }
            }).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
        args.addAll(this.encode(Arrays.asList(values), this.codec));
        if (mode == FunctionMode.READ) {
            final RedisCommand cmd = new RedisCommand("FCALL_RO", (MultiDecoder<R>)returnType.getCommand().getReplayMultiDecoder(), (Convertor<R>)returnType.getCommand().getConvertor());
            return this.commandExecutor.readAsync(key, this.codec, (RedisCommand<Object>)cmd, args.toArray());
        }
        return this.commandExecutor.writeAsync(key, this.codec, returnType.getCommand(), args.toArray());
    }
    
    @Override
    public <R> RFuture<R> callAsync(final FunctionMode mode, final String name, final FunctionResult returnType, final List<Object> keys, final Object... values) {
        String key = null;
        if (!keys.isEmpty()) {
            if (keys.get(0) instanceof byte[]) {
                key = new String(keys.get(0));
            }
            else {
                key = keys.get(0).toString();
            }
            key = this.commandExecutor.getServiceManager().getConfig().getNameMapper().map(key);
        }
        return this.callAsync(key, mode, name, returnType, keys, values);
    }
    
    @Override
    public <R> RFuture<R> callAsync(final FunctionMode mode, final String name, final FunctionResult returnType) {
        return this.callAsync(mode, name, returnType, Collections.emptyList(), new Object[0]);
    }
}
