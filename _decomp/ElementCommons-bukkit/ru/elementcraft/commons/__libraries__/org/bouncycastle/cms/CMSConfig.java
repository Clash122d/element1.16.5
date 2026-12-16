// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class CMSConfig
{
    public static void setSigningEncryptionAlgorithmMapping(final String s, final String s2) {
        CMSSignedHelper.INSTANCE.setSigningEncryptionAlgorithmMapping(new ASN1ObjectIdentifier(s), s2);
    }
    
    @Deprecated
    public static void setSigningDigestAlgorithmMapping(final String s, final String s2) {
        final ASN1ObjectIdentifier asn1ObjectIdentifier = new ASN1ObjectIdentifier(s);
    }
}
