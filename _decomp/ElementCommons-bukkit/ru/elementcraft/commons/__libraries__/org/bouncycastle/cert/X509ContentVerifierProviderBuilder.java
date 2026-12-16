// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.ContentVerifierProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;

public interface X509ContentVerifierProviderBuilder
{
    ContentVerifierProvider build(final SubjectPublicKeyInfo p0) throws OperatorCreationException;
    
    ContentVerifierProvider build(final X509CertificateHolder p0) throws OperatorCreationException;
}
