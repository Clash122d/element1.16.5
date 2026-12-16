// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.security.spec.NamedParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import java.util.Optional;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import java.security.interfaces.EdECPrivateKey;

class BC15EdDSAPrivateKey extends BCEdDSAPrivateKey implements EdECPrivateKey
{
    BC15EdDSAPrivateKey(final AsymmetricKeyParameter asymmetricKeyParameter) {
        super(asymmetricKeyParameter);
    }
    
    BC15EdDSAPrivateKey(final PrivateKeyInfo privateKeyInfo) throws IOException {
        super(privateKeyInfo);
    }
    
    @Override
    public Optional<byte[]> getBytes() {
        if (this.eddsaPrivateKey instanceof final Ed448PrivateKeyParameters ed448PrivateKeyParameters) {
            return Optional.of(ed448PrivateKeyParameters.getEncoded());
        }
        return Optional.of(((Ed25519PrivateKeyParameters)this.eddsaPrivateKey).getEncoded());
    }
    
    @Override
    public NamedParameterSpec getParams() {
        if (this.eddsaPrivateKey instanceof Ed448PrivateKeyParameters) {
            return NamedParameterSpec.ED448;
        }
        return NamedParameterSpec.ED25519;
    }
}
