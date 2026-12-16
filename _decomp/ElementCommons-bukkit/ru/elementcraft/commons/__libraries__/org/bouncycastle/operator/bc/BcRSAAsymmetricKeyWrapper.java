// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.encodings.PKCS1Encoding;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.RSABlindedEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.PublicKeyFactory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class BcRSAAsymmetricKeyWrapper extends BcAsymmetricKeyWrapper
{
    public BcRSAAsymmetricKeyWrapper(final AlgorithmIdentifier algorithmIdentifier, final AsymmetricKeyParameter asymmetricKeyParameter) {
        super(algorithmIdentifier, asymmetricKeyParameter);
    }
    
    public BcRSAAsymmetricKeyWrapper(final AlgorithmIdentifier algorithmIdentifier, final SubjectPublicKeyInfo subjectPublicKeyInfo) throws IOException {
        super(algorithmIdentifier, PublicKeyFactory.createKey(subjectPublicKeyInfo));
    }
    
    @Override
    protected AsymmetricBlockCipher createAsymmetricWrapper(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        return new PKCS1Encoding(new RSABlindedEngine());
    }
}
