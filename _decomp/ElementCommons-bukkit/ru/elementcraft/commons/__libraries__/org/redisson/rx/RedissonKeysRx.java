// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.LongConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.ReplayProcessor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RType;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysScanParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysScanOptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonKeys;

public class RedissonKeysRx
{
    private final CommandRxExecutor commandExecutor;
    private final RedissonKeys instance;
    
    public RedissonKeysRx(final CommandRxExecutor commandExecutor) {
        this.instance = new RedissonKeys(commandExecutor);
        this.commandExecutor = commandExecutor;
    }
    
    public Flowable<String> getKeys() {
        return this.getKeysByPattern(null);
    }
    
    public Flowable<String> getKeys(final KeysScanOptions options) {
        final KeysScanParams params = (KeysScanParams)options;
        final List<Publisher<String>> publishers = new ArrayList<Publisher<String>>();
        for (final MasterSlaveEntry entry : this.commandExecutor.getConnectionManager().getEntrySet()) {
            publishers.add(this.createKeysIterator(entry, params.getPattern(), params.getChunkSize(), params.getType()));
        }
        return Flowable.merge((Iterable<? extends Publisher<? extends String>>)publishers);
    }
    
    public Flowable<String> getKeys(final int count) {
        return this.getKeys(KeysScanOptions.defaults().chunkSize(count));
    }
    
    public Flowable<String> getKeysByPattern(final String pattern) {
        return this.getKeys(KeysScanOptions.defaults().pattern(pattern));
    }
    
    public Flowable<String> getKeysByPattern(final String pattern, final int count) {
        return this.getKeys(KeysScanOptions.defaults().pattern(pattern).chunkSize(count));
    }
    
    private Publisher<String> createKeysIterator(final MasterSlaveEntry entry, final String pattern, final int count, final RType type) {
        final ReplayProcessor<String> p = ReplayProcessor.create();
        return (Publisher<String>)p.doOnRequest(new LongConsumer() {
            private RedisClient client;
            private List<String> firstValues;
            private String nextIterPos = "0";
            private long currentIndex;
            
            @Override
            public void accept(final long value) {
                this.currentIndex = value;
                this.nextValues();
            }
            
            private void nextValues() {
                RedissonKeysRx.this.instance.scanIteratorAsync(this.client, entry, this.nextIterPos, pattern, count, type).whenComplete((res, e) -> {
                    final Object val$p = p;
                    if (e != null) {
                        p.onError(e);
                    }
                    else {
                        this.client = res.getRedisClient();
                        final String prevIterPos = this.nextIterPos;
                        if ("0".equals(this.nextIterPos) && this.firstValues == null) {
                            this.firstValues = (List)res.getValues();
                        }
                        else if (res.getValues().equals(this.firstValues)) {
                            p.onComplete();
                            this.currentIndex = 0L;
                            return;
                        }
                        this.nextIterPos = res.getPos();
                        if (prevIterPos.equals(this.nextIterPos)) {
                            this.nextIterPos = "-1";
                        }
                        res.getValues().iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final Object val = iterator.next();
                            p.onNext(val);
                            --this.currentIndex;
                            if (this.currentIndex == 0L) {
                                p.onComplete();
                                return;
                            }
                        }
                        if ("-1".equals(this.nextIterPos)) {
                            p.onComplete();
                            this.currentIndex = 0L;
                        }
                        if (this.currentIndex != 0L) {
                            this.nextValues();
                        }
                    }
                });
            }
        });
    }
}
