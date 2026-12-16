// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import java.util.Iterator;
import org.apache.fury.config.FuryBuilder;
import org.apache.fury.Fury;
import java.io.OutputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.ByteBufAllocator;
import java.io.IOException;
import org.apache.fury.memory.MemoryBuffer;
import java.io.InputStream;
import org.apache.fury.io.FuryStreamReader;
import io.netty.buffer.ByteBufInputStream;
import org.apache.fury.memory.MemoryUtils;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import org.apache.fury.config.Language;
import java.util.Set;
import org.apache.fury.ThreadSafeFury;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

public class FuryCodec extends BaseCodec
{
    private final ThreadSafeFury fury;
    private final Set<String> allowedClasses;
    private final Language language;
    private final Decoder<Object> decoder;
    private final Encoder encoder;
    
    public FuryCodec() {
        this(null, Collections.emptySet(), Language.JAVA);
    }
    
    public FuryCodec(final Set<String> allowedClasses) {
        this(null, allowedClasses, Language.JAVA);
    }
    
    public FuryCodec(final Language language) {
        this(null, Collections.emptySet(), language);
    }
    
    public FuryCodec(final Set<String> allowedClasses, final Language language) {
        this(null, allowedClasses, language);
    }
    
    public FuryCodec(final ClassLoader classLoader, final FuryCodec codec) {
        this(classLoader, codec.allowedClasses, codec.language);
    }
    
    public FuryCodec(final ClassLoader classLoader) {
        this(classLoader, Collections.emptySet(), Language.JAVA);
    }
    
    public FuryCodec(final ClassLoader classLoader, final Set<String> allowedClasses, final Language language) {
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                if (buf.nioBufferCount() == 1) {
                    final MemoryBuffer furyBuffer = MemoryUtils.wrap(buf.nioBuffer());
                    try {
                        return FuryCodec.this.fury.deserialize(furyBuffer);
                    }
                    finally {
                        buf.readerIndex(buf.readerIndex() + furyBuffer.readerIndex());
                    }
                }
                return FuryCodec.this.fury.deserialize(FuryStreamReader.of((InputStream)new ByteBufInputStream(buf)));
            }
        };
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                MemoryBuffer furyBuffer = null;
                final int remainingSize = out.capacity() - out.writerIndex();
                if (out.hasArray()) {
                    furyBuffer = MemoryUtils.wrap(out.array(), out.arrayOffset() + out.writerIndex(), remainingSize);
                }
                else if (out.hasMemoryAddress()) {
                    furyBuffer = MemoryUtils.buffer(out.memoryAddress() + out.writerIndex(), remainingSize);
                }
                if (furyBuffer != null) {
                    final int size = furyBuffer.size();
                    FuryCodec.this.fury.serialize(furyBuffer, in);
                    if (furyBuffer.size() > size) {
                        out.writeBytes(furyBuffer.getHeapMemory(), 0, furyBuffer.size());
                    }
                    else {
                        out.writerIndex(out.writerIndex() + furyBuffer.writerIndex());
                    }
                    return out;
                }
                try {
                    final ByteBufOutputStream baos = new ByteBufOutputStream(out);
                    FuryCodec.this.fury.serialize((OutputStream)baos, in);
                    return baos.buffer();
                }
                catch (final Exception e) {
                    out.release();
                    throw e;
                }
            }
        };
        this.allowedClasses = allowedClasses;
        this.language = language;
        final FuryBuilder builder = Fury.builder();
        if (classLoader != null) {
            builder.withClassLoader(classLoader);
        }
        builder.withLanguage(language);
        builder.requireClassRegistration(!allowedClasses.isEmpty());
        this.fury = builder.buildThreadSafeFuryPool(10, 512);
        for (final String allowedClass : allowedClasses) {
            try {
                this.fury.register((Class)Class.forName(allowedClass));
            }
            catch (final ClassNotFoundException e) {
                throw new IllegalStateException(e);
            }
        }
    }
    
    @Override
    public Decoder<Object> getValueDecoder() {
        return this.decoder;
    }
    
    @Override
    public Encoder getValueEncoder() {
        return this.encoder;
    }
}
