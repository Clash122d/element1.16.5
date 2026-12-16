// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBinaryStream;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBinaryStream;

public class RedissonBinaryStreamReactive
{
    private final CommandReactiveExecutor commandExecutor;
    private final RedissonBinaryStream.RedissonAsynchronousByteChannel channel;
    
    public RedissonBinaryStreamReactive(final CommandReactiveExecutor commandExecutor, final RBinaryStream stream) {
        this.commandExecutor = commandExecutor;
        this.channel = (RedissonBinaryStream.RedissonAsynchronousByteChannel)stream.getAsynchronousChannel();
    }
    
    public long position() {
        return this.channel.position();
    }
    
    public void position(final long newPosition) {
        this.channel.position(newPosition);
    }
    
    public Mono<Integer> read(final ByteBuffer buf) {
        return this.commandExecutor.reactive(() -> this.channel.read(buf));
    }
    
    public Mono<Integer> write(final ByteBuffer buf) {
        return this.commandExecutor.reactive(() -> this.channel.write(buf));
    }
}
