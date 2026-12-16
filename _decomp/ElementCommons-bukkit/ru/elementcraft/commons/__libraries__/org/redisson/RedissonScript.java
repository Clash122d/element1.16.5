// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.function.Function;
import java.util.concurrent.CompletionStage;
import java.util.Arrays;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScript;

public class RedissonScript implements RScript
{
    private final Codec codec;
    private final CommandAsyncExecutor commandExecutor;
    
    public RedissonScript(final CommandAsyncExecutor commandExecutor) {
        this.commandExecutor = commandExecutor;
        this.codec = commandExecutor.getServiceManager().getCfg().getCodec();
    }
    
    public RedissonScript(final CommandAsyncExecutor commandExecutor, final Codec codec) {
        this.commandExecutor = commandExecutor;
        this.codec = commandExecutor.getServiceManager().getCodec(codec);
    }
    
    @Override
    public String scriptLoad(final String luaScript) {
        return this.commandExecutor.get(this.scriptLoadAsync(luaScript));
    }
    
    public String scriptLoad(final String key, final String luaScript) {
        return this.commandExecutor.get(this.scriptLoadAsync(key, luaScript));
    }
    
    @Override
    public RFuture<String> scriptLoadAsync(final String luaScript) {
        final List<CompletableFuture<String>> futures = this.commandExecutor.executeAllAsync(RedisCommands.SCRIPT_LOAD, luaScript);
        final CompletableFuture<Void> f = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        final CompletableFuture<String> s = f.thenApply(r -> futures.get(0).getNow(null));
        return new CompletableFutureWrapper<String>(s);
    }
    
    @Override
    public RFuture<String> scriptLoadAsync(final String key, final String luaScript) {
        return this.commandExecutor.writeAsync(key, StringCodec.INSTANCE, RedisCommands.SCRIPT_LOAD, luaScript);
    }
    
    @Override
    public <R> R eval(final Mode mode, final String luaScript, final ReturnType returnType) {
        return this.eval(mode, luaScript, returnType, Collections.emptyList(), new Object[0]);
    }
    
    @Override
    public <R> R eval(final Mode mode, final String luaScript, final ReturnType returnType, final List<Object> keys, final Object... values) {
        final String key = getKey(keys);
        return this.eval(key, mode, luaScript, returnType, keys, values);
    }
    
    private static String getKey(final List<Object> keys) {
        String key = null;
        if (!keys.isEmpty()) {
            if (keys.get(0) instanceof byte[]) {
                key = new String(keys.get(0));
            }
            else {
                key = keys.get(0).toString();
            }
        }
        return key;
    }
    
    @Override
    public <R> RFuture<R> evalAsync(final Mode mode, final String luaScript, final ReturnType returnType, final List<Object> keys, final Object... values) {
        final String key = getKey(keys);
        return this.evalAsync(key, mode, luaScript, returnType, keys, values);
    }
    
    @Override
    public <R> R evalSha(final Mode mode, final String shaDigest, final ReturnType returnType) {
        return this.evalSha(null, mode, shaDigest, returnType, Collections.emptyList(), new Object[0]);
    }
    
    @Override
    public <R> R evalSha(final Mode mode, final String shaDigest, final ReturnType returnType, final List<Object> keys, final Object... values) {
        final String key = getKey(keys);
        return this.evalSha(key, mode, shaDigest, returnType, keys, values);
    }
    
    @Override
    public <R> RFuture<R> evalShaAsync(final Mode mode, final String shaDigest, final ReturnType returnType, final List<Object> keys, final Object... values) {
        final String key = getKey(keys);
        return this.evalShaAsync(key, mode, this.codec, shaDigest, returnType, keys, values);
    }
    
    public <R> RFuture<R> evalShaAsync(final String key, final Mode mode, final Codec codec, final String shaDigest, final ReturnType returnType, final List<Object> keys, final Object... values) {
        final RedissonScript script = new RedissonScript(this.commandExecutor, codec);
        return script.evalShaAsync(key, mode, shaDigest, returnType, keys, values);
    }
    
    @Override
    public void scriptKill() {
        this.commandExecutor.get(this.scriptKillAsync());
    }
    
    public void scriptKill(final String key) {
        this.commandExecutor.get(this.scriptKillAsync(key));
    }
    
    @Override
    public RFuture<Void> scriptKillAsync() {
        return this.commandExecutor.writeAllVoidAsync(RedisCommands.SCRIPT_KILL, new Object[0]);
    }
    
    public RFuture<Void> scriptKillAsync(final String key) {
        return this.commandExecutor.writeAsync(key, RedisCommands.SCRIPT_KILL, new Object[0]);
    }
    
    @Override
    public List<Boolean> scriptExists(final String... shaDigests) {
        return this.commandExecutor.get(this.scriptExistsAsync(shaDigests));
    }
    
