// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.eac.operator;

import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface EACSignatureVerifier
{
    ASN1ObjectIdentifier getUsageIdentifier();
    
    OutputStream getOutputStream();
    
    boolean verify(final byte[] p0);
}
