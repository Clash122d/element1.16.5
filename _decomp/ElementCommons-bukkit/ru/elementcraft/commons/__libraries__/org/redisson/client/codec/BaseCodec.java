// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.codec;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.ProtobufCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.jcache.JCacheEventCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.cache.LocalCachedMessageCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import java.util.Iterator;
import java.util.List;

public abstract class BaseCodec implements Codec
{
    public static final List<Class<?>> SKIPPED_CODECS;
    
    public static <T> T copy(final ClassLoader classLoader, final T codec) throws ReflectiveOperationException {
        if (codec == null) {
            return codec;
        }
        for (final Class<?> clazz : BaseCodec.SKIPPED_CODECS) {
            if (clazz.isAssignableFrom(codec.getClass())) {
                return codec;
            }
        }
        return (T)codec.getClass().getConstructor(ClassLoader.class, codec.getClass()).newInstance(classLoader, codec);
    }
    
    @Override
    public Decoder<Object> getMapValueDecoder() {
        return this.getValueDecoder();
    }
    
    @Override
    public Encoder getMapValueEncoder() {
        return this.getValueEncoder();
    }
    
    @Override
    public Decoder<Object> getMapKeyDecoder() {
        return this.getValueDecoder();
    }
    
    @Override
    public Encoder getMapKeyEncoder() {
        return this.getValueEncoder();
    }
    
    @Override
    public ClassLoader getClassLoader() {
        return this.getClass().getClassLoader();
    }
    
    @Override
    public String toString() {
        return this.getClass().getName();
    }
    
    static {
        SKIPPED_CODECS = Arrays.asList(StringCodec.class, ByteArrayCodec.class, LocalCachedMessageCodec.class, BitSetCodec.class, JCacheEventCodec.class, LongCodec.class, IntegerCodec.class, ProtobufCodec.class);
    }
}
