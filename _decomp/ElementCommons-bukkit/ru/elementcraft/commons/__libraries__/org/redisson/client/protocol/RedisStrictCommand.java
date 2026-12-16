// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;

public class RedisStrictCommand<T> extends RedisCommand<T>
{
    public RedisStrictCommand(final String name, final MultiDecoder<T> replayMultiDecoder) {
        super(name, replayMultiDecoder);
    }
    
    public RedisStrictCommand(final String name, final String subName, final MultiDecoder<T> replayMultiDecoder) {
        super(name, subName, replayMultiDecoder);
    }
    
    public RedisStrictCommand(final String name) {
        super(name);
    }
    
    public RedisStrictCommand(final String name, final Convertor<T> convertor) {
        super(name, convertor);
    }
    
    public RedisStrictCommand(final String name, final String subName) {
        super(name, subName);
    }
    
    public RedisStrictCommand(final String name, final String subName, final Convertor<T> convertor) {
        super(name, subName, convertor);
    }
    
    public RedisStrictCommand(final String name, final String subName, final MultiDecoder<T> replayMultiDecoder, final Convertor convertor) {
        super(name, subName, replayMultiDecoder);
        this.convertor = convertor;
    }
}
