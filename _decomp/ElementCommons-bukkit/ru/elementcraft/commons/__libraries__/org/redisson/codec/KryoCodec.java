// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import java.util.Iterator;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.ByteBufAllocator;
import java.io.IOException;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import io.netty.buffer.ByteBufInputStream;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

public class KryoCodec extends BaseCodec
{
    private final Queue<Kryo> objects;
    private final List<Class<?>> classes;
    private final ClassLoader classLoader;
    private final Decoder<Object> decoder;
    private final Encoder encoder;
    
    public KryoCodec() {
        this(Collections.emptyList());
    }
    
    public KryoCodec(final ClassLoader classLoader) {
        this(Collections.emptyList(), classLoader);
    }
    
    public KryoCodec(final ClassLoader classLoader, final KryoCodec codec) {
        this(codec.classes, classLoader);
    }
    
    public KryoCodec(final List<Class<?>> classes) {
        this(classes, null);
    }
    
    public KryoCodec(final List<Class<?>> classes, final ClassLoader classLoader) {
        this.objects = new ConcurrentLinkedQueue<Kryo>();
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                Kryo kryo = null;
                try {
                    kryo = KryoCodec.this.get();
                    return kryo.readClassAndObject(new Input((InputStream)new ByteBufInputStream(buf)));
                }
                catch (final Exception e) {
                    if (e instanceof RuntimeException) {
                        throw (RuntimeException)e;
                    }
                    throw new RedissonKryoCodecException(e);
                }
                finally {
                    if (kryo != null) {
                        KryoCodec.this.offer(kryo);
                    }
                }
            }
        };
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                Kryo kryo = null;
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                try {
                    final ByteBufOutputStream baos = new ByteBufOutputStream(out);
                    final Output output = new Output((OutputStream)baos);
                    kryo = KryoCodec.this.get();
                    kryo.writeClassAndObject(output, in);
                    output.close();
                    return baos.buffer();
                }
                catch (final Exception e) {
                    out.release();
                    if (e instanceof RuntimeException) {
                        throw (RuntimeException)e;
                    }
                    throw new RedissonKryoCodecException(e);
                }
                finally {
                    if (kryo != null) {
                        KryoCodec.this.offer(kryo);
                    }
                }
            }
        };
        this.classes = classes;
        this.classLoader = classLoader;
    }
    
    public Kryo get() {
        Kryo kryo = this.objects.poll();
        if (kryo == null) {
            kryo = this.createInstance(this.classes, this.classLoader);
        }
        return kryo;
    }
    
    public void offer(final Kryo kryo) {
        this.objects.offer(kryo);
    }
    
    protected Kryo createInstance(final List<Class<?>> classes, final ClassLoader classLoader) {
        final Kryo kryo = new Kryo();
        if (classLoader != null) {
            kryo.setClassLoader(classLoader);
        }
        kryo.setReferences(false);
        for (final Class<?> clazz : classes) {
            kryo.register(clazz);
        }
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
    
    @Override
    public ClassLoader getClassLoader() {
        if (this.classLoader != null) {
            return this.classLoader;
        }
        return super.getClassLoader();
    }
    
    public class RedissonKryoCodecException extends RuntimeException
    {
        private static final long serialVersionUID = 9172336149805414947L;
        
        public RedissonKryoCodecException(final Throwable cause) {
            super(cause.getMessage(), cause);
            this.setStackTrace(cause.getStackTrace());
        }
    }
}
