// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;

public class IES
{
    private static final String PREFIX = "ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.ies.";
    
    public static class Mappings extends AsymmetricAlgorithmProvider
    {
        @Override
        public void configure(final ConfigurableProvider configurableProvider) {
            configurableProvider.addAlgorithm("AlgorithmParameters.IES", "ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.ies.AlgorithmParametersSpi");
            configurableProvider.addAlgorithm("AlgorithmParameters.ECIES", "ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.ies.AlgorithmParametersSpi");
        }
    }
}
