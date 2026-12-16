// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators.Poly1305KeyGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.macs.Poly1305;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.modes.CBCBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherKeyGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Mac;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.macs.GMac;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.modes.GCMBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.TwofishEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

public final class Twofish
{
    private Twofish() {
    }
    
    public static class AlgParams extends IvAlgorithmParameters
    {
        @Override
        protected String engineToString() {
            return "Twofish IV";
        }
    }
    
    public static class ECB extends BaseBlockCipher
    {
        public ECB() {
            super(new BlockCipherProvider() {
                public BlockCipher get() {
                    return new TwofishEngine();
                }
            });
        }
    }
    
    public static class GMAC extends BaseMac
    {
        public GMAC() {
            super(new GMac(new GCMBlockCipher(new TwofishEngine())));
        }
    }
    
    public static class KeyGen extends BaseKeyGenerator
    {
        public KeyGen() {
            super("Twofish", 256, new CipherKeyGenerator());
        }
    }
    
    public static class Mappings extends SymmetricAlgorithmProvider
    {
        private static final String PREFIX;
        
        @Override
        public void configure(final ConfigurableProvider configurableProvider) {
            configurableProvider.addAlgorithm("Cipher.Twofish", Mappings.PREFIX + "$ECB");
            configurableProvider.addAlgorithm("KeyGenerator.Twofish", Mappings.PREFIX + "$KeyGen");
            configurableProvider.addAlgorithm("AlgorithmParameters.Twofish", Mappings.PREFIX + "$AlgParams");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDTWOFISH", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDTWOFISH-CBC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Cipher.PBEWITHSHAANDTWOFISH-CBC", Mappings.PREFIX + "$PBEWithSHA");
            configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHSHAANDTWOFISH-CBC", Mappings.PREFIX + "$PBEWithSHAKeyFactory");
            this.addGMacAlgorithm(configurableProvider, "Twofish", Mappings.PREFIX + "$GMAC", Mappings.PREFIX + "$KeyGen");
            this.addPoly1305Algorithm(configurableProvider, "Twofish", Mappings.PREFIX + "$Poly1305", Mappings.PREFIX + "$Poly1305KeyGen");
        }
        
        static {
            PREFIX = Twofish.class.getName();
        }
    }
    
    public static class PBEWithSHA extends BaseBlockCipher
    {
        public PBEWithSHA() {
            super(new CBCBlockCipher(new TwofishEngine()), 2, 1, 256, 16);
        }
    }
    
    public static class PBEWithSHAKeyFactory extends PBESecretKeyFactory
    {
        public PBEWithSHAKeyFactory() {
            super("PBEwithSHAandTwofish-CBC", null, true, 2, 1, 256, 128);
        }
    }
    
    public static class Poly1305 extends BaseMac
    {
        public Poly1305() {
            super(new ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.macs.Poly1305(new TwofishEngine()));
        }
    }
    
    public static class Poly1305KeyGen extends BaseKeyGenerator
    {
        public Poly1305KeyGen() {
            super("Poly1305-Twofish", 256, new Poly1305KeyGenerator());
        }
    }
}