    @Override
    public RFuture<List<Boolean>> scriptExistsAsync(final String... shaDigests) {
        final List<CompletableFuture<List<Boolean>>> futures = this.commandExecutor.executeAllAsync(RedisCommands.SCRIPT_EXISTS, (Object[])shaDigests);
        final CompletableFuture<Void> f = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        final CompletableFuture<List<Boolean>> s = f.thenApply(r -> {
            final List<Boolean> result = futures.get(0).getNow(new ArrayList<Boolean>());
            futures.subList(1, futures.size()).iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final CompletableFuture<List<Boolean>> future = iterator.next();
                final List<Boolean> l = future.getNow(new ArrayList<Boolean>());
                for (int i = 0; i < l.size(); ++i) {
                    result.set(i, result.get(i) | l.get(i));
                }
            }
            return result;
        });
        return new CompletableFutureWrapper<List<Boolean>>(s);
    }
    
    public List<Boolean> scriptExists(final String key, final String... shaDigests) {
        return this.commandExecutor.get(this.scriptExistsAsync(key, shaDigests));
    }
    
    @Override
    public RFuture<List<Boolean>> scriptExistsAsync(final String key, final String... shaDigests) {
        return this.commandExecutor.writeAsync(key, RedisCommands.SCRIPT_EXISTS, (Object[])shaDigests);
    }
    
    @Override
    public void scriptFlush() {
        this.commandExecutor.get(this.scriptFlushAsync());
    }
    
    public void scriptFlush(final String key) {
        this.commandExecutor.get(this.scriptFlushAsync(key));
    }
    
    @Override
    public RFuture<Void> scriptFlushAsync() {
        return this.commandExecutor.writeAllVoidAsync(RedisCommands.SCRIPT_FLUSH, new Object[0]);
    }
    
    public RFuture<Void> scriptFlushAsync(final String key) {
        return this.commandExecutor.writeAsync(key, RedisCommands.SCRIPT_FLUSH, new Object[0]);
    }
    
    @Override
    public <R> RFuture<R> evalShaAsync(final Mode mode, final String shaDigest, final ReturnType returnType) {
        return this.evalShaAsync(null, mode, this.codec, shaDigest, returnType, Collections.emptyList(), new Object[0]);
    }
    
    @Override
    public <R> RFuture<R> evalAsync(final Mode mode, final String luaScript, final ReturnType returnType) {
        return this.evalAsync(null, mode, luaScript, returnType, Collections.emptyList(), new Object[0]);
    }
    
    private List<Object> encode(final Collection<?> values, final Codec codec) {
        final List<Object> result = new ArrayList<Object>(values.size());
        for (final Object object : values) {
            result.add(this.commandExecutor.encode(codec, object));
        }
        return result;
    }
    
    @Override
    public <R> RFuture<R> evalShaAsync(final String key, final Mode mode, final String shaDigest, final ReturnType returnType, final List<Object> keys, final Object... values) {
        final RedisCommand command = new RedisCommand((RedisCommand<R>)returnType.getCommand(), "EVALSHA");
        final String mappedKey = this.commandExecutor.getServiceManager().getConfig().getNameMapper().map(key);
        final List<Object> mappedKeys = keys.stream().map(k -> {
            if (k instanceof String) {
                return this.commandExecutor.getServiceManager().getConfig().getNameMapper().map(k.toString());
            }
            else {
                return k;
            }
        }).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList());
        if (mode == Mode.READ_ONLY && this.commandExecutor.isEvalShaROSupported()) {
            final RedisCommand cmd = new RedisCommand((RedisCommand<R>)returnType.getCommand(), "EVALSHA_RO");
            final RFuture<R> f = this.commandExecutor.evalReadAsync(mappedKey, this.codec, (RedisCommand<Object>)cmd, shaDigest, mappedKeys, this.encode(Arrays.asList(values), this.codec).toArray());
            final CompletableFuture<R> result = new CompletableFuture<R>();
            f.whenComplete((r, e) -> {
                if (e != null && e.getMessage().startsWith("ERR unknown command")) {
                    this.commandExecutor.setEvalShaROSupported(false);
                    final RFuture<Object> s = this.evalShaAsync(mappedKey, mode, shaDigest, returnType, mappedKeys, values);
                    this.commandExecutor.transfer(s.toCompletableFuture(), result);
                    return;
                }
                else {
                    this.commandExecutor.transfer(f.toCompletableFuture(), (CompletableFuture<Object>)result);
                    return;
                }
            });
            return new CompletableFutureWrapper<R>(result);
        }
        return this.commandExecutor.evalWriteAsync(mappedKey, this.codec, (RedisCommand<Object>)command, shaDigest, mappedKeys, this.encode(Arrays.asList(values), this.codec).toArray());
    }
    
    @Override
    public <R> RFuture<R> evalAsync(final String key, final Mode mode, final String luaScript, final ReturnType returnType, final List<Object> keys, final Object... values) {
        final String mappedKey = this.commandExecutor.getServiceManager().getConfig().getNameMapper().map(key);
        final List<Object> mappedKeys = keys.stream().map(k -> {
            if (k instanceof String) {
                return this.commandExecutor.getServiceManager().getConfig().getNameMapper().map(k.toString());
            }
            else {
                return k;
            }
        }).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList());
        if (mode == Mode.READ_ONLY) {
            return this.commandExecutor.evalReadAsync(mappedKey, this.codec, returnType.getCommand(), luaScript, mappedKeys, this.encode(Arrays.asList(values), this.codec).toArray());
        }
        return this.commandExecutor.evalWriteAsync(mappedKey, this.codec, returnType.getCommand(), luaScript, mappedKeys, this.encode(Arrays.asList(values), this.codec).toArray());
    }
    
    @Override
    public <R> R evalSha(final String key, final Mode mode, final String shaDigest, final ReturnType returnType, final List<Object> keys, final Object... values) {
        return this.commandExecutor.get(this.evalShaAsync(key, mode, shaDigest, returnType, keys, values));
    }
    
    @Override
    public <R> R eval(final String key, final Mode mode, final String luaScript, final ReturnType returnType, final List<Object> keys, final Object... values) {
        return this.commandExecutor.get(this.evalAsync(key, mode, luaScript, returnType, keys, values));
    }
    
    @Override
    public <R> R eval(final Mode mode, final String luaScript, final ReturnType returnType, final Function<Collection<R>, R> resultMapper, final Object... values) {
        return this.commandExecutor.get((RFuture<R>)this.evalAsync(mode, luaScript, returnType, (Function<Collection<V>, V>)resultMapper, values));
    }
    
    @Override
    public <R> RFuture<R> evalAsync(final Mode mode, final String luaScript, final ReturnType returnType, final Function<Collection<R>, R> resultMapper, final Object... values) {
        final List<Object> args = new ArrayList<Object>();
        args.add(luaScript);
        args.add(0);
        for (final Object object : values) {
            args.add(this.commandExecutor.encode(this.codec, object));
        }
        List<CompletableFuture<R>> futures;
        if (mode == Mode.READ_ONLY) {
            futures = this.commandExecutor.readAllAsync(this.codec, returnType.getCommand(), args.toArray());
        }
        else {
            futures = this.commandExecutor.writeAllAsync(this.codec, returnType.getCommand(), args.toArray());
        }
        final CompletableFuture<Void> r = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
        final CompletableFuture<R> res = r.thenApply(v -> {
            final List<Object> l = (List<Object>)futures.stream().map(f -> f.join()).collect(Collectors.toList());
            return resultMapper.apply(l);
        });
        return new CompletableFutureWrapper<R>(res);
    }
    
    @Override
    public <R> R evalSha(final Mode mode, final String shaDigest, final ReturnType returnType, final Function<Collection<R>, R> resultMapper, final Object... values) {
        return this.commandExecutor.get((RFuture<R>)this.evalShaAsync(mode, shaDigest, returnType, (Function<Collection<V>, V>)resultMapper, values));
    }
    
    @Override
    public <R> RFuture<R> evalShaAsync(final Mode mode, final String shaDigest, final ReturnType returnType, final Function<Collection<R>, R> resultMapper, final Object... values) {
        final List<Object> args = new ArrayList<Object>();
        args.add(shaDigest);
        args.add(0);
        for (final Object object : values) {
            args.add(this.commandExecutor.encode(this.codec, object));
        }
        List<CompletableFuture<R>> futures = null;
        if (mode == Mode.READ_ONLY && this.commandExecutor.isEvalShaROSupported()) {
            final RedisCommand cmd = new RedisCommand((RedisCommand<R>)returnType.getCommand(), "EVALSHA_RO");
            futures = this.commandExecutor.readAllAsync(this.codec, cmd, args.toArray());
            final CompletableFuture<Void> r = CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0]));
            final CompletableFuture<R> rr = r.handle((res, e) -> {
                if (e != null) {
                    if (e.getMessage().startsWith("ERR unknown command")) {
                        this.commandExecutor.setEvalShaROSupported(false);
                        return (CompletableFuture<Object>)this.evalShaAsync(mode, shaDigest, returnType, (Function<Collection<Object>, Object>)resultMapper, values);
                    }
                    else {
                        final CompletableFuture<Object> ex = new CompletableFuture<Object>();
                        ex.completeExceptionally(e);
                        return ex;
                    }
                }
                else {
                    final List<Object> l = (List<Object>)futures.stream().map(f -> f.join()).collect(Collectors.toList());
                    final Object result = resultMapper.apply(l);
                    return CompletableFuture.completedFuture(result);
                }
            }).thenCompose(ff -> ff);
            return new CompletableFutureWrapper<R>(rr);
        }
        final List<CompletableFuture<R>> futures2 = this.commandExecutor.readAllAsync(this.codec, returnType.getCommand(), args.toArray());
        final CompletableFuture<Void> r2 = CompletableFuture.allOf((CompletableFuture<?>[])futures2.toArray(new CompletableFuture[0]));
        final CompletableFuture<R> res = r2.thenApply(v -> {
            final List<Object> j = (List<Object>)futures.stream().map(f -> f.join()).collect(Collectors.toList());
            return resultMapper.apply(j);
        });
        return new CompletableFutureWrapper<R>(res);
    }
}
