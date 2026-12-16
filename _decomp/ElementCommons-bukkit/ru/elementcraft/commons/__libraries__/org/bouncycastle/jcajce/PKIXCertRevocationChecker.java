// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce;

import java.security.cert.Certificate;
import java.security.cert.CertPathValidatorException;

public interface PKIXCertRevocationChecker
{
    void setParameter(final String p0, final Object p1);
    
    void initialize(final PKIXCertRevocationCheckerParameters p0) throws CertPathValidatorException;
    
    void check(final Certificate p0) throws CertPathValidatorException;
}
