// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import org.slf4j.LoggerFactory;
import org.apache.xml.security.algorithms.MessageDigestAlgorithm;
import org.slf4j.Logger;
import java.io.ByteArrayOutputStream;

public class DigesterOutputStream extends ByteArrayOutputStream
{
    private static final Logger LOG;
    final MessageDigestAlgorithm mda;
    
    public DigesterOutputStream(final MessageDigestAlgorithm mda) {
        this.mda = mda;
    }
    
    @Override
    public void write(final byte[] arg0) {
        this.write(arg0, 0, arg0.length);
    }
    
    @Override
    public void write(final int arg0) {
        this.mda.update((byte)arg0);
    }
    
    @Override
    public void write(final byte[] arg0, final int arg1, final int arg2) {
        if (DigesterOutputStream.LOG.isDebugEnabled()) {
            DigesterOutputStream.LOG.debug("Pre-digested input:");
            final StringBuilder sb = new StringBuilder(arg2);
            for (int i = arg1; i < arg1 + arg2; ++i) {
                sb.append((char)arg0[i]);
            }
            DigesterOutputStream.LOG.debug(sb.toString());
        }
        this.mda.update(arg0, arg1, arg2);
    }
    
    public byte[] getDigestValue() {
        return this.mda.digest();
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)DigesterOutputStream.class);
    }
}
