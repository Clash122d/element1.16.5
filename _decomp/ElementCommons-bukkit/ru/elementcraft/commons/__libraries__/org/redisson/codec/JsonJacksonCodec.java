// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.ObjectIdGenerators;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonIdentityInfo;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.MapperFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializationFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonAutoDetect;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonInclude;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonTypeInfo;
import javax.xml.datatype.XMLGregorianCalendar;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import java.io.InputStream;
import io.netty.buffer.ByteBufInputStream;
import java.io.OutputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.ByteBufAllocator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.TypeFactory;
import io.netty.buffer.ByteBuf;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

public class JsonJacksonCodec extends BaseCodec
{
    public static final JsonJacksonCodec INSTANCE;
    protected final ObjectMapper mapObjectMapper;
    private final Encoder encoder;
    private final Decoder<Object> decoder;
    private static boolean warmedup;
    
    public JsonJacksonCodec() {
        this(new ObjectMapper());
    }
    
    public JsonJacksonCodec(final ClassLoader classLoader) {
        this(createObjectMapper(classLoader, new ObjectMapper()));
    }
    
    public JsonJacksonCodec(final ClassLoader classLoader, final JsonJacksonCodec codec) {
        this(createObjectMapper(classLoader, codec.mapObjectMapper.copy()));
    }
    
    private void warmup() {
        if (this.getValueEncoder() == null || this.getValueDecoder() == null || JsonJacksonCodec.warmedup) {
            return;
        }
        JsonJacksonCodec.warmedup = true;
        ByteBuf d = null;
        try {
            d = this.getValueEncoder().encode("testValue");
            this.getValueDecoder().decode(d, null);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        finally {
            if (d != null) {
                d.release();
            }
        }
    }
    
    protected static ObjectMapper createObjectMapper(final ClassLoader classLoader, final ObjectMapper om) {
        final TypeFactory tf = om.getTypeFactory().withClassLoader(classLoader);
        om.setTypeFactory(tf);
        return om;
    }
    
    public JsonJacksonCodec(final ObjectMapper mapObjectMapper) {
        this(mapObjectMapper, true);
        this.warmup();
    }
    
    public JsonJacksonCodec(final ObjectMapper mapObjectMapper, final boolean copy) {
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                try {
                    final ByteBufOutputStream os = new ByteBufOutputStream(out);
                    JsonJacksonCodec.this.mapObjectMapper.writeValue((OutputStream)os, in);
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
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                return JsonJacksonCodec.this.mapObjectMapper.readValue((InputStream)new ByteBufInputStream(buf), Object.class);
            }
        };
        if (copy) {
            this.mapObjectMapper = mapObjectMapper.copy();
        }
        else {
            this.mapObjectMapper = mapObjectMapper;
        }
        this.init(this.mapObjectMapper);
        this.initTypeInclusion(this.mapObjectMapper);
        this.warmup();
    }
    
    protected void initTypeInclusion(final ObjectMapper mapObjectMapper) {
        final TypeResolverBuilder<?> mapTyper = new ObjectMapper.DefaultTypeResolverBuilder(ObjectMapper.DefaultTyping.NON_FINAL) {
            @Override
            public boolean useForType(JavaType t) {
                switch (this._appliesFor) {
                    case NON_CONCRETE_AND_ARRAYS: {
                        while (t.isArrayType()) {
                            t = t.getContentType();
                        }
                    }
                    case OBJECT_AND_NON_CONCRETE: {
                        return t.getRawClass() == Object.class || !t.isConcrete();
                    }
                    case NON_FINAL: {
                        while (t.isArrayType()) {
                            t = t.getContentType();
                        }
                        return t.getRawClass() == Long.class || (t.getRawClass() != XMLGregorianCalendar.class && !t.isFinal());
                    }
                    default: {
                        return t.getRawClass() == Object.class;
                    }
                }
            }
        };
        mapTyper.init(JsonTypeInfo.Id.CLASS, null);
        mapTyper.inclusion(JsonTypeInfo.As.PROPERTY);
        mapObjectMapper.setDefaultTyping(mapTyper);
    }
    
    protected void init(final ObjectMapper objectMapper) {
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        objectMapper.setVisibility(((VisibilityChecker<VisibilityChecker<VisibilityChecker<VisibilityChecker<?>>>>)objectMapper.getSerializationConfig().getDefaultVisibilityChecker().withFieldVisibility(JsonAutoDetect.Visibility.ANY)).withGetterVisibility(JsonAutoDetect.Visibility.NONE).withSetterVisibility(JsonAutoDetect.Visibility.NONE).withCreatorVisibility(JsonAutoDetect.Visibility.NONE));
        objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        objectMapper.enable(JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN);
        objectMapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
        objectMapper.enable(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY);
        objectMapper.addMixIn(Throwable.class, ThrowableMixIn.class);
    }
    
    @Override
    public Decoder<Object> getValueDecoder() {
        return this.decoder;
    }
    
    @Override
    public Encoder getValueEncoder() {
        return this.encoder;
    }
    
    @Override
    public ClassLoader getClassLoader() {
        if (this.mapObjectMapper.getTypeFactory().getClassLoader() != null) {
            return this.mapObjectMapper.getTypeFactory().getClassLoader();
        }
        return super.getClassLoader();
    }
    
    public ObjectMapper getObjectMapper() {
        return this.mapObjectMapper;
    }
    
    static {
        INSTANCE = new JsonJacksonCodec();
        JsonJacksonCodec.warmedup = false;
    }
    
    @JsonIdentityInfo(generator = ObjectIdGenerators.IntSequenceGenerator.class, property = "@id")
    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.NON_PRIVATE, getterVisibility = JsonAutoDetect.Visibility.PUBLIC_ONLY, setterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE)
    public static class ThrowableMixIn
    {
    }
}
