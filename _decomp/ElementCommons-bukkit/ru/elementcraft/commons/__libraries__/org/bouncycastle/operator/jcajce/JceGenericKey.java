// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import java.security.Key;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;

public class JceGenericKey extends GenericKey
{
    private static Object getRepresentation(final Key key) {
        final byte[] encoded = key.getEncoded();
        if (encoded != null) {
            return encoded;
        }
        return key;
    }
    
    public JceGenericKey(final AlgorithmIdentifier algorithmIdentifier, final Key key) {
        super(algorithmIdentifier, getRepresentation(key));
    }
}
