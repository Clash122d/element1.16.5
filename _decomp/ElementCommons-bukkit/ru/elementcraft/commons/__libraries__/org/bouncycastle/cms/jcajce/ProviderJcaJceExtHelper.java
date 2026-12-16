// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.jcajce.JceSymmetricKeyUnwrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.SymmetricKeyUnwrapper;
import javax.crypto.SecretKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.jcajce.JceKTSKeyUnwrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.jcajce.JceAsymmetricKeyUnwrapper;
import java.security.PrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import java.security.Provider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.ProviderJcaJceHelper;

class ProviderJcaJceExtHelper extends ProviderJcaJceHelper implements JcaJceExtHelper
{
    public ProviderJcaJceExtHelper(final Provider provider) {
        super(provider);
    }
    
    public JceAsymmetricKeyUnwrapper createAsymmetricUnwrapper(final AlgorithmIdentifier algorithmIdentifier, PrivateKey cleanPrivateKey) {
        cleanPrivateKey = CMSUtils.cleanPrivateKey(cleanPrivateKey);
        return new JceAsymmetricKeyUnwrapper(algorithmIdentifier, cleanPrivateKey).setProvider(this.provider);
    }
    
    public JceKTSKeyUnwrapper createAsymmetricUnwrapper(final AlgorithmIdentifier algorithmIdentifier, PrivateKey cleanPrivateKey, final byte[] array, final byte[] array2) {
        cleanPrivateKey = CMSUtils.cleanPrivateKey(cleanPrivateKey);
        return new JceKTSKeyUnwrapper(algorithmIdentifier, cleanPrivateKey, array, array2).setProvider(this.provider);
    }
    
    public SymmetricKeyUnwrapper createSymmetricUnwrapper(final AlgorithmIdentifier algorithmIdentifier, final SecretKey secretKey) {
        return new JceSymmetricKeyUnwrapper(algorithmIdentifier, secretKey).setProvider(this.provider);
    }
}
