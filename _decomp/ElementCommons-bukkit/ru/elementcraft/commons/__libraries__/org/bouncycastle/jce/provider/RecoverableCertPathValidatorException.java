// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.provider;

import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;

class RecoverableCertPathValidatorException extends CertPathValidatorException
{
    public RecoverableCertPathValidatorException(final String msg, final Throwable cause, final CertPath certPath, final int index) {
        super(msg, cause, certPath, index);
    }
}
