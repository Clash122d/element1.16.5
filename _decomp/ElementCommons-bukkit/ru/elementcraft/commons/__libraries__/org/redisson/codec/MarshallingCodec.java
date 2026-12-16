// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import ru.elementcraft.commons.__libraries__.org.jboss.marshalling.Marshalling;
import java.util.Locale;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.jboss.marshalling.ByteOutput;
import io.netty.buffer.ByteBufAllocator;
import ru.elementcraft.commons.__libraries__.org.jboss.marshalling.ByteInput;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.jboss.marshalling.ClassResolver;
import ru.elementcraft.commons.__libraries__.org.jboss.marshalling.SimpleClassResolver;
import ru.elementcraft.commons.__libraries__.org.jboss.marshalling.MarshallingConfiguration;
import ru.elementcraft.commons.__libraries__.org.jboss.marshalling.MarshallerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.jboss.marshalling.Marshaller;
import ru.elementcraft.commons.__libraries__.org.jboss.marshalling.Unmarshaller;
import io.netty.util.concurrent.FastThreadLocal;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

@Deprecated
public class MarshallingCodec extends BaseCodec
{
    private final FastThreadLocal<Unmarshaller> decoderThreadLocal;
    private final FastThreadLocal<Marshaller> encoderThreadLocal;
    private final Decoder<Object> decoder;
    private final Encoder encoder;
    private final MarshallerFactory factory;
    private final MarshallingConfiguration configuration;
    private ClassLoader classLoader;
    private static boolean warmedup;
    
    protected MarshallingConfiguration createConfig() {
        final MarshallingConfiguration config = new MarshallingConfiguration();
        config.setInstanceCount(32);
        config.setClassCount(16);
        return config;
    }
    
    public MarshallingCodec() {
        this(MarshallingCodec.class.getClassLoader());
    }
    
    public MarshallingCodec(final ClassLoader classLoader) {
        this(Protocol.RIVER, null);
        this.configuration.setClassResolver((ClassResolver)new SimpleClassResolver(classLoader));
        this.classLoader = classLoader;
    }
    
    public MarshallingCodec(final ClassLoader classLoader, final MarshallingCodec codec) {
        this.decoderThreadLocal = new FastThreadLocal<Unmarshaller>() {
            protected Unmarshaller initialValue() throws IOException {
                return MarshallingCodec.this.factory.createUnmarshaller(MarshallingCodec.this.configuration);
            }
        };
        this.encoderThreadLocal = new FastThreadLocal<Marshaller>() {
            protected Marshaller initialValue() throws IOException {
                return MarshallingCodec.this.factory.createMarshaller(MarshallingCodec.this.configuration);
            }
        };
        this.decoder = ((buf, state) -> {
            final Unmarshaller unmarshaller = (Unmarshaller)this.decoderThreadLocal.get();
            try {
                unmarshaller.start((ByteInput)new ByteInputWrapper(buf));
                return unmarshaller.readObject();
            }
            catch (final ClassNotFoundException e) {
                throw new IOException(e);
            }
            finally {
                unmarshaller.finish();
                unmarshaller.close();
            }
        });
        this.encoder = (in -> {
            final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
            final Marshaller marshaller = (Marshaller)this.encoderThreadLocal.get();
            try {
                marshaller.start((ByteOutput)new ByteOutputWrapper(out));
                marshaller.writeObject(in);
            }
            catch (final IOException e2) {
                marshaller.finish();
                marshaller.close();
                out.release();
                throw e2;
            }
            catch (final Exception e3) {
                marshaller.finish();
                marshaller.close();
                out.release();
                throw new IOException(e3);
            }
            marshaller.finish();
            marshaller.close();
            return out;
        });
        this.factory = codec.factory;
        final MarshallingConfiguration config = new MarshallingConfiguration();
        config.setBufferSize(codec.configuration.getBufferSize());
        config.setClassCount(codec.configuration.getClassCount());
        config.setClassExternalizerFactory(codec.configuration.getClassExternalizerFactory());
        config.setClassResolver((ClassResolver)new SimpleClassResolver(classLoader));
        config.setClassTable(codec.configuration.getClassTable());
        config.setExceptionListener(codec.configuration.getExceptionListener());
        config.setObjectPreResolver(codec.configuration.getObjectPreResolver());
        config.setObjectResolver(codec.configuration.getObjectResolver());
        config.setSerializabilityChecker(codec.configuration.getSerializabilityChecker());
        config.setVersion(codec.configuration.getVersion());
        this.configuration = config;
        this.classLoader = classLoader;
    }
    
