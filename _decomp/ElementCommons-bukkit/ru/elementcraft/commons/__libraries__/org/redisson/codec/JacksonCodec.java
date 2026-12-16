// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.MapperFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializationFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonAutoDetect;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonInclude;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.TypeFactory;
import java.io.InputStream;
import io.netty.buffer.ByteBufInputStream;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.io.IOException;
import java.io.OutputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.type.TypeReference;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;

public class JacksonCodec<T> implements JsonCodec
{
    private final Encoder encoder;
    private final Decoder<Object> decoder;
    private Class<T> valueClass;
    private TypeReference<T> valueTypeReference;
    private final ObjectMapper mapObjectMapper;
    
    public JacksonCodec(final Class<T> valueClass) {
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                try {
                    final ByteBufOutputStream os = new ByteBufOutputStream(out);
                    JacksonCodec.this.mapObjectMapper.writeValue((OutputStream)os, in);
                    return os.buffer();
                }
                catch (final IOException e) {
                    out.release();
                    throw e;
                }
            }
        };
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                if (JacksonCodec.this.valueClass != null) {
                    return JacksonCodec.this.mapObjectMapper.readValue((InputStream)new ByteBufInputStream(buf), (Class<Object>)JacksonCodec.this.valueClass);
                }
                return JacksonCodec.this.mapObjectMapper.readValue((InputStream)new ByteBufInputStream(buf), (TypeReference<Object>)JacksonCodec.this.valueTypeReference);
            }
        };
        if (valueClass == null) {
            throw new NullPointerException("valueClass isn't defined");
        }
        this.valueClass = valueClass;
        this.init(this.mapObjectMapper = new ObjectMapper());
    }
    
    public JacksonCodec(final TypeReference<T> valueTypeReference) {
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                try {
                    final ByteBufOutputStream os = new ByteBufOutputStream(out);
                    JacksonCodec.this.mapObjectMapper.writeValue((OutputStream)os, in);
                    return os.buffer();
                }
                catch (final IOException e) {
                    out.release();
                    throw e;
                }
            }
        };
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                if (JacksonCodec.this.valueClass != null) {
                    return JacksonCodec.this.mapObjectMapper.readValue((InputStream)new ByteBufInputStream(buf), (Class<Object>)JacksonCodec.this.valueClass);
                }
                return JacksonCodec.this.mapObjectMapper.readValue((InputStream)new ByteBufInputStream(buf), (TypeReference<Object>)JacksonCodec.this.valueTypeReference);
            }
        };
        if (valueTypeReference == null) {
            throw new NullPointerException("valueTypeReference isn't defined");
        }
        this.valueTypeReference = valueTypeReference;
        this.init(this.mapObjectMapper = new ObjectMapper());
    }
    
    public JacksonCodec(final ObjectMapper mapObjectMapper, final TypeReference<T> valueTypeReference) {
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                try {
                    final ByteBufOutputStream os = new ByteBufOutputStream(out);
                    JacksonCodec.this.mapObjectMapper.writeValue((OutputStream)os, in);
                    return os.buffer();
                }
                catch (final IOException e) {
                    out.release();
                    throw e;
                }
            }
        };
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                if (JacksonCodec.this.valueClass != null) {
                    return JacksonCodec.this.mapObjectMapper.readValue((InputStream)new ByteBufInputStream(buf), (Class<Object>)JacksonCodec.this.valueClass);
                }
                return JacksonCodec.this.mapObjectMapper.readValue((InputStream)new ByteBufInputStream(buf), (TypeReference<Object>)JacksonCodec.this.valueTypeReference);
            }
        };
        if (mapObjectMapper == null) {
            throw new NullPointerException("mapObjectMapper isn't defined");
        }
        if (valueTypeReference == null) {
            throw new NullPointerException("valueTypeReference isn't defined");
        }
        this.mapObjectMapper = mapObjectMapper;
        this.valueTypeReference = valueTypeReference;
    }
    
    public JacksonCodec(final ObjectMapper mapObjectMapper, final Class<T> valueClass) {
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                try {
                    final ByteBufOutputStream os = new ByteBufOutputStream(out);
                    JacksonCodec.this.mapObjectMapper.writeValue((OutputStream)os, in);
                    return os.buffer();
                }
                catch (final IOException e) {
                    out.release();
                    throw e;
                }
            }
        };
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                if (JacksonCodec.this.valueClass != null) {
                    return JacksonCodec.this.mapObjectMapper.readValue((InputStream)new ByteBufInputStream(buf), (Class<Object>)JacksonCodec.this.valueClass);
                }
                return JacksonCodec.this.mapObjectMapper.readValue((InputStream)new ByteBufInputStream(buf), (TypeReference<Object>)JacksonCodec.this.valueTypeReference);
            }
        };
        if (mapObjectMapper == null) {
            throw new NullPointerException("mapObjectMapper isn't defined");
        }
        if (valueClass == null) {
            throw new NullPointerException("valueClass isn't defined");
        }
        this.mapObjectMapper = mapObjectMapper;
        this.valueClass = valueClass;
    }
    
    public JacksonCodec(final ClassLoader classLoader, final JacksonCodec<T> codec) {
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                try {
                    final ByteBufOutputStream os = new ByteBufOutputStream(out);
                    JacksonCodec.this.mapObjectMapper.writeValue((OutputStream)os, in);
                    return os.buffer();
                }
                catch (final IOException e) {
                    out.release();
                    throw e;
                }
            }
        };
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                if (JacksonCodec.this.valueClass != null) {
                    return JacksonCodec.this.mapObjectMapper.readValue((InputStream)new ByteBufInputStream(buf), (Class<Object>)JacksonCodec.this.valueClass);
                }
                return JacksonCodec.this.mapObjectMapper.readValue((InputStream)new ByteBufInputStream(buf), (TypeReference<Object>)JacksonCodec.this.valueTypeReference);
            }
        };
        this.valueClass = codec.valueClass;
        this.valueTypeReference = codec.valueTypeReference;
        this.mapObjectMapper = createObjectMapper(classLoader, codec.mapObjectMapper.copy());
    }
    
    protected static ObjectMapper createObjectMapper(final ClassLoader classLoader, final ObjectMapper om) {
        final TypeFactory tf = TypeFactory.defaultInstance().withClassLoader(classLoader);
        om.setTypeFactory(tf);
        return om;
    }
    
    protected void init(final ObjectMapper objectMapper) {
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        objectMapper.setVisibility(((VisibilityChecker<VisibilityChecker<VisibilityChecker<VisibilityChecker<?>>>>)objectMapper.getSerializationConfig().getDefaultVisibilityChecker().withFieldVisibility(JsonAutoDetect.Visibility.ANY)).withGetterVisibility(JsonAutoDetect.Visibility.NONE).withSetterVisibility(JsonAutoDetect.Visibility.NONE).withCreatorVisibility(JsonAutoDetect.Visibility.NONE));
        objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        objectMapper.enable(JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN);
        objectMapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
        objectMapper.enable(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY);
    }
    
    @Override
    public Encoder getEncoder() {
        return this.encoder;
    }
    
    @Override
    public Decoder<Object> getDecoder() {
        return this.decoder;
    }
}
