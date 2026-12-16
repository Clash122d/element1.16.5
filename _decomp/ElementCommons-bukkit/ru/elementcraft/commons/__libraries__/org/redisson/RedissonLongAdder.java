// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import java.util.concurrent.atomic.LongAdder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLongAdder;

public class RedissonLongAdder extends RedissonBaseAdder<Long> implements RLongAdder
{
    private final RedissonClient redisson;
    private final LongAdder counter;
    
    public RedissonLongAdder(final CommandAsyncExecutor connectionManager, final String name, final RedissonClient redisson) {
        super(connectionManager, name, redisson);
        this.counter = new LongAdder();
        this.redisson = redisson;
    }
    
    @Override
    protected void doReset() {
        this.counter.reset();
    }
    
    @Override
    protected RFuture<Long> addAndGetAsync(final String id) {
        return this.redisson.getAtomicLong(this.getCounterName(id)).getAndAddAsync(this.counter.sum());
    }
    
    @Override
    protected RFuture<Long> getAndDeleteAsync(final String id) {
        return this.redisson.getAtomicLong(this.getCounterName(id)).getAndDeleteAsync();
    }
    
    @Override
    public void add(final long x) {
        this.counter.add(x);
    }
    
    @Override
    public void increment() {
        this.add(1L);
    }
    
    @Override
    public void decrement() {
        this.add(-1L);
    }
    
    @Override
    public long sum() {
        return this.get(this.sumAsync(60L, TimeUnit.SECONDS));
    }
}
