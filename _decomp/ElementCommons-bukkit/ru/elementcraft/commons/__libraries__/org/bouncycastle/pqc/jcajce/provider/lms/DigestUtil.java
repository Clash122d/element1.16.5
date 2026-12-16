// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.lms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Xof;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;

class DigestUtil
{
    public static byte[] getDigestResult(final Digest digest) {
        final byte[] array = new byte[getDigestSize(digest)];
        if (digest instanceof Xof) {
            ((Xof)digest).doFinal(array, 0, array.length);
        }
        else {
            digest.doFinal(array, 0);
        }
        return array;
    }
    
    public static int getDigestSize(final Digest digest) {
        if (digest instanceof Xof) {
            return digest.getDigestSize() * 2;
        }
        return digest.getDigestSize();
    }
    
    public static String getXMSSDigestName(final ASN1ObjectIdentifier obj) {
        if (obj.equals(NISTObjectIdentifiers.id_sha256)) {
            return "SHA256";
        }
        if (obj.equals(NISTObjectIdentifiers.id_sha512)) {
            return "SHA512";
        }
        if (obj.equals(NISTObjectIdentifiers.id_shake128)) {
            return "SHAKE128";
        }
        if (obj.equals(NISTObjectIdentifiers.id_shake256)) {
            return "SHAKE256";
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + obj);
    }
}
