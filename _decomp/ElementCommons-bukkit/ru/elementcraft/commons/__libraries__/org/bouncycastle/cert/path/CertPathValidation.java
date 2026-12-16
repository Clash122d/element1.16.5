// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.path;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Memoable;

public interface CertPathValidation extends Memoable
{
    void validate(final CertPathValidationContext p0, final X509CertificateHolder p1) throws CertPathValidationException;
}
