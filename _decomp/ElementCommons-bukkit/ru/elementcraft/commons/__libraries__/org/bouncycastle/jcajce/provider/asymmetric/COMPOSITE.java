// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import java.security.InvalidKeyException;
import java.security.Key;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.CompositePublicKey;
import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.CompositePrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import java.security.PrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import java.util.Map;

public class COMPOSITE
{
    private static final String PREFIX = "ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE";
    private static final Map<String, String> compositeAttributes;
    private static AsymmetricKeyInfoConverter baseConverter;
    
    static {
        (compositeAttributes = new HashMap<String, String>()).put("SupportedKeyClasses", "ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.CompositePublicKey|org.bouncycastle.jcajce.CompositePrivateKey");
        COMPOSITE.compositeAttributes.put("SupportedKeyFormats", "PKCS#8|X.509");
    }
    
    private static class CompositeKeyInfoConverter implements AsymmetricKeyInfoConverter
    {
        private final ConfigurableProvider provider;
        
        public CompositeKeyInfoConverter(final ConfigurableProvider provider) {
            this.provider = provider;
        }
        
        public PrivateKey generatePrivate(final PrivateKeyInfo privateKeyInfo) throws IOException {
            final ASN1Sequence instance = ASN1Sequence.getInstance(privateKeyInfo.getPrivateKey().getOctets());
            final PrivateKey[] array = new PrivateKey[instance.size()];
            for (int i = 0; i != instance.size(); ++i) {
                final PrivateKeyInfo instance2 = PrivateKeyInfo.getInstance(instance.getObjectAt(i));
                array[i] = this.provider.getKeyInfoConverter(instance2.getPrivateKeyAlgorithm().getAlgorithm()).generatePrivate(instance2);
            }
            return new CompositePrivateKey(array);
        }
        
        public PublicKey generatePublic(final SubjectPublicKeyInfo subjectPublicKeyInfo) throws IOException {
            final ASN1Sequence instance = ASN1Sequence.getInstance(subjectPublicKeyInfo.getPublicKeyData().getBytes());
            final PublicKey[] array = new PublicKey[instance.size()];
            for (int i = 0; i != instance.size(); ++i) {
                final SubjectPublicKeyInfo instance2 = SubjectPublicKeyInfo.getInstance(instance.getObjectAt(i));
                array[i] = this.provider.getKeyInfoConverter(instance2.getAlgorithm().getAlgorithm()).generatePublic(instance2);
            }
            return new CompositePublicKey(array);
        }
    }
    
    public static class KeyFactory extends BaseKeyFactorySpi
    {
        @Override
        protected Key engineTranslateKey(final Key key) throws InvalidKeyException {
            try {
                if (key instanceof PrivateKey) {
                    return this.generatePrivate(PrivateKeyInfo.getInstance(key.getEncoded()));
                }
                if (key instanceof PublicKey) {
                    return this.generatePublic(SubjectPublicKeyInfo.getInstance(key.getEncoded()));
                }
            }
            catch (final IOException ex) {
                throw new InvalidKeyException("key could not be parsed: " + ex.getMessage());
            }
            throw new InvalidKeyException("key not recognized");
        }
        
        public PrivateKey generatePrivate(final PrivateKeyInfo privateKeyInfo) throws IOException {
            return COMPOSITE.baseConverter.generatePrivate(privateKeyInfo);
        }
        
        public PublicKey generatePublic(final SubjectPublicKeyInfo subjectPublicKeyInfo) throws IOException {
            return COMPOSITE.baseConverter.generatePublic(subjectPublicKeyInfo);
        }
    }
    
    public static class Mappings extends AsymmetricAlgorithmProvider
    {
        @Override
        public void configure(final ConfigurableProvider configurableProvider) {
            configurableProvider.addAlgorithm("KeyFactory.COMPOSITE", "ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory");
            configurableProvider.addAlgorithm("KeyFactory." + MiscObjectIdentifiers.id_alg_composite, "ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory");
            configurableProvider.addAlgorithm("KeyFactory.OID." + MiscObjectIdentifiers.id_alg_composite, "ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory");
            COMPOSITE.baseConverter = new CompositeKeyInfoConverter(configurableProvider);
            configurableProvider.addKeyInfoConverter(MiscObjectIdentifiers.id_alg_composite, COMPOSITE.baseConverter);
        }
    }
}
