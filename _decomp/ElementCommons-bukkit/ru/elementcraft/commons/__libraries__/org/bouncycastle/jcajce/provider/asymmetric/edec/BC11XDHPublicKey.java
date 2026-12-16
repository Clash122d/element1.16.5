// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.edec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X25519PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import java.math.BigInteger;
import java.security.spec.NamedParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X448PublicKeyParameters;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import java.security.interfaces.XECPublicKey;

class BC11XDHPublicKey extends BCXDHPublicKey implements XECPublicKey
{
    BC11XDHPublicKey(final AsymmetricKeyParameter asymmetricKeyParameter) {
        super(asymmetricKeyParameter);
    }
    
    BC11XDHPublicKey(final SubjectPublicKeyInfo subjectPublicKeyInfo) {
        super(subjectPublicKeyInfo);
    }
    
    BC11XDHPublicKey(final byte[] array, final byte[] array2) throws InvalidKeySpecException {
        super(array, array2);
    }
    
    @Override
    public AlgorithmParameterSpec getParams() {
        if (this.xdhPublicKey instanceof X448PublicKeyParameters) {
            return NamedParameterSpec.X448;
        }
        return NamedParameterSpec.X25519;
    }
    
    @Override
    public BigInteger getU() {
        if (this.xdhPublicKey instanceof final X448PublicKeyParameters x448PublicKeyParameters) {
            return new BigInteger(1, Arrays.reverse(x448PublicKeyParameters.getEncoded()));
        }
        return new BigInteger(1, Arrays.reverse(((X25519PublicKeyParameters)this.xdhPublicKey).getEncoded()));
    }
}