    public MarshallingCodec(final Protocol protocol, MarshallingConfiguration configuration) {
        this.decoderThreadLocal = new FastThreadLocal<Unmarshaller>() {
            protected Unmarshaller initialValue() throws IOException {
                return MarshallingCodec.this.factory.createUnmarshaller(MarshallingCodec.this.configuration);
            }
        };
        this.encoderThreadLocal = new FastThreadLocal<Marshaller>() {
            protected Marshaller initialValue() throws IOException {
                return MarshallingCodec.this.factory.createMarshaller(MarshallingCodec.this.configuration);
            }
        };
        this.decoder = ((buf, state) -> {
            final Unmarshaller unmarshaller = (Unmarshaller)this.decoderThreadLocal.get();
            try {
                unmarshaller.start((ByteInput)new ByteInputWrapper(buf));
                return unmarshaller.readObject();
            }
            catch (final ClassNotFoundException e) {
                throw new IOException(e);
            }
            finally {
                unmarshaller.finish();
                unmarshaller.close();
            }
        });
        this.encoder = (in -> {
            final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
            final Marshaller marshaller = (Marshaller)this.encoderThreadLocal.get();
            try {
                marshaller.start((ByteOutput)new ByteOutputWrapper(out));
                marshaller.writeObject(in);
            }
            catch (final IOException e2) {
                marshaller.finish();
                marshaller.close();
                out.release();
                throw e2;
            }
            catch (final Exception e3) {
                marshaller.finish();
                marshaller.close();
                out.release();
                throw new IOException(e3);
            }
            marshaller.finish();
            marshaller.close();
            return out;
        });
        this.factory = Marshalling.getProvidedMarshallerFactory(protocol.toString().toLowerCase(Locale.ENGLISH));
        if (this.factory == null) {
            throw new IllegalArgumentException(protocol.toString());
        }
        if (configuration == null) {
            configuration = this.createConfig();
        }
        this.configuration = configuration;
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
    
    static {
        MarshallingCodec.warmedup = false;
    }
    
    public static class ByteInputWrapper implements ByteInput
    {
        private final ByteBuf byteBuf;
        
        public ByteInputWrapper(final ByteBuf byteBuf) {
            this.byteBuf = byteBuf;
        }
        
        public void close() throws IOException {
        }
        
        public int read() throws IOException {
            return this.byteBuf.readByte() & 0xFF;
        }
        
        public int read(final byte[] b) throws IOException {
            return this.read(b, 0, b.length);
        }
        
        public int read(final byte[] b, final int off, final int len) throws IOException {
            final int length = this.available();
            final int readLength = Math.min(len, length);
            this.byteBuf.readBytes(b, off, readLength);
            return readLength;
        }
        
        public int available() throws IOException {
            return this.byteBuf.readableBytes();
        }
        
        public long skip(final long n) throws IOException {
            final int length = this.available();
            final long skipLength = Math.min(length, n);
            this.byteBuf.readerIndex((int)(this.byteBuf.readerIndex() + skipLength));
            return skipLength;
        }
    }
    
    public static class ByteOutputWrapper implements ByteOutput
    {
        private final ByteBuf byteBuf;
        
        public ByteOutputWrapper(final ByteBuf byteBuf) {
            this.byteBuf = byteBuf;
        }
        
        public void close() throws IOException {
        }
        
        public void flush() throws IOException {
        }
        
        public void write(final int b) throws IOException {
            this.byteBuf.writeByte(b);
        }
        
        public void write(final byte[] b) throws IOException {
            this.byteBuf.writeBytes(b);
        }
        
        public void write(final byte[] b, final int off, final int len) throws IOException {
            this.byteBuf.writeBytes(b, off, len);
        }
    }
    
    public enum Protocol
    {
        SERIAL, 
        RIVER;
    }
}
