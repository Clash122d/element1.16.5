// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.strategy.StdInstantiatorStrategy;
import org.slf4j.LoggerFactory;
import java.util.Iterator;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.util.regex.Pattern;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.DefaultSerializers;
import java.util.UUID;
import java.util.EnumMap;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.JavaSerializer;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.objenesis.strategy.InstantiatorStrategy;
import java.io.OutputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.ByteBufAllocator;
import java.io.IOException;
import java.io.InputStream;
import io.netty.buffer.ByteBufInputStream;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Pool;
import java.util.List;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

public class Kryo5Codec extends BaseCodec
{
    private static final Logger logger;
    private static final List<String> MISSED_COLLECTION_CLASSES;
    private final Pool<Kryo> kryoPool;
    private final Pool<Input> inputPool;
    private final Pool<Output> outputPool;
    private final Set<String> allowedClasses;
    private final boolean useReferences;
    private final Decoder<Object> decoder;
    private final Encoder encoder;
    
    public Kryo5Codec() {
        this(null, Collections.emptySet(), false);
    }
    
    public Kryo5Codec(final Set<String> allowedClasses, final boolean useReferences) {
        this(null, allowedClasses, useReferences);
    }
    
    public Kryo5Codec(final ClassLoader classLoader, final Kryo5Codec codec) {
        this(classLoader, codec.allowedClasses, codec.useReferences);
    }
    
    public Kryo5Codec(final ClassLoader classLoader) {
        this(classLoader, Collections.emptySet(), false);
    }
    
    public Kryo5Codec(final ClassLoader classLoader, final Set<String> allowedClasses, final boolean useReferences) {
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                final Kryo kryo = Kryo5Codec.this.kryoPool.obtain();
                final Input input = Kryo5Codec.this.inputPool.obtain();
                try {
                    input.setInputStream((InputStream)new ByteBufInputStream(buf));
                    return kryo.readClassAndObject(input);
                }
                finally {
                    Kryo5Codec.this.kryoPool.free(kryo);
                    Kryo5Codec.this.inputPool.free(input);
                }
            }
        };
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final Kryo kryo = Kryo5Codec.this.kryoPool.obtain();
                final Output output = Kryo5Codec.this.outputPool.obtain();
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                try {
                    final ByteBufOutputStream baos = new ByteBufOutputStream(out);
                    output.setOutputStream((OutputStream)baos);
                    kryo.writeClassAndObject(output, in);
                    output.flush();
                    return baos.buffer();
                }
                catch (final RuntimeException e) {
                    out.release();
                    throw e;
                }
                finally {
                    Kryo5Codec.this.kryoPool.free(kryo);
                    Kryo5Codec.this.outputPool.free(output);
                }
            }
        };
        this.allowedClasses = allowedClasses;
        this.useReferences = useReferences;
        this.kryoPool = new Pool<Kryo>(true, false, 1024) {
            @Override
            protected Kryo create() {
                try {
                    return Kryo5Codec.this.createKryo(classLoader, useReferences);
                }
                catch (final ClassNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            }
        };
        this.inputPool = new Pool<Input>(true, false, 512) {
            @Override
            protected Input create() {
                return new Input(8192);
            }
        };
        this.outputPool = new Pool<Output>(true, false, 512) {
            @Override
            protected Output create() {
                return new Output(8192, -1);
            }
        };
    }
    
    protected Kryo createKryo(final ClassLoader classLoader, final boolean useReferences) throws ClassNotFoundException {
        final Kryo kryo = new Kryo();
        if (classLoader != null) {
            kryo.setClassLoader(classLoader);
        }
        kryo.setInstantiatorStrategy(new SimpleInstantiatorStrategy());
        kryo.setRegistrationRequired(!this.allowedClasses.isEmpty());
        kryo.setReferences(useReferences);
        for (final String allowedClass : this.allowedClasses) {
            kryo.register(Class.forName(allowedClass));
        }
        try {
            final Class<?>[] f = Collections.class.getDeclaredClasses();
            Arrays.stream(f).filter(cls -> Kryo5Codec.MISSED_COLLECTION_CLASSES.stream().anyMatch(s -> cls.getName().contains(s))).forEach(cls -> kryo.addDefaultSerializer(cls, new JavaSerializer()));
        }
        catch (final Exception e) {
            Kryo5Codec.logger.warn("Unable to register Collections serializer", (Throwable)e);
        }
        kryo.addDefaultSerializer(EnumMap.class, new JavaSerializer());
        kryo.addDefaultSerializer(Throwable.class, new JavaSerializer());
        kryo.addDefaultSerializer(UUID.class, new DefaultSerializers.UUIDSerializer());
        kryo.addDefaultSerializer(URI.class, new DefaultSerializers.URISerializer());
        kryo.addDefaultSerializer(Pattern.class, new DefaultSerializers.PatternSerializer());
        kryo.addDefaultSerializer(SocketAddress.class, new JavaSerializer());
        kryo.addDefaultSerializer(InetAddress.class, new JavaSerializer());
        return kryo;
    }
    
    @Override
    public Decoder<Object> getValueDecoder() {
        return this.decoder;
    }
    
    @Override
    public Encoder getValueEncoder() {
        return this.encoder;
    }
    
    static {
        logger = LoggerFactory.getLogger((Class)Kryo5Codec.class);
        MISSED_COLLECTION_CLASSES = Arrays.asList("Unmodifiable", "Synchronized", "Checked");
    }
    
    private static final class SimpleInstantiatorStrategy implements InstantiatorStrategy
    {
        private final StdInstantiatorStrategy ss;
        
        private SimpleInstantiatorStrategy() {
            this.ss = new StdInstantiatorStrategy();
        }
        
        @Override
        public <T> ObjectInstantiator<T> newInstantiatorOf(final Class<T> type) {
            try {
                Constructor ctor;
                try {
                    ctor = type.getConstructor((Class<?>[])null);
                }
                catch (final Exception ex) {
                    ctor = type.getDeclaredConstructor((Class<?>[])null);
                    ctor.setAccessible(true);
                }
                final Constructor constructor = ctor;
                return new ObjectInstantiator() {
                    @Override
                    public Object newInstance() {
                        try {
                            return constructor.newInstance(new Object[0]);
                        }
                        catch (final Exception ex) {
                            throw new KryoException("Error constructing instance of class: " + Util.className(type), ex);
                        }
                    }
                };
            }
            catch (final Exception ex2) {
                return this.ss.newInstantiatorOf(type);
            }
        }
    }
}
