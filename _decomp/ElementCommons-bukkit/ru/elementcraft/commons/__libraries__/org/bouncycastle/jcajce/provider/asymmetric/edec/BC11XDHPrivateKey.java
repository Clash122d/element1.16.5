// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.edec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X25519PrivateKeyParameters;
import java.util.Optional;
import java.security.spec.NamedParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X448PrivateKeyParameters;
import java.security.spec.AlgorithmParameterSpec;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import java.security.interfaces.XECPrivateKey;

class BC11XDHPrivateKey extends BCXDHPrivateKey implements XECPrivateKey
{
    BC11XDHPrivateKey(final AsymmetricKeyParameter asymmetricKeyParameter) {
        super(asymmetricKeyParameter);
    }
    
    BC11XDHPrivateKey(final PrivateKeyInfo privateKeyInfo) throws IOException {
        super(privateKeyInfo);
    }
    
    @Override
    public AlgorithmParameterSpec getParams() {
        if (this.xdhPrivateKey instanceof X448PrivateKeyParameters) {
            return NamedParameterSpec.X448;
        }
        return NamedParameterSpec.X25519;
    }
    
    @Override
    public Optional<byte[]> getScalar() {
        if (this.xdhPrivateKey instanceof final X448PrivateKeyParameters x448PrivateKeyParameters) {
            return Optional.of(x448PrivateKeyParameters.getEncoded());
        }
        return Optional.of(((X25519PrivateKeyParameters)this.xdhPrivateKey).getEncoded());
    }
}
