// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;

public class MapCacheEventCodec extends BaseEventCodec
{
    private final Decoder<Object> decoder;
    
    public MapCacheEventCodec(final Codec codec, final OSType osType) {
        super(codec, osType);
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                final List<Object> result = new ArrayList<Object>(3);
                final Object key = MapCacheEventCodec.this.decode(buf, state, MapCacheEventCodec.this.codec.getMapKeyDecoder());
                result.add(key);
                final Object value = MapCacheEventCodec.this.decode(buf, state, MapCacheEventCodec.this.codec.getMapValueDecoder());
                result.add(value);
                if (buf.isReadable()) {
                    final Object oldValue = MapCacheEventCodec.this.decode(buf, state, MapCacheEventCodec.this.codec.getMapValueDecoder());
                    result.add(oldValue);
                }
                return result;
            }
        };
    }
    
    public MapCacheEventCodec(final ClassLoader classLoader, final MapCacheEventCodec codec) {
        super(newCodec(classLoader, codec), codec.osType);
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                final List<Object> result = new ArrayList<Object>(3);
                final Object key = MapCacheEventCodec.this.decode(buf, state, MapCacheEventCodec.this.codec.getMapKeyDecoder());
                result.add(key);
                final Object value = MapCacheEventCodec.this.decode(buf, state, MapCacheEventCodec.this.codec.getMapValueDecoder());
                result.add(value);
                if (buf.isReadable()) {
                    final Object oldValue = MapCacheEventCodec.this.decode(buf, state, MapCacheEventCodec.this.codec.getMapValueDecoder());
                    result.add(oldValue);
                }
                return result;
            }
        };
    }
    
    private static Codec newCodec(final ClassLoader classLoader, final MapCacheEventCodec codec) {
        try {
            return (Codec)codec.codec.getClass().getConstructor(ClassLoader.class, codec.codec.getClass()).newInstance(classLoader, codec.codec);
        }
        catch (final Exception e) {
            throw new IllegalStateException(e);
        }
    }
    
    @Override
    public Decoder<Object> getValueDecoder() {
        return this.decoder;
    }
}
