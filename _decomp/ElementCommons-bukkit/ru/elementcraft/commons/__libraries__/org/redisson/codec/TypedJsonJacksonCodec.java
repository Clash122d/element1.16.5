// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import java.io.OutputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.ByteBufAllocator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import io.netty.buffer.ByteBufInputStream;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.type.TypeReference;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;

public class TypedJsonJacksonCodec extends JsonJacksonCodec
{
    private final Encoder encoder;
    private final Decoder<Object> valueDecoder;
    private final Decoder<Object> mapValueDecoder;
    private final Decoder<Object> mapKeyDecoder;
    private final TypeReference<?> valueTypeReference;
    private final TypeReference<?> mapKeyTypeReference;
    private final TypeReference<?> mapValueTypeReference;
    private final Class<?> valueClass;
    private final Class<?> mapKeyClass;
    private final Class<?> mapValueClass;
    
    private Decoder<Object> createDecoder(final Class<?> valueClass, final TypeReference<?> valueTypeReference) {
        return new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                if (valueClass != null) {
                    return TypedJsonJacksonCodec.this.mapObjectMapper.readValue((InputStream)new ByteBufInputStream(buf), valueClass);
                }
                if (valueTypeReference != null) {
                    return TypedJsonJacksonCodec.this.mapObjectMapper.readValue((InputStream)new ByteBufInputStream(buf), valueTypeReference);
                }
                return TypedJsonJacksonCodec.this.mapObjectMapper.readValue((InputStream)new ByteBufInputStream(buf), Object.class);
            }
        };
    }
    
    public TypedJsonJacksonCodec(final Class<?> valueClass) {
        this(null, null, null, valueClass, null, null, new ObjectMapper(), false);
    }
    
    public TypedJsonJacksonCodec(final Class<?> valueClass, final ObjectMapper mapper) {
        this(valueClass, null, null, mapper);
    }
    
    public TypedJsonJacksonCodec(final Class<?> mapKeyClass, final Class<?> mapValueClass) {
        this(null, mapKeyClass, mapValueClass, new ObjectMapper());
    }
    
    public TypedJsonJacksonCodec(final Class<?> mapKeyClass, final Class<?> mapValueClass, final ObjectMapper mapper) {
        this(null, mapKeyClass, mapValueClass, mapper);
    }
    
    public TypedJsonJacksonCodec(final Class<?> valueClass, final Class<?> mapKeyClass, final Class<?> mapValueClass) {
        this(null, null, null, valueClass, mapKeyClass, mapValueClass, new ObjectMapper(), false);
    }
    
    public TypedJsonJacksonCodec(final Class<?> valueClass, final Class<?> mapKeyClass, final Class<?> mapValueClass, final ObjectMapper mapper) {
        this(null, null, null, valueClass, mapKeyClass, mapValueClass, mapper, true);
    }
    
    public TypedJsonJacksonCodec(final TypeReference<?> valueTypeReference) {
        this(valueTypeReference, new ObjectMapper());
    }
    
    public TypedJsonJacksonCodec(final TypeReference<?> valueTypeReference, final ObjectMapper mapper) {
        this(valueTypeReference, null, null, mapper);
    }
    
    public TypedJsonJacksonCodec(final TypeReference<?> mapKeyTypeReference, final TypeReference<?> mapValueTypeReference) {
        this(null, mapKeyTypeReference, mapValueTypeReference);
    }
    
    public TypedJsonJacksonCodec(final TypeReference<?> mapKeyTypeReference, final TypeReference<?> mapValueTypeReference, final ObjectMapper mapper) {
        this(null, mapKeyTypeReference, mapValueTypeReference, mapper);
    }
    
    public TypedJsonJacksonCodec(final TypeReference<?> valueTypeReference, final TypeReference<?> mapKeyTypeReference, final TypeReference<?> mapValueTypeReference) {
        this(valueTypeReference, mapKeyTypeReference, mapValueTypeReference, null, null, null, new ObjectMapper(), false);
    }
    
    public TypedJsonJacksonCodec(final TypeReference<?> valueTypeReference, final TypeReference<?> mapKeyTypeReference, final TypeReference<?> mapValueTypeReference, final ObjectMapper mapper) {
        this(valueTypeReference, mapKeyTypeReference, mapValueTypeReference, null, null, null, mapper, true);
    }
    
    public TypedJsonJacksonCodec(final ClassLoader classLoader, final TypedJsonJacksonCodec codec) {
        this(codec.valueTypeReference, codec.mapKeyTypeReference, codec.mapValueTypeReference, codec.valueClass, codec.mapKeyClass, codec.mapValueClass, JsonJacksonCodec.createObjectMapper(classLoader, codec.mapObjectMapper.copy()), false);
    }
    
    TypedJsonJacksonCodec(final TypeReference<?> valueTypeReference, final TypeReference<?> mapKeyTypeReference, final TypeReference<?> mapValueTypeReference, final Class<?> valueClass, final Class<?> mapKeyClass, final Class<?> mapValueClass, final ObjectMapper mapper, final boolean copy) {
        super(mapper, copy);
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                try {
                    final ByteBufOutputStream os = new ByteBufOutputStream(out);
                    TypedJsonJacksonCodec.this.mapObjectMapper.writeValue((OutputStream)os, in);
                    return os.buffer();
                }
                catch (final IOException e) {
                    out.release();
                    throw e;
                }
                catch (final Exception e2) {
                    out.release();
                    throw new IOException(e2);
                }
            }
        };
        this.mapValueDecoder = this.createDecoder(mapValueClass, mapValueTypeReference);
        this.mapKeyDecoder = this.createDecoder(mapKeyClass, mapKeyTypeReference);
        this.valueDecoder = this.createDecoder(valueClass, valueTypeReference);
        this.mapValueClass = mapValueClass;
        this.mapValueTypeReference = mapValueTypeReference;
        this.mapKeyClass = mapKeyClass;
        this.mapKeyTypeReference = mapKeyTypeReference;
        this.valueClass = valueClass;
        this.valueTypeReference = valueTypeReference;
    }
    
    @Override
    protected void initTypeInclusion(final ObjectMapper mapObjectMapper) {
    }
    
    @Override
    public Decoder<Object> getValueDecoder() {
        return this.valueDecoder;
    }
    
    @Override
    public Encoder getValueEncoder() {
        return this.encoder;
    }
    
    @Override
    public Decoder<Object> getMapKeyDecoder() {
        return this.mapKeyDecoder;
    }
    
    @Override
    public Encoder getMapValueEncoder() {
        return this.encoder;
    }
    
    @Override
    public Encoder getMapKeyEncoder() {
        return this.encoder;
    }
    
    @Override
    public Decoder<Object> getMapValueDecoder() {
        return this.mapValueDecoder;
    }
}
