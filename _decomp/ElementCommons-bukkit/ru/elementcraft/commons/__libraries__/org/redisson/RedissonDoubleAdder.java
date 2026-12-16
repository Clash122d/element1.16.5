// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import java.util.concurrent.atomic.DoubleAdder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RDoubleAdder;

public class RedissonDoubleAdder extends RedissonBaseAdder<Double> implements RDoubleAdder
{
    private final DoubleAdder counter;
    private final RedissonClient redisson;
    
    public RedissonDoubleAdder(final CommandAsyncExecutor connectionManager, final String name, final RedissonClient redisson) {
        super(connectionManager, name, redisson);
        this.counter = new DoubleAdder();
        this.redisson = redisson;
    }
    
    @Override
    protected void doReset() {
        this.counter.reset();
    }
    
    @Override
    protected RFuture<Double> addAndGetAsync(final String id) {
        return this.redisson.getAtomicDouble(this.getCounterName(id)).getAndAddAsync(this.counter.sum());
    }
    
    @Override
    protected RFuture<Double> getAndDeleteAsync(final String id) {
        return this.redisson.getAtomicDouble(this.getCounterName(id)).getAndDeleteAsync();
    }
    
    @Override
    public void add(final double x) {
        this.counter.add(x);
    }
    
    @Override
    public void increment() {
        this.add(1.0);
    }
    
    @Override
    public void decrement() {
        this.add(-1.0);
    }
    
    @Override
    public double sum() {
        return this.get(this.sumAsync(60L, TimeUnit.SECONDS));
    }
}
