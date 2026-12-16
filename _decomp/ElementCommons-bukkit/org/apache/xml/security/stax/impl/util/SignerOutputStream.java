// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.util;

import org.slf4j.LoggerFactory;
import java.nio.charset.StandardCharsets;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.impl.algorithms.SignatureAlgorithm;
import org.slf4j.Logger;
import java.io.OutputStream;

public class SignerOutputStream extends OutputStream
{
    protected static final transient Logger LOG;
    protected static final transient boolean isDebugEnabled;
    private final SignatureAlgorithm signatureAlgorithm;
    private StringBuilder stringBuilder;
    
    public SignerOutputStream(final SignatureAlgorithm signatureAlgorithm) {
        this.signatureAlgorithm = signatureAlgorithm;
        if (SignerOutputStream.isDebugEnabled) {
            this.stringBuilder = new StringBuilder();
        }
    }
    
    @Override
    public void write(final byte[] arg0) {
        this.write(arg0, 0, arg0.length);
    }
    
    @Override
    public void write(final int arg0) {
        try {
            final byte asByte = (byte)arg0;
            this.signatureAlgorithm.engineUpdate(asByte);
            if (SignerOutputStream.isDebugEnabled) {
                this.stringBuilder.append((char)asByte);
            }
        }
        catch (final XMLSecurityException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void write(final byte[] arg0, final int arg1, final int arg2) {
        try {
            this.signatureAlgorithm.engineUpdate(arg0, arg1, arg2);
            if (SignerOutputStream.isDebugEnabled) {
                this.stringBuilder.append(new String(arg0, arg1, arg2, StandardCharsets.UTF_8));
            }
        }
        catch (final XMLSecurityException e) {
            throw new RuntimeException(e);
        }
    }
    
    public boolean verify(final byte[] signatureValue) throws XMLSecurityException {
        if (SignerOutputStream.isDebugEnabled) {
            SignerOutputStream.LOG.debug("Pre Signed: ");
            SignerOutputStream.LOG.debug(this.stringBuilder.toString());
            SignerOutputStream.LOG.debug("End pre Signed ");
            this.stringBuilder = new StringBuilder();
        }
        return this.signatureAlgorithm.engineVerify(signatureValue);
    }
    
    public byte[] sign() throws XMLSecurityException {
        if (SignerOutputStream.isDebugEnabled) {
            SignerOutputStream.LOG.debug("Pre Signed: ");
            SignerOutputStream.LOG.debug(this.stringBuilder.toString());
            SignerOutputStream.LOG.debug("End pre Signed ");
            this.stringBuilder = new StringBuilder();
        }
        return this.signatureAlgorithm.engineSign();
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)SignerOutputStream.class);
        isDebugEnabled = SignerOutputStream.LOG.isDebugEnabled();
    }
}
