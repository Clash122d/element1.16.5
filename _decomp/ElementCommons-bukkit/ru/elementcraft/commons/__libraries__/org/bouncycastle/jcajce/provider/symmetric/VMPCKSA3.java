// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherKeyGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.StreamCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.VMPCKSA3Engine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;

public final class VMPCKSA3
{
    private VMPCKSA3() {
    }
    
    public static class Base extends BaseStreamCipher
    {
        public Base() {
            super(new VMPCKSA3Engine(), 16);
        }
    }
    
    public static class KeyGen extends BaseKeyGenerator
    {
        public KeyGen() {
            super("VMPC-KSA3", 128, new CipherKeyGenerator());
        }
    }
    
    public static class Mappings extends AlgorithmProvider
    {
        private static final String PREFIX;
        
        @Override
        public void configure(final ConfigurableProvider configurableProvider) {
            configurableProvider.addAlgorithm("Cipher.VMPC-KSA3", Mappings.PREFIX + "$Base");
            configurableProvider.addAlgorithm("KeyGenerator.VMPC-KSA3", Mappings.PREFIX + "$KeyGen");
        }
        
        static {
            PREFIX = VMPCKSA3.class.getName();
        }
    }
}
