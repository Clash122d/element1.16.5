// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.drbg;

import java.io.IOException;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Mac;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.macs.HMac;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.prng.SP800SecureRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.security.Provider;
import java.security.SecureRandomSpi;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Pack;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Strings;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.prng.EntropySource;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA512Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.prng.SP800SecureRandomBuilder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util.ClassUtil;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Properties;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.prng.EntropySourceProvider;
import java.net.URL;
import java.security.Security;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.SecureRandom;

public class DRBG
{
    private static final String PREFIX;
    private static final String[][] initialEntropySourceNames;
    
    private static final Object[] findSource() {
        int i = 0;
        while (i < DRBG.initialEntropySourceNames.length) {
            final String[] array = DRBG.initialEntropySourceNames[i];
            try {
                return new Object[] { Class.forName(array[0]).newInstance(), Class.forName(array[1]).newInstance() };
            }
            catch (final Throwable t) {
                ++i;
                continue;
            }
            break;
        }
        return null;
    }
    
    private static SecureRandom createInitialEntropySource() {
        if (AccessController.doPrivileged((PrivilegedAction<Boolean>)new PrivilegedAction<Boolean>() {
            public Boolean run() {
                try {
                    return SecureRandom.class.getMethod("getInstanceStrong", (Class<?>[])new Class[0]) != null;
                }
                catch (final Exception ex) {
                    return false;
                }
            }
        })) {
            return AccessController.doPrivileged((PrivilegedAction<SecureRandom>)new PrivilegedAction<SecureRandom>() {
                public SecureRandom run() {
                    try {
                        return (SecureRandom)SecureRandom.class.getMethod("getInstanceStrong", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
                    }
                    catch (final Exception ex) {
                        return createCoreSecureRandom();
                    }
                }
            });
        }
        return createCoreSecureRandom();
    }
    
    private static SecureRandom createCoreSecureRandom() {
        if (Security.getProperty("securerandom.source") == null) {
            return new CoreSecureRandom(findSource());
        }
        try {
            return new URLSeededSecureRandom(new URL(Security.getProperty("securerandom.source")));
        }
        catch (final Exception ex) {
            return new CoreSecureRandom(findSource());
        }
    }
    
    private static EntropySourceProvider createEntropySource() {
        return AccessController.doPrivileged((PrivilegedAction<EntropySourceProvider>)new PrivilegedAction<EntropySourceProvider>() {
            final /* synthetic */ String val$sourceClass = Properties.getPropertyValue("ru.elementcraft.commons.__libraries__.org.bouncycastle.drbg.entropysource");
            
            public EntropySourceProvider run() {
                try {
                    return ClassUtil.loadClass(DRBG.class, this.val$sourceClass).newInstance();
                }
                catch (final Exception cause) {
                    throw new IllegalStateException("entropy source " + this.val$sourceClass + " not created: " + cause.getMessage(), cause);
                }
            }
        });
    }
    
    private static SecureRandom createBaseRandom(final boolean b) {
        if (Properties.getPropertyValue("ru.elementcraft.commons.__libraries__.org.bouncycastle.drbg.entropysource") != null) {
            final EntropySourceProvider entropySource = createEntropySource();
            final EntropySource value = entropySource.get(128);
            return new SP800SecureRandomBuilder(entropySource).setPersonalizationString(b ? generateDefaultPersonalizationString(value.getEntropy()) : generateNonceIVPersonalizationString(value.getEntropy())).buildHash(new SHA512Digest(), Arrays.concatenate(value.getEntropy(), value.getEntropy()), b);
        }
        final HybridSecureRandom hybridSecureRandom = new HybridSecureRandom();
        return new SP800SecureRandomBuilder(hybridSecureRandom, true).setPersonalizationString(b ? generateDefaultPersonalizationString(hybridSecureRandom.generateSeed(16)) : generateNonceIVPersonalizationString(hybridSecureRandom.generateSeed(16))).buildHash(new SHA512Digest(), hybridSecureRandom.generateSeed(32), b);
    }
    
    private static byte[] generateDefaultPersonalizationString(final byte[] array) {
        return Arrays.concatenate(Strings.toByteArray("Default"), array, Pack.longToBigEndian(Thread.currentThread().getId()), Pack.longToBigEndian(System.currentTimeMillis()));
    }
    
    private static byte[] generateNonceIVPersonalizationString(final byte[] array) {
        return Arrays.concatenate(Strings.toByteArray("Nonce"), array, Pack.longToLittleEndian(Thread.currentThread().getId()), Pack.longToLittleEndian(System.currentTimeMillis()));
    }
    
    static {
        PREFIX = DRBG.class.getName();
        initialEntropySourceNames = new String[][] { { "sun.security.provider.Sun", "sun.security.provider.SecureRandom" }, { "org.apache.harmony.security.provider.crypto.CryptoProvider", "org.apache.harmony.security.provider.crypto.SHA1PRNG_SecureRandomImpl" }, { "com.android.org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLRandom" }, { "org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLRandom" } };
    }
    
    private static class CoreSecureRandom extends SecureRandom
    {
        CoreSecureRandom(final Object[] array) {
            super((SecureRandomSpi)array[1], (Provider)array[0]);
        }
    }
    
    public static class Default extends SecureRandomSpi
    {
        private static final SecureRandom random;
        
        @Override
        protected void engineSetSeed(final byte[] seed) {
            Default.random.setSeed(seed);
        }
        
        @Override
        protected void engineNextBytes(final byte[] bytes) {
            Default.random.nextBytes(bytes);
        }
        
        @Override
        protected byte[] engineGenerateSeed(final int numBytes) {
            return Default.random.generateSeed(numBytes);
        }
        
        static {
            random = createBaseRandom(true);
        }
    }
    
    private static class HybridRandomProvider extends Provider
    {
        protected HybridRandomProvider() {
            super("BCHEP", 1.0, "Bouncy Castle Hybrid Entropy Provider");
        }
    }
    
    private static class HybridSecureRandom extends SecureRandom
    {
        private final AtomicBoolean seedAvailable;
        private final AtomicInteger samples;
        private final SecureRandom baseRandom;
        private final SP800SecureRandom drbg;
        
        HybridSecureRandom() {
            super(null, new HybridRandomProvider());
            this.seedAvailable = new AtomicBoolean(false);
            this.samples = new AtomicInteger(0);
            this.baseRandom = createInitialEntropySource();
            this.drbg = new SP800SecureRandomBuilder(new EntropySourceProvider() {
                public EntropySource get(final int n) {
                    return new SignallingEntropySource(n);
                }
            }).setPersonalizationString(Strings.toByteArray("Bouncy Castle Hybrid Entropy Source")).buildHMAC(new HMac(new SHA512Digest()), this.baseRandom.generateSeed(32), false);
        }
        
        @Override
        public void setSeed(final byte[] seed) {
            if (this.drbg != null) {
                this.drbg.setSeed(seed);
            }
        }
        
        @Override
        public void setSeed(final long seed) {
            if (this.drbg != null) {
                this.drbg.setSeed(seed);
            }
        }
        
        @Override
        public byte[] generateSeed(final int n) {
            final byte[] array = new byte[n];
            if (this.samples.getAndIncrement() > 20 && this.seedAvailable.getAndSet(false)) {
                this.samples.set(0);
                this.drbg.reseed((byte[])null);
            }
            this.drbg.nextBytes(array);
            return array;
        }
        
        private class SignallingEntropySource implements EntropySource
        {
            private final int byteLength;
            private final AtomicReference entropy;
            private final AtomicBoolean scheduled;
            
            SignallingEntropySource(final int n) {
                this.entropy = new AtomicReference();
                this.scheduled = new AtomicBoolean(false);
                this.byteLength = (n + 7) / 8;
            }
            
            public boolean isPredictionResistant() {
                return true;
            }
            
            public byte[] getEntropy() {
                byte[] generateSeed = this.entropy.getAndSet(null);
                if (generateSeed == null || generateSeed.length != this.byteLength) {
                    generateSeed = HybridSecureRandom.this.baseRandom.generateSeed(this.byteLength);
                }
                else {
                    this.scheduled.set(false);
                }
                if (!this.scheduled.getAndSet(true)) {
                    final Thread thread = new Thread(new EntropyGatherer(this.byteLength));
                    thread.setDaemon(true);
                    thread.start();
                }
                return generateSeed;
            }
            
            public int entropySize() {
                return this.byteLength * 8;
            }
            
            private class EntropyGatherer implements Runnable
            {
                private final int numBytes;
                
                EntropyGatherer(final int numBytes) {
                    this.numBytes = numBytes;
                }
                
                private void sleep(final long millis) {
                    try {
                        Thread.sleep(millis);
                    }
                    catch (final InterruptedException ex) {
                        Thread.currentThread().interrupt();
                    }
                }
                
                public void run() {
                    final String propertyValue = Properties.getPropertyValue("ru.elementcraft.commons.__libraries__.org.bouncycastle.drbg.gather_pause_secs");
                    long n;
                    if (propertyValue != null) {
                        try {
                            n = Long.parseLong(propertyValue) * 1000L;
                        }
                        catch (final Exception ex) {
                            n = 5000L;
                        }
                    }
                    else {
                        n = 5000L;
                    }
                    final byte[] newValue = new byte[this.numBytes];
                    for (int i = 0; i < SignallingEntropySource.this.byteLength / 8; ++i) {
                        this.sleep(n);
                        final byte[] generateSeed = HybridSecureRandom.this.baseRandom.generateSeed(8);
                        System.arraycopy(generateSeed, 0, newValue, i * 8, generateSeed.length);
                    }
                    final int numBytes = SignallingEntropySource.this.byteLength - SignallingEntropySource.this.byteLength / 8 * 8;
                    if (numBytes != 0) {
                        this.sleep(n);
                        final byte[] generateSeed2 = HybridSecureRandom.this.baseRandom.generateSeed(numBytes);
                        System.arraycopy(generateSeed2, 0, newValue, newValue.length - generateSeed2.length, generateSeed2.length);
                    }
                    SignallingEntropySource.this.entropy.set(newValue);
                    HybridSecureRandom.this.seedAvailable.set(true);
                }
            }
        }
    }
    
    public static class Mappings extends AsymmetricAlgorithmProvider
    {
        @Override
        public void configure(final ConfigurableProvider configurableProvider) {
            configurableProvider.addAlgorithm("SecureRandom.DEFAULT", DRBG.PREFIX + "$Default");
            configurableProvider.addAlgorithm("SecureRandom.NONCEANDIV", DRBG.PREFIX + "$NonceAndIV");
        }
    }
    
    public static class NonceAndIV extends SecureRandomSpi
    {
        private static final SecureRandom random;
        
        @Override
        protected void engineSetSeed(final byte[] seed) {
            NonceAndIV.random.setSeed(seed);
        }
        
        @Override
        protected void engineNextBytes(final byte[] bytes) {
            NonceAndIV.random.nextBytes(bytes);
        }
        
        @Override
        protected byte[] engineGenerateSeed(final int numBytes) {
            return NonceAndIV.random.generateSeed(numBytes);
        }
        
        static {
            random = createBaseRandom(false);
        }
    }
    
    private static class URLSeededSecureRandom extends SecureRandom
    {
        private final InputStream seedStream;
        
        URLSeededSecureRandom(final URL url) {
            super(null, new HybridRandomProvider());
            this.seedStream = AccessController.doPrivileged((PrivilegedAction<InputStream>)new PrivilegedAction<InputStream>() {
                public InputStream run() {
                    try {
                        return url.openStream();
                    }
                    catch (final IOException ex) {
                        throw new IllegalStateException("unable to open random source");
                    }
                }
            });
        }
        
        @Override
        public void setSeed(final byte[] array) {
        }
        
        @Override
        public void setSeed(final long n) {
        }
        
        @Override
        public byte[] generateSeed(final int n) {
            synchronized (this) {
                byte[] array;
                int n2;
                int privilegedRead;
                for (array = new byte[n], n2 = 0; n2 != array.length && (privilegedRead = this.privilegedRead(array, n2, array.length - n2)) > -1; n2 += privilegedRead) {}
                if (n2 != array.length) {
                    throw new InternalError("unable to fully read random source");
                }
                return array;
            }
        }
        
        private int privilegedRead(final byte[] array, final int n, final int n2) {
            return AccessController.doPrivileged((PrivilegedAction<Integer>)new PrivilegedAction<Integer>() {
                public Integer run() {
                    try {
                        return URLSeededSecureRandom.this.seedStream.read(array, n, n2);
                    }
                    catch (final IOException ex) {
                        throw new InternalError("unable to read random source");
                    }
                }
            });
        }
    }
}
