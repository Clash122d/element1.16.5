// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.macs.Zuc256Mac;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Mac;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.macs.Zuc128Mac;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.Zuc256Engine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.StreamCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.Zuc128Engine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherKeyGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public class Zuc
{
    private Zuc() {
    }
    
    public static class AlgParams extends IvAlgorithmParameters
    {
        @Override
        protected String engineToString() {
            return "Zuc IV";
        }
    }
    
    public static class KeyGen128 extends BaseKeyGenerator
    {
        public KeyGen128() {
            super("ZUC128", 128, new CipherKeyGenerator());
        }
    }
    
    public static class KeyGen256 extends BaseKeyGenerator
    {
        public KeyGen256() {
            super("ZUC256", 256, new CipherKeyGenerator());
        }
    }
    
    public static class Mappings extends SymmetricAlgorithmProvider
    {
        private static final String PREFIX;
        
        @Override
        public void configure(final ConfigurableProvider configurableProvider) {
            configurableProvider.addAlgorithm("Cipher.ZUC-128", Mappings.PREFIX + "$Zuc128");
            configurableProvider.addAlgorithm("KeyGenerator.ZUC-128", Mappings.PREFIX + "$KeyGen128");
            configurableProvider.addAlgorithm("AlgorithmParameters.ZUC-128", Mappings.PREFIX + "$AlgParams");
            configurableProvider.addAlgorithm("Cipher.ZUC-256", Mappings.PREFIX + "$Zuc256");
            configurableProvider.addAlgorithm("KeyGenerator.ZUC-256", Mappings.PREFIX + "$KeyGen256");
            configurableProvider.addAlgorithm("AlgorithmParameters.ZUC-256", Mappings.PREFIX + "$AlgParams");
            configurableProvider.addAlgorithm("Mac.ZUC-128", Mappings.PREFIX + "$ZucMac128");
            configurableProvider.addAlgorithm("Mac.ZUC-256", Mappings.PREFIX + "$ZucMac256");
            configurableProvider.addAlgorithm("Alg.Alias.Mac.ZUC-256-128", "ZUC-256");
            configurableProvider.addAlgorithm("Mac.ZUC-256-64", Mappings.PREFIX + "$ZucMac256_64");
            configurableProvider.addAlgorithm("Mac.ZUC-256-32", Mappings.PREFIX + "$ZucMac256_32");
        }
        
        static {
            PREFIX = Zuc.class.getName();
        }
    }
    
    public static class Zuc128 extends BaseStreamCipher
    {
        public Zuc128() {
            super(new Zuc128Engine(), 16, 128);
        }
    }
    
    public static class Zuc256 extends BaseStreamCipher
    {
        public Zuc256() {
            super(new Zuc256Engine(), 25, 256);
        }
    }
    
    public static class ZucMac128 extends BaseMac
    {
        public ZucMac128() {
            super(new Zuc128Mac());
        }
    }
    
    public static class ZucMac256 extends BaseMac
    {
        public ZucMac256() {
            super(new Zuc256Mac(128));
        }
    }
    
    public static class ZucMac256_32 extends BaseMac
    {
        public ZucMac256_32() {
            super(new Zuc256Mac(32));
        }
    }
    
    public static class ZucMac256_64 extends BaseMac
    {
        public ZucMac256_64() {
            super(new Zuc256Mac(64));
        }
    }
}
