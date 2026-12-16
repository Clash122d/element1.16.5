// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.interfaces;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.TBSCertificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.X500Name;

public interface BCX509Certificate
{
    X500Name getIssuerX500Name();
    
    TBSCertificate getTBSCertificateNative();
    
    X500Name getSubjectX500Name();
}
