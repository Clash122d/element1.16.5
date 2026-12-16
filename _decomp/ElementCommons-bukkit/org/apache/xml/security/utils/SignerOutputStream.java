// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import org.slf4j.LoggerFactory;
import org.apache.xml.security.signature.XMLSignatureException;
import org.apache.xml.security.algorithms.SignatureAlgorithm;
import org.slf4j.Logger;
import java.io.ByteArrayOutputStream;

public class SignerOutputStream extends ByteArrayOutputStream
{
    private static final Logger LOG;
    final SignatureAlgorithm sa;
    
    public SignerOutputStream(final SignatureAlgorithm sa) {
        this.sa = sa;
    }
    
    @Override
    public void write(final byte[] arg0) {
        try {
            this.sa.update(arg0);
        }
        catch (final XMLSignatureException e) {
            throw new RuntimeException("" + e);
        }
    }
    
    @Override
    public void write(final int arg0) {
        try {
            this.sa.update((byte)arg0);
        }
        catch (final XMLSignatureException e) {
            throw new RuntimeException("" + e);
        }
    }
    
    @Override
    public void write(final byte[] arg0, final int arg1, final int arg2) {
        if (SignerOutputStream.LOG.isDebugEnabled()) {
            SignerOutputStream.LOG.debug("Canonicalized SignedInfo:");
            final StringBuilder sb = new StringBuilder(arg2);
            for (int i = arg1; i < arg1 + arg2; ++i) {
                sb.append((char)arg0[i]);
            }
            SignerOutputStream.LOG.debug(sb.toString());
        }
        try {
            this.sa.update(arg0, arg1, arg2);
        }
        catch (final XMLSignatureException e) {
            throw new RuntimeException("" + e);
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)SignerOutputStream.class);
    }
}
