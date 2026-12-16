// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.TimeUnit;
import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RHyperLogLog;

public final class RedissonHyperLogLog<V> extends RedissonExpirable implements RHyperLogLog<V>
{
    public RedissonHyperLogLog(final CommandAsyncExecutor commandExecutor, final String name) {
        super(commandExecutor, name);
    }
    
    public RedissonHyperLogLog(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name) {
        super(codec, commandExecutor, name);
    }
    
    @Override
    public boolean add(final V obj) {
        return this.get(this.addAsync(obj));
    }
    
    @Override
    public boolean addAll(final Collection<V> objects) {
        return this.get(this.addAllAsync(objects));
    }
    
    @Override
    public long count() {
        return this.get(this.countAsync());
    }
    
    @Override
    public long countWith(final String... otherLogNames) {
        return this.get(this.countWithAsync(otherLogNames));
    }
    
    @Override
    public void mergeWith(final String... otherLogNames) {
        this.get(this.mergeWithAsync(otherLogNames));
    }
    
    @Override
    public RFuture<Boolean> addAsync(final V obj) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.PFADD, this.getRawName(), this.encode(obj));
    }
    
    @Override
    public RFuture<Boolean> addAllAsync(final Collection<V> objects) {
        final List<Object> args = new ArrayList<Object>(objects.size() + 1);
        args.add(this.getRawName());
        this.encode(args, objects);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.PFADD, args.toArray());
    }
    
    @Override
    public RFuture<Long> countAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.PFCOUNT, this.getRawName());
    }
    
    @Override
    public RFuture<Long> countWithAsync(final String... otherLogNames) {
        final List<Object> args = new ArrayList<Object>(otherLogNames.length + 1);
        args.add(this.getRawName());
        args.addAll(Arrays.asList(otherLogNames));
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.PFCOUNT, args.toArray());
    }
    
    @Override
    public RFuture<Void> mergeWithAsync(final String... otherLogNames) {
        final List<Object> args = new ArrayList<Object>(otherLogNames.length + 1);
        args.add(this.getRawName());
        args.addAll(Arrays.asList(otherLogNames));
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.PFMERGE, args.toArray());
    }
}
