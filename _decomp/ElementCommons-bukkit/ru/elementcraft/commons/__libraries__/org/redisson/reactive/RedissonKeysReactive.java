// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RType;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysScanParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.KeysScanOptions;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonKeys;

public class RedissonKeysReactive
{
    private final CommandReactiveExecutor commandExecutor;
    private final RedissonKeys instance;
    
    public RedissonKeysReactive(final CommandReactiveExecutor commandExecutor) {
        this.instance = new RedissonKeys(commandExecutor);
        this.commandExecutor = commandExecutor;
    }
    
    public Flux<String> getKeys() {
        return this.getKeysByPattern(null);
    }
    
    public Flux<String> getKeys(final int count) {
        return this.getKeysByPattern(null, count);
    }
    
    public Flux<String> getKeysByPattern(final String pattern) {
        return this.getKeysByPattern(pattern, 10);
    }
    
    public Flux<String> getKeysByPattern(final String pattern, final int count) {
        return this.getKeys(KeysScanOptions.defaults().pattern(pattern).chunkSize(count));
    }
    
    public Flux<String> getKeys(final KeysScanOptions options) {
        final KeysScanParams params = (KeysScanParams)options;
        final List<Publisher<String>> publishers = new ArrayList<Publisher<String>>();
        for (final MasterSlaveEntry entry : this.commandExecutor.getConnectionManager().getEntrySet()) {
            publishers.add(this.createKeysIterator(entry, params.getPattern(), params.getChunkSize(), params.getType()));
        }
        return Flux.merge((Iterable<? extends Publisher<? extends String>>)publishers);
    }
    
    private Flux<String> createKeysIterator(final MasterSlaveEntry entry, final String pattern, final int count, final RType type) {
        return Flux.create(emitter -> emitter.onRequest(new IteratorConsumer<String>(emitter) {
            final /* synthetic */ MasterSlaveEntry val$entry;
            final /* synthetic */ String val$pattern;
            final /* synthetic */ int val$count;
            final /* synthetic */ RType val$type;
            
            @Override
            protected boolean tryAgain() {
                return false;
            }
            
            @Override
            protected RFuture<ScanResult<Object>> scanIterator(final RedisClient client, final String nextIterPos) {
                return RedissonKeysReactive.this.instance.scanIteratorAsync(client, this.val$entry, nextIterPos, this.val$pattern, this.val$count, this.val$type);
            }
        }));
    }
}
