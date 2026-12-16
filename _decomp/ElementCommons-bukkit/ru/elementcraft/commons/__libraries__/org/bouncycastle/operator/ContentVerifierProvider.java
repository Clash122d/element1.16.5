// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;

public interface ContentVerifierProvider
{
    boolean hasAssociatedCertificate();
    
    X509CertificateHolder getAssociatedCertificate();
    
    ContentVerifier get(final AlgorithmIdentifier p0) throws OperatorCreationException;
}
