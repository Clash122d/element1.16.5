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
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.RsaKemParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.GenericHybridParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.NamedJcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.ProviderJcaJceHelper;
import java.security.Provider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.JcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import java.security.PrivateKey;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.AsymmetricKeyUnwrapper;

public class JceKTSKeyUnwrapper extends AsymmetricKeyUnwrapper
{
    private OperatorHelper helper;
    private Map extraMappings;
    private PrivateKey privKey;
    private byte[] partyUInfo;
    private byte[] partyVInfo;
    
    public JceKTSKeyUnwrapper(final AlgorithmIdentifier algorithmIdentifier, final PrivateKey privKey, final byte[] array, final byte[] array2) {
        super(algorithmIdentifier);
        this.helper = new OperatorHelper(new DefaultJcaJceHelper());
        this.extraMappings = new HashMap();
        this.privKey = privKey;
        this.partyUInfo = Arrays.clone(array);
        this.partyVInfo = Arrays.clone(array2);
    }
    
    public JceKTSKeyUnwrapper setProvider(final Provider provider) {
        this.helper = new OperatorHelper(new ProviderJcaJceHelper(provider));
        return this;
    }
    
    public JceKTSKeyUnwrapper setProvider(final String s) {
        this.helper = new OperatorHelper(new NamedJcaJceHelper(s));
        return this;
    }
    
    public GenericKey generateUnwrappedKey(final AlgorithmIdentifier algorithmIdentifier, final byte[] wrappedKey) throws OperatorException {
        final GenericHybridParameters instance = GenericHybridParameters.getInstance(this.getAlgorithmIdentifier().getParameters());
        final Cipher asymmetricWrapper = this.helper.createAsymmetricWrapper(this.getAlgorithmIdentifier().getAlgorithm(), this.extraMappings);
        final String wrappingAlgorithmName = this.helper.getWrappingAlgorithmName(instance.getDem().getAlgorithm());
        final RsaKemParameters instance2 = RsaKemParameters.getInstance(instance.getKem().getParameters());
        final int n = instance2.getKeyLength().intValue() * 8;
        Key unwrap;
        try {
            asymmetricWrapper.init(4, this.privKey, new KTSParameterSpec.Builder(wrappingAlgorithmName, n, new DEROtherInfo.Builder(instance.getDem(), this.partyUInfo, this.partyVInfo).build().getEncoded()).withKdfAlgorithm(instance2.getKeyDerivationFunction()).build());
            unwrap = asymmetricWrapper.unwrap(wrappedKey, this.helper.getKeyAlgorithmName(algorithmIdentifier.getAlgorithm()), 3);
        }
        catch (final Exception ex) {
            throw new OperatorException("Unable to unwrap contents key: " + ex.getMessage(), ex);
        }
        return new JceGenericKey(algorithmIdentifier, unwrap);
    }
}
