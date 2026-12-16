// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.BasicSerializerFactory;
import io.protostuff.Schema;
import io.protostuff.ProtostuffIOUtil;
import io.protostuff.runtime.RuntimeSchema;
import io.protostuff.LinkedBuffer;
import java.io.OutputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.ByteBufAllocator;
import java.lang.reflect.InvocationTargetException;
import java.io.IOException;
import java.io.InputStream;
import com.google.protobuf.MessageLite;
import io.netty.buffer.ByteBufInputStream;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

public class ProtobufCodec extends BaseCodec
{
    private final Class<?> mapKeyClass;
    private final Class<?> mapValueClass;
    private final Class<?> valueClass;
    private final Set<String> protobufBlacklist;
    private final Codec blacklistCodec;
    
    public ProtobufCodec(final Class<?> mapKeyClass, final Class<?> mapValueClass) {
        this(mapKeyClass, mapValueClass, null, null);
    }
    
    public ProtobufCodec(final Class<?> mapKeyClass, final Class<?> mapValueClass, final Codec blacklistCodec) {
        this(mapKeyClass, mapValueClass, null, blacklistCodec);
    }
    
    public ProtobufCodec(final Class<?> valueClass) {
        this(null, null, valueClass, null);
    }
    
    public ProtobufCodec(final Class<?> valueClass, final Codec blacklistCodec) {
        this(null, null, valueClass, blacklistCodec);
    }
    
    private ProtobufCodec(final Class<?> mapKeyClass, final Class<?> mapValueClass, final Class<?> valueClass, final Codec blacklistCodec) {
        this.mapKeyClass = mapKeyClass;
        this.mapValueClass = mapValueClass;
        this.valueClass = valueClass;
        if (blacklistCodec == null) {
            this.blacklistCodec = new JsonJacksonCodec();
        }
        else {
            if (blacklistCodec instanceof ProtobufCodec) {
                throw new IllegalArgumentException("BlacklistCodec can not be ProtobufCodec");
            }
            this.blacklistCodec = blacklistCodec;
        }
        (this.protobufBlacklist = new HashSet<String>()).addAll(getConcreteKeySet());
        this.protobufBlacklist.add(ArrayList.class.getName());
        this.protobufBlacklist.add(HashSet.class.getName());
        this.protobufBlacklist.add(HashMap.class.getName());
    }
    
    public void addBlacklist(final Class<?> clazz) {
        this.protobufBlacklist.add(clazz.getName());
    }
    
    public void removeBlacklist(final Class<?> clazz) {
        this.protobufBlacklist.remove(clazz.getName());
    }
    
    @Override
    public Decoder<Object> getValueDecoder() {
        return this.createDecoder(this.valueClass, this.blacklistCodec.getValueDecoder());
    }
    
    @Override
    public Encoder getValueEncoder() {
        return this.createEncoder(this.valueClass, this.blacklistCodec.getValueEncoder());
    }
    
    @Override
    public Decoder<Object> getMapValueDecoder() {
        return this.createDecoder(this.mapValueClass, this.blacklistCodec.getMapValueDecoder());
    }
    
    @Override
    public Encoder getMapValueEncoder() {
        return this.createEncoder(this.mapValueClass, this.blacklistCodec.getMapValueEncoder());
    }
    
    @Override
    public Decoder<Object> getMapKeyDecoder() {
        return this.createDecoder(this.mapKeyClass, this.blacklistCodec.getMapKeyDecoder());
    }
    
    @Override
    public Encoder getMapKeyEncoder() {
        return this.createEncoder(this.mapKeyClass, this.blacklistCodec.getMapKeyEncoder());
    }
    
    private Decoder<Object> createDecoder(final Class<?> clazz, final Decoder<Object> blacklistDecoder) {
        if (clazz == null) {
            throw new IllegalArgumentException("class to create protobuf decoder can not be null");
        }
        return new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                if (ProtobufCodec.this.protobufBlacklist.contains(clazz.getName())) {
                    return blacklistDecoder.decode(buf, state);
                }
                final InputStream is = (InputStream)new ByteBufInputStream(buf);
                if (MessageLite.class.isAssignableFrom(clazz)) {
                    try {
                        return clazz.getDeclaredMethod("parseFrom", InputStream.class).invoke(clazz, is);
                    }
                    catch (final InvocationTargetException | NoSuchMethodException | IllegalAccessException e) {
                        throw new IOException(e);
                    }
                }
                return ProtostuffUtils.deserialize(is, clazz);
            }
        };
    }
    
    private Encoder createEncoder(final Class<?> clazz, final Encoder blacklistEncoder) {
        if (clazz == null) {
            throw new IllegalArgumentException("class to create protobuf encoder can not be null");
        }
        return new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                if (ProtobufCodec.this.protobufBlacklist.contains(clazz.getName())) {
                    return blacklistEncoder.encode(in);
                }
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                if (MessageLite.class.isAssignableFrom(clazz)) {
                    out.writeBytes(((MessageLite)in).toByteArray());
                }
                else {
                    final ByteBufOutputStream os = new ByteBufOutputStream(out);
                    ProtostuffUtils.serialize((OutputStream)os, in);
                }
                return out;
            }
        };
    }
    
    private static final class ProtostuffUtils
    {
        public static <T> void serialize(final OutputStream os, final T obj) throws IOException {
            final LinkedBuffer buffer = LinkedBuffer.allocate(512);
            try {
                ProtostuffIOUtil.writeTo(os, (Object)obj, RuntimeSchema.getSchema((Class)obj.getClass()), buffer);
            }
            finally {
                buffer.clear();
            }
        }
        
        public static <T> T deserialize(final InputStream is, final Class<T> clazz) throws IOException {
            final Schema<T> schema = (Schema<T>)RuntimeSchema.getSchema((Class)clazz);
            final T obj = (T)schema.newMessage();
            ProtostuffIOUtil.mergeFrom(is, (Object)obj, (Schema)schema);
            return obj;
        }
    }
    
    private abstract static class BasicSerializerFactoryConcreteGetter extends BasicSerializerFactory
    {
        protected BasicSerializerFactoryConcreteGetter(final SerializerFactoryConfig config) {
            super(config);
        }
        
        private static Set<String> getConcreteKeySet() {
            final Set<String> concreteKeySet = new HashSet<String>();
            if (BasicSerializerFactoryConcreteGetter._concrete != null && !BasicSerializerFactoryConcreteGetter._concrete.isEmpty()) {
                concreteKeySet.addAll(BasicSerializerFactoryConcreteGetter._concrete.keySet());
            }
            if (BasicSerializerFactoryConcreteGetter._concreteLazy != null && !BasicSerializerFactoryConcreteGetter._concreteLazy.isEmpty()) {
                concreteKeySet.addAll(BasicSerializerFactoryConcreteGetter._concreteLazy.keySet());
            }
            return concreteKeySet;
        }
    }
}
