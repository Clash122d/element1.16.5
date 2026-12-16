// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.util;

import org.slf4j.LoggerFactory;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import org.slf4j.Logger;
import java.io.OutputStream;

public class DigestOutputStream extends OutputStream
{
    protected static final transient Logger LOG;
    protected static final transient boolean isDebugEnabled;
    private final MessageDigest messageDigest;
    private StringBuilder stringBuilder;
    
    public DigestOutputStream(final MessageDigest messageDigest) {
        this.messageDigest = messageDigest;
        if (DigestOutputStream.isDebugEnabled) {
            this.stringBuilder = new StringBuilder();
        }
    }
    
    @Override
    public void write(final byte[] arg0) {
        this.write(arg0, 0, arg0.length);
    }
    
    @Override
    public void write(final int arg0) {
        final byte asByte = (byte)arg0;
        this.messageDigest.update(asByte);
        if (DigestOutputStream.isDebugEnabled) {
            this.stringBuilder.append((char)asByte);
        }
    }
    
    @Override
    public void write(final byte[] arg0, final int arg1, final int arg2) {
        this.messageDigest.update(arg0, arg1, arg2);
        if (DigestOutputStream.isDebugEnabled) {
            this.stringBuilder.append(new String(arg0, arg1, arg2, StandardCharsets.UTF_8));
        }
    }
    
    public byte[] getDigestValue() {
        if (DigestOutputStream.isDebugEnabled) {
            DigestOutputStream.LOG.debug("Pre Digest: ");
            DigestOutputStream.LOG.debug(this.stringBuilder.toString());
            DigestOutputStream.LOG.debug("End pre Digest ");
            this.stringBuilder = new StringBuilder();
        }
        return this.messageDigest.digest();
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)DigestOutputStream.class);
        isDebugEnabled = DigestOutputStream.LOG.isDebugEnabled();
    }
}
