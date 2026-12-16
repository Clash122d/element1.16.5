// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.security.spec.NamedParameterSpec;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed448PublicKeyParameters;
import java.security.spec.EdECPoint;
import java.security.spec.InvalidKeySpecException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import java.security.interfaces.EdECPublicKey;

class BC15EdDSAPublicKey extends BCEdDSAPublicKey implements EdECPublicKey
{
    BC15EdDSAPublicKey(final AsymmetricKeyParameter asymmetricKeyParameter) {
        super(asymmetricKeyParameter);
    }
    
    BC15EdDSAPublicKey(final SubjectPublicKeyInfo subjectPublicKeyInfo) {
        super(subjectPublicKeyInfo);
    }
    
    BC15EdDSAPublicKey(final byte[] array, final byte[] array2) throws InvalidKeySpecException {
        super(array, array2);
    }
    
    @Override
    public EdECPoint getPoint() {
        byte[] array;
        if (this.eddsaPublicKey instanceof final Ed448PublicKeyParameters ed448PublicKeyParameters) {
            array = ed448PublicKeyParameters.getEncoded();
        }
        else {
            array = ((Ed448PublicKeyParameters)this.eddsaPublicKey).getEncoded();
        }
        return new EdECPoint(array[array.length - 1] != 0, new BigInteger(1, Arrays.reverse(Arrays.copyOfRange(array, 0, array.length - 1))));
    }
    
    @Override
    public NamedParameterSpec getParams() {
        if (this.eddsaPublicKey instanceof Ed448PublicKeyParameters) {
            return NamedParameterSpec.ED448;
        }
        return NamedParameterSpec.ED25519;
    }
}
