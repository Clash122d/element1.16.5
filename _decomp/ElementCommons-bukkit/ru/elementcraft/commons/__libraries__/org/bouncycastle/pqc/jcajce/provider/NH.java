// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.newhope.NHKeyFactorySpi;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.PQCObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;

public class NH
{
    private static final String PREFIX = "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.newhope.";
    
    public static class Mappings extends AsymmetricAlgorithmProvider
    {
        @Override
        public void configure(final ConfigurableProvider configurableProvider) {
            configurableProvider.addAlgorithm("KeyFactory.NH", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.newhope.NHKeyFactorySpi");
            configurableProvider.addAlgorithm("KeyPairGenerator.NH", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.newhope.NHKeyPairGeneratorSpi");
            configurableProvider.addAlgorithm("KeyAgreement.NH", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.newhope.KeyAgreementSpi");
            this.registerOid(configurableProvider, PQCObjectIdentifiers.newHope, "NH", new NHKeyFactorySpi());
        }
    }
}
