// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import java.io.OutputStream;
import java.io.ObjectOutputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.ByteBufAllocator;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.InputStream;
import io.netty.buffer.ByteBufInputStream;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

public class SerializationCodec extends BaseCodec
{
    private final Decoder<Object> decoder;
    private final Encoder encoder;
    private Set<String> allowedClasses;
    private final ClassLoader classLoader;
    
    public SerializationCodec() {
        this(null);
    }
    
    public SerializationCodec(final ClassLoader classLoader) {
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                try {
                    final ClassLoader currentThreadClassLoader = Thread.currentThread().getContextClassLoader();
                    try {
                        final ByteBufInputStream in = new ByteBufInputStream(buf);
                        ObjectInputStream inputStream;
                        if (SerializationCodec.this.classLoader != null) {
                            Thread.currentThread().setContextClassLoader(SerializationCodec.this.classLoader);
                            inputStream = new CustomObjectInputStream(SerializationCodec.this.classLoader, (InputStream)in, SerializationCodec.this.allowedClasses);
                        }
                        else {
                            inputStream = new ObjectInputStream((InputStream)in);
                        }
                        return inputStream.readObject();
                    }
                    finally {
                        Thread.currentThread().setContextClassLoader(currentThreadClassLoader);
                    }
                }
                catch (final IOException e) {
                    throw e;
                }
                catch (final Exception e2) {
                    throw new IOException(e2);
                }
            }
        };
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                try {
                    final ByteBufOutputStream result = new ByteBufOutputStream(out);
                    final ObjectOutputStream outputStream = new ObjectOutputStream((OutputStream)result);
                    outputStream.writeObject(in);
                    outputStream.close();
                    return result.buffer();
                }
                catch (final IOException e) {
                    out.release();
                    throw e;
                }
            }
        };
        this.classLoader = classLoader;
    }
    
    public SerializationCodec(final ClassLoader classLoader, final SerializationCodec codec) {
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                try {
                    final ClassLoader currentThreadClassLoader = Thread.currentThread().getContextClassLoader();
                    try {
                        final ByteBufInputStream in = new ByteBufInputStream(buf);
                        ObjectInputStream inputStream;
                        if (SerializationCodec.this.classLoader != null) {
                            Thread.currentThread().setContextClassLoader(SerializationCodec.this.classLoader);
                            inputStream = new CustomObjectInputStream(SerializationCodec.this.classLoader, (InputStream)in, SerializationCodec.this.allowedClasses);
                        }
                        else {
                            inputStream = new ObjectInputStream((InputStream)in);
                        }
                        return inputStream.readObject();
                    }
                    finally {
                        Thread.currentThread().setContextClassLoader(currentThreadClassLoader);
                    }
                }
                catch (final IOException e) {
                    throw e;
                }
                catch (final Exception e2) {
                    throw new IOException(e2);
                }
            }
        };
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                try {
                    final ByteBufOutputStream result = new ByteBufOutputStream(out);
                    final ObjectOutputStream outputStream = new ObjectOutputStream((OutputStream)result);
                    outputStream.writeObject(in);
                    outputStream.close();
                    return result.buffer();
                }
                catch (final IOException e) {
                    out.release();
                    throw e;
                }
            }
        };
        this.classLoader = classLoader;
        this.allowedClasses = codec.allowedClasses;
    }
    
    public SerializationCodec(final ClassLoader classLoader, final Set<String> allowedClasses) {
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                try {
                    final ClassLoader currentThreadClassLoader = Thread.currentThread().getContextClassLoader();
                    try {
                        final ByteBufInputStream in = new ByteBufInputStream(buf);
                        ObjectInputStream inputStream;
                        if (SerializationCodec.this.classLoader != null) {
                            Thread.currentThread().setContextClassLoader(SerializationCodec.this.classLoader);
                            inputStream = new CustomObjectInputStream(SerializationCodec.this.classLoader, (InputStream)in, SerializationCodec.this.allowedClasses);
                        }
                        else {
                            inputStream = new ObjectInputStream((InputStream)in);
                        }
                        return inputStream.readObject();
                    }
                    finally {
                        Thread.currentThread().setContextClassLoader(currentThreadClassLoader);
                    }
                }
                catch (final IOException e) {
                    throw e;
                }
                catch (final Exception e2) {
                    throw new IOException(e2);
                }
            }
        };
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                try {
                    final ByteBufOutputStream result = new ByteBufOutputStream(out);
                    final ObjectOutputStream outputStream = new ObjectOutputStream((OutputStream)result);
                    outputStream.writeObject(in);
                    outputStream.close();
                    return result.buffer();
                }
                catch (final IOException e) {
                    out.release();
                    throw e;
                }
            }
        };
        this.classLoader = classLoader;
        this.allowedClasses = allowedClasses;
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
        return this.getClass().getClassLoader();
    }
}
