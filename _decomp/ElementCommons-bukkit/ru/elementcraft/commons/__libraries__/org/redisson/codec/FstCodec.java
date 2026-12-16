// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import org.nustaq.serialization.FSTDecoder;
import org.nustaq.serialization.coders.FSTStreamEncoder;
import org.nustaq.serialization.FSTEncoder;
import org.nustaq.serialization.coders.FSTStreamDecoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.nustaq.serialization.FSTClazzInfo;
import org.nustaq.serialization.FSTBasicObjectSerializer;
import org.nustaq.serialization.FSTSerializerRegistry;
import java.util.concurrent.ConcurrentHashMap;
import org.nustaq.serialization.FSTObjectSerializer;
import java.util.Hashtable;
import org.nustaq.serialization.FSTObjectOutput;
import java.io.OutputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.ByteBufAllocator;
import org.nustaq.serialization.FSTObjectInput;
import java.io.IOException;
import java.io.InputStream;
import io.netty.buffer.ByteBufInputStream;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import io.netty.buffer.ByteBuf;
import java.lang.reflect.Field;
import org.nustaq.serialization.FSTClazzInfoRegistry;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import org.nustaq.serialization.FSTConfiguration;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;

@Deprecated
public class FstCodec extends BaseCodec
{
    private final boolean useCache;
    private final FSTConfiguration config;
    private final byte[] emptyArray;
    private final Decoder<Object> decoder;
    private final Encoder encoder;
    
    public FstCodec() {
        this(FSTConfiguration.createDefaultConfiguration());
    }
    
    public FstCodec(final ClassLoader classLoader) {
        this(createConfig(classLoader));
    }
    
    public FstCodec(final ClassLoader classLoader, final FstCodec codec) {
        this(copy(classLoader, codec));
    }
    
    private static FSTConfiguration copy(final ClassLoader classLoader, final FstCodec codec) {
        final FSTConfiguration def = codec.config.deriveConfiguration();
        def.setClassLoader(classLoader);
        def.setCoderSpecific(codec.config.getCoderSpecific());
        def.setCrossPlatform(codec.config.isCrossPlatform());
        def.setForceClzInit(codec.config.isForceClzInit());
        def.setForceSerializable(codec.config.isForceSerializable());
        def.setInstantiator(codec.config.getInstantiator((Class)null));
        def.setJsonFieldNames(codec.config.getJsonFieldNames());
        def.setLastResortResolver(codec.config.getLastResortResolver());
        def.setName(codec.config.getName());
        def.setPreferSpeed(codec.config.isPreferSpeed());
        def.setStructMode(codec.config.isStructMode());
        def.setShareReferences(codec.config.isShareReferences());
        def.setStreamCoderFactory(codec.config.getStreamCoderFactory());
        def.setVerifier(codec.config.getVerifier());
        try {
            final Field serializationInfoRegistryField = FSTConfiguration.class.getDeclaredField("serializationInfoRegistry");
            serializationInfoRegistryField.setAccessible(true);
            final FSTClazzInfoRegistry registry = (FSTClazzInfoRegistry)serializationInfoRegistryField.get(codec.config);
            serializationInfoRegistryField.set(def, registry);
        }
        catch (final Exception e) {
            throw new IllegalStateException(e);
        }
        return def;
    }
    
    private static FSTConfiguration createConfig(final ClassLoader classLoader) {
        final FSTConfiguration def = FSTConfiguration.createDefaultConfiguration();
        def.setClassLoader(classLoader);
        return def;
    }
    
    public FstCodec(final FSTConfiguration fstConfiguration) {
        this(fstConfiguration, true);
    }
    
