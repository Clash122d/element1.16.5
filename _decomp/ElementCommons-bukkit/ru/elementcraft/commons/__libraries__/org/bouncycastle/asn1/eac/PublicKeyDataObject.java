// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.eac;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public abstract class PublicKeyDataObject extends ASN1Object
{
    public static PublicKeyDataObject getInstance(final Object o) {
        if (o instanceof PublicKeyDataObject) {
            return (PublicKeyDataObject)o;
        }
        if (o == null) {
            return null;
        }
        final ASN1Sequence instance = ASN1Sequence.getInstance(o);
        if (ASN1ObjectIdentifier.getInstance(instance.getObjectAt(0)).on(EACObjectIdentifiers.id_TA_ECDSA)) {
            return new ECDSAPublicKey(instance);
        }
        return new RSAPublicKey(instance);
    }
    
    public abstract ASN1ObjectIdentifier getUsage();
}
