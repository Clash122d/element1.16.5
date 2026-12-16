// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.provider;

import java.security.cert.Certificate;
import java.security.cert.CertPathValidatorException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.PKIXCertRevocationCheckerParameters;
import java.security.cert.PKIXCertPathChecker;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.PKIXCertRevocationChecker;

class WrappedRevocationChecker implements PKIXCertRevocationChecker
{
    private final PKIXCertPathChecker checker;
    
    public WrappedRevocationChecker(final PKIXCertPathChecker checker) {
        this.checker = checker;
    }
    
    public void setParameter(final String s, final Object o) {
    }
    
    public void initialize(final PKIXCertRevocationCheckerParameters pkixCertRevocationCheckerParameters) throws CertPathValidatorException {
        this.checker.init(false);
    }
    
    public void check(final Certificate cert) throws CertPathValidatorException {
        this.checker.check(cert);
    }
}