    public FstCodec(final FSTConfiguration fstConfiguration, final boolean useCache) {
        this.emptyArray = new byte[0];
        this.decoder = new Decoder<Object>() {
            @Override
            public Object decode(final ByteBuf buf, final State state) throws IOException {
                final ByteBufInputStream in = new ByteBufInputStream(buf);
                final FSTObjectInput inputStream = FstCodec.this.config.getObjectInput((InputStream)in);
                try {
                    return inputStream.readObject();
                }
                catch (final IOException e) {
                    throw e;
                }
                catch (final Exception e2) {
                    throw new IOException(e2);
                }
                finally {
                    if (!FstCodec.this.useCache) {
                        inputStream.resetForReuseUseArray(FstCodec.this.emptyArray);
                    }
                }
            }
        };
        this.encoder = new Encoder() {
            @Override
            public ByteBuf encode(final Object in) throws IOException {
                final ByteBuf out = ByteBufAllocator.DEFAULT.buffer();
                final ByteBufOutputStream os = new ByteBufOutputStream(out);
                final FSTObjectOutput oos = FstCodec.this.config.getObjectOutput((OutputStream)os);
                try {
                    oos.writeObject(in);
                    oos.flush();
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
                finally {
                    if (!FstCodec.this.useCache) {
                        oos.resetForReUse(FstCodec.this.emptyArray);
                    }
                }
            }
        };
        this.config = fstConfiguration;
        final FSTSerializerRegistry reg = this.config.getCLInfoRegistry().getSerializerRegistry();
        reg.putSerializer((Class)Hashtable.class, (FSTObjectSerializer)new FSTMapSerializerV2(), true);
        reg.putSerializer((Class)ConcurrentHashMap.class, (FSTObjectSerializer)new FSTMapSerializerV2(), true);
        this.config.setStreamCoderFactory((FSTConfiguration.StreamCoderFactory)new FSTDefaultStreamCoderFactory(this.config));
        this.useCache = useCache;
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
        if (this.config.getClassLoader() != null) {
            return this.config.getClassLoader();
        }
        return super.getClassLoader();
    }
    
    static class FSTMapSerializerV2 extends FSTBasicObjectSerializer
    {
        public void writeObject(final FSTObjectOutput out, final Object toWrite, final FSTClazzInfo clzInfo, final FSTClazzInfo.FSTFieldInfo referencedBy, final int streamPosition) throws IOException {
            final Map col = (Map)toWrite;
            out.writeInt(col.size());
            FSTClazzInfo lastKClzI = null;
            FSTClazzInfo lastVClzI = null;
            Class lastKClz = null;
            Class lastVClz = null;
            for (final Map.Entry next : col.entrySet()) {
                final Object key = next.getKey();
                final Object value = next.getValue();
                if (key != null && value != null) {
                    lastKClzI = out.writeObjectInternal(key, (key.getClass() == lastKClz) ? lastKClzI : null, (Class[])null);
                    lastVClzI = out.writeObjectInternal(value, (value.getClass() == lastVClz) ? lastVClzI : null, (Class[])null);
                    lastKClz = key.getClass();
                    lastVClz = value.getClass();
                }
                else {
                    out.writeObjectInternal(key, (FSTClazzInfo)null, (Class[])null);
                    out.writeObjectInternal(value, (FSTClazzInfo)null, (Class[])null);
                }
            }
        }
        
        public Object instantiate(final Class objectClass, final FSTObjectInput in, final FSTClazzInfo serializationInfo, final FSTClazzInfo.FSTFieldInfo referencee, final int streamPosition) throws Exception {
            Object res = null;
            final int len = in.readInt();
            if (objectClass == HashMap.class) {
                res = new HashMap(len);
            }
            else if (objectClass == Hashtable.class) {
                res = new Hashtable(len);
            }
            else {
                res = serializationInfo.newInstance(true);
            }
            in.registerObject(res, streamPosition, serializationInfo, referencee);
            final Map col = (Map)res;
            for (int i = 0; i < len; ++i) {
                final Object key = in.readObjectInternal((Class[])null);
                final Object val = in.readObjectInternal((Class[])null);
                col.put(key, val);
            }
            return res;
        }
    }
    
    static class FSTDefaultStreamCoderFactory implements FSTConfiguration.StreamCoderFactory
    {
        Field chBufField;
        Field ascStringCacheField;
        private FSTConfiguration fstConfiguration;
        static ThreadLocal input;
        static ThreadLocal output;
        
        FSTDefaultStreamCoderFactory(final FSTConfiguration fstConfiguration) {
            try {
                this.chBufField = FSTStreamDecoder.class.getDeclaredField("chBufS");
                this.ascStringCacheField = FSTStreamDecoder.class.getDeclaredField("ascStringCache");
            }
            catch (final Exception e) {
                throw new IllegalStateException(e);
            }
            this.ascStringCacheField.setAccessible(true);
            this.chBufField.setAccessible(true);
            this.fstConfiguration = fstConfiguration;
        }
        
        public FSTEncoder createStreamEncoder() {
            return (FSTEncoder)new FSTStreamEncoder(this.fstConfiguration);
        }
        
        public FSTDecoder createStreamDecoder() {
            return (FSTDecoder)new FSTStreamDecoder(this.fstConfiguration) {
                public String readStringUTF() throws IOException {
                    try {
                        final String res = super.readStringUTF();
                        FSTDefaultStreamCoderFactory.this.chBufField.set(this, null);
                        return res;
                    }
                    catch (final Exception e) {
                        throw new IOException(e);
                    }
                }
                
                public String readStringAsc() throws IOException {
                    try {
                        final String res = super.readStringAsc();
                        FSTDefaultStreamCoderFactory.this.ascStringCacheField.set(this, null);
                        return res;
                    }
                    catch (final Exception e) {
                        throw new IOException(e);
                    }
                }
            };
        }
        
        public ThreadLocal getInput() {
            return FSTDefaultStreamCoderFactory.input;
        }
        
        public ThreadLocal getOutput() {
            return FSTDefaultStreamCoderFactory.output;
        }
        
        static {
            FSTDefaultStreamCoderFactory.input = new ThreadLocal();
            FSTDefaultStreamCoderFactory.output = new ThreadLocal();
        }
    }
}
