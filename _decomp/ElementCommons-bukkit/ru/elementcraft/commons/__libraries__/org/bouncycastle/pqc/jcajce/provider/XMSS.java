// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSMTKeyFactorySpi;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSKeyFactorySpi;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1.PQCObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.bc.BCObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.isara.IsaraObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;

public class XMSS
{
    private static final String PREFIX = "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.";
    
    public static class Mappings extends AsymmetricAlgorithmProvider
    {
        @Override
        public void configure(final ConfigurableProvider configurableProvider) {
            configurableProvider.addAlgorithm("KeyFactory.XMSS", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSKeyFactorySpi");
            configurableProvider.addAlgorithm("KeyPairGenerator.XMSS", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSKeyPairGeneratorSpi");
            configurableProvider.addAlgorithm("Signature.XMSS", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSSignatureSpi$generic");
            configurableProvider.addAlgorithm("Alg.Alias.Signature." + IsaraObjectIdentifiers.id_alg_xmss, "XMSS");
            configurableProvider.addAlgorithm("Alg.Alias.Signature.OID." + IsaraObjectIdentifiers.id_alg_xmss, "XMSS");
            this.addSignatureAlgorithm(configurableProvider, "XMSS-SHA256", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSSignatureSpi$withSha256", BCObjectIdentifiers.xmss_SHA256);
            this.addSignatureAlgorithm(configurableProvider, "XMSS-SHAKE128", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSSignatureSpi$withShake128", BCObjectIdentifiers.xmss_SHAKE128);
            this.addSignatureAlgorithm(configurableProvider, "XMSS-SHA512", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSSignatureSpi$withSha512", BCObjectIdentifiers.xmss_SHA512);
            this.addSignatureAlgorithm(configurableProvider, "XMSS-SHAKE256", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSSignatureSpi$withShake256", BCObjectIdentifiers.xmss_SHAKE256);
            this.addSignatureAlgorithm(configurableProvider, "SHA256", "XMSS-SHA256", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSSignatureSpi$withSha256andPrehash", BCObjectIdentifiers.xmss_SHA256ph);
            this.addSignatureAlgorithm(configurableProvider, "SHAKE128", "XMSS-SHAKE128", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSSignatureSpi$withShake128andPrehash", BCObjectIdentifiers.xmss_SHAKE128ph);
            this.addSignatureAlgorithm(configurableProvider, "SHA512", "XMSS-SHA512", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSSignatureSpi$withSha512andPrehash", BCObjectIdentifiers.xmss_SHA512ph);
            this.addSignatureAlgorithm(configurableProvider, "SHAKE256", "XMSS-SHAKE256", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSSignatureSpi$withShake256andPrehash", BCObjectIdentifiers.xmss_SHAKE256ph);
            configurableProvider.addAlgorithm("Alg.Alias.Signature.SHA256WITHXMSS", "SHA256WITHXMSS-SHA256");
            configurableProvider.addAlgorithm("Alg.Alias.Signature.SHAKE128WITHXMSS", "SHAKE128WITHXMSS-SHAKE128");
            configurableProvider.addAlgorithm("Alg.Alias.Signature.SHA512WITHXMSS", "SHA512WITHXMSS-SHA512");
            configurableProvider.addAlgorithm("Alg.Alias.Signature.SHAKE256WITHXMSS", "SHAKE256WITHXMSS-SHAKE256");
            configurableProvider.addAlgorithm("KeyFactory.XMSSMT", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSMTKeyFactorySpi");
            configurableProvider.addAlgorithm("KeyPairGenerator.XMSSMT", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSMTKeyPairGeneratorSpi");
            configurableProvider.addAlgorithm("Signature.XMSSMT", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSMTSignatureSpi$generic");
            configurableProvider.addAlgorithm("Alg.Alias.Signature." + IsaraObjectIdentifiers.id_alg_xmssmt, "XMSSMT");
            configurableProvider.addAlgorithm("Alg.Alias.Signature.OID." + IsaraObjectIdentifiers.id_alg_xmssmt, "XMSSMT");
            this.addSignatureAlgorithm(configurableProvider, "XMSSMT-SHA256", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSMTSignatureSpi$withSha256", BCObjectIdentifiers.xmss_mt_SHA256);
            this.addSignatureAlgorithm(configurableProvider, "XMSSMT-SHAKE128", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSMTSignatureSpi$withShake128", BCObjectIdentifiers.xmss_mt_SHAKE128);
            this.addSignatureAlgorithm(configurableProvider, "XMSSMT-SHA512", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSMTSignatureSpi$withSha512", BCObjectIdentifiers.xmss_mt_SHA512);
            this.addSignatureAlgorithm(configurableProvider, "XMSSMT-SHAKE256", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSMTSignatureSpi$withShake256", BCObjectIdentifiers.xmss_mt_SHAKE256);
            this.addSignatureAlgorithm(configurableProvider, "SHA256", "XMSSMT-SHA256", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSMTSignatureSpi$withSha256andPrehash", BCObjectIdentifiers.xmss_mt_SHA256ph);
            this.addSignatureAlgorithm(configurableProvider, "SHAKE128", "XMSSMT-SHAKE128", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSMTSignatureSpi$withShake128andPrehash", BCObjectIdentifiers.xmss_mt_SHAKE128ph);
            this.addSignatureAlgorithm(configurableProvider, "SHA512", "XMSSMT-SHA512", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSMTSignatureSpi$withSha512andPrehash", BCObjectIdentifiers.xmss_mt_SHA512ph);
            this.addSignatureAlgorithm(configurableProvider, "SHAKE256", "XMSSMT-SHAKE256", "ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.xmss.XMSSMTSignatureSpi$withShake256andPrehash", BCObjectIdentifiers.xmss_mt_SHAKE256ph);
            configurableProvider.addAlgorithm("Alg.Alias.Signature.SHA256WITHXMSSMT", "SHA256WITHXMSSMT-SHA256");
            configurableProvider.addAlgorithm("Alg.Alias.Signature.SHAKE128WITHXMSSMT", "SHAKE128WITHXMSSMT-SHAKE128");
            configurableProvider.addAlgorithm("Alg.Alias.Signature.SHA512WITHXMSSMT", "SHA512WITHXMSSMT-SHA512");
            configurableProvider.addAlgorithm("Alg.Alias.Signature.SHAKE256WITHXMSSMT", "SHAKE256WITHXMSSMT-SHAKE256");
            this.registerOid(configurableProvider, PQCObjectIdentifiers.xmss, "XMSS", new XMSSKeyFactorySpi());
            this.registerOid(configurableProvider, IsaraObjectIdentifiers.id_alg_xmss, "XMSS", new XMSSKeyFactorySpi());
            this.registerOid(configurableProvider, PQCObjectIdentifiers.xmss_mt, "XMSSMT", new XMSSMTKeyFactorySpi());
            this.registerOid(configurableProvider, IsaraObjectIdentifiers.id_alg_xmssmt, "XMSSMT", new XMSSMTKeyFactorySpi());
        }
    }
}
