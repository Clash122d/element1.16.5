// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.encodings.PKCS1Encoding;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.RSABlindedEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class BcRSAAsymmetricKeyUnwrapper extends BcAsymmetricKeyUnwrapper
{
    public BcRSAAsymmetricKeyUnwrapper(final AlgorithmIdentifier algorithmIdentifier, final AsymmetricKeyParameter asymmetricKeyParameter) {
        super(algorithmIdentifier, asymmetricKeyParameter);
    }
    
    @Override
    protected AsymmetricBlockCipher createAsymmetricUnwrapper(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        return new PKCS1Encoding(new RSABlindedEngine());
    }
}
