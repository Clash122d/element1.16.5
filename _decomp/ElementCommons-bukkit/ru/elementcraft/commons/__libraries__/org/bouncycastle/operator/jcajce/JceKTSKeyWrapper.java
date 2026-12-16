// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.jcajce;

import javax.crypto.Cipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec.KTSParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.DEROtherInfo;
import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.NamedJcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.ProviderJcaJceHelper;
import java.security.Provider;
import java.security.cert.X509Certificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.JcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.GenericHybridParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.RsaKemParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.iso.ISOIECObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import java.security.SecureRandom;
import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.AsymmetricKeyWrapper;

public class JceKTSKeyWrapper extends AsymmetricKeyWrapper
{
    private final String symmetricWrappingAlg;
    private final int keySizeInBits;
    private final byte[] partyUInfo;
    private final byte[] partyVInfo;
    private OperatorHelper helper;
    private PublicKey publicKey;
    private SecureRandom random;
    
    public JceKTSKeyWrapper(final PublicKey publicKey, final String symmetricWrappingAlg, final int keySizeInBits, final byte[] array, final byte[] array2) {
        super(new AlgorithmIdentifier(PKCSObjectIdentifiers.id_rsa_KEM, new GenericHybridParameters(new AlgorithmIdentifier(ISOIECObjectIdentifiers.id_kem_rsa, new RsaKemParameters(new AlgorithmIdentifier(X9ObjectIdentifiers.id_kdf_kdf3, new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha256)), (keySizeInBits + 7) / 8)), JceSymmetricKeyWrapper.determineKeyEncAlg(symmetricWrappingAlg, keySizeInBits))));
        this.helper = new OperatorHelper(new DefaultJcaJceHelper());
        this.publicKey = publicKey;
        this.symmetricWrappingAlg = symmetricWrappingAlg;
        this.keySizeInBits = keySizeInBits;
        this.partyUInfo = Arrays.clone(array);
        this.partyVInfo = Arrays.clone(array2);
    }
    
    public JceKTSKeyWrapper(final X509Certificate x509Certificate, final String s, final int n, final byte[] array, final byte[] array2) {
        this(x509Certificate.getPublicKey(), s, n, array, array2);
    }
    
    public JceKTSKeyWrapper setProvider(final Provider provider) {
        this.helper = new OperatorHelper(new ProviderJcaJceHelper(provider));
        return this;
    }
    
    public JceKTSKeyWrapper setProvider(final String s) {
        this.helper = new OperatorHelper(new NamedJcaJceHelper(s));
        return this;
    }
    
    public JceKTSKeyWrapper setSecureRandom(final SecureRandom random) {
        this.random = random;
        return this;
    }
    
    public byte[] generateWrappedKey(final GenericKey genericKey) throws OperatorException {
        final Cipher asymmetricWrapper = this.helper.createAsymmetricWrapper(this.getAlgorithmIdentifier().getAlgorithm(), new HashMap());
        try {
            asymmetricWrapper.init(3, this.publicKey, new KTSParameterSpec.Builder(this.symmetricWrappingAlg, this.keySizeInBits, new DEROtherInfo.Builder(JceSymmetricKeyWrapper.determineKeyEncAlg(this.symmetricWrappingAlg, this.keySizeInBits), this.partyUInfo, this.partyVInfo).build().getEncoded()).build(), this.random);
            return asymmetricWrapper.wrap(OperatorUtils.getJceKey(genericKey));
        }
        catch (final Exception ex) {
            throw new OperatorException("Unable to wrap contents key: " + ex.getMessage(), ex);
        }
    }
}
