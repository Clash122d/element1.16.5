// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBinaryStream;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonBinaryStream;

public class RedissonBinaryStreamRx
{
    private final CommandRxExecutor commandExecutor;
    private final RedissonBinaryStream.RedissonAsynchronousByteChannel channel;
    
    public RedissonBinaryStreamRx(final CommandRxExecutor commandExecutor, final RBinaryStream stream) {
        this.commandExecutor = commandExecutor;
        this.channel = (RedissonBinaryStream.RedissonAsynchronousByteChannel)stream.getAsynchronousChannel();
    }
    
    public long position() {
        return this.channel.position();
    }
    
    public void position(final long newPosition) {
        this.channel.position(newPosition);
    }
    
    public Single<Integer> read(final ByteBuffer buf) {
        return this.commandExecutor.flowable(() -> this.channel.read(buf)).singleOrError();
    }
    
    public Single<Integer> write(final ByteBuffer buf) {
        return this.commandExecutor.flowable(() -> this.channel.write(buf)).singleOrError();
    }
}
