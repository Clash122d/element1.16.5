// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal;

import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import org.apache.xml.security.utils.UnsyncByteArrayOutputStream;
import org.slf4j.Logger;
import java.io.OutputStream;

public class DigesterOutputStream extends OutputStream
{
    private static final Logger LOG;
    private final boolean buffer;
    private UnsyncByteArrayOutputStream bos;
    private final MessageDigest md;
    
    public DigesterOutputStream(final MessageDigest md) {
        this(md, false);
    }
    
    public DigesterOutputStream(final MessageDigest md, final boolean buffer) {
        this.md = md;
        this.buffer = buffer;
        if (buffer) {
            this.bos = new UnsyncByteArrayOutputStream();
        }
    }
    
    @Override
    public void write(final int input) {
        if (this.buffer) {
            this.bos.write(input);
        }
        this.md.update((byte)input);
    }
    
    @Override
    public void write(final byte[] input, final int offset, final int len) {
        if (this.buffer) {
            this.bos.write(input, offset, len);
        }
        if (DigesterOutputStream.LOG.isDebugEnabled()) {
            DigesterOutputStream.LOG.debug("Pre-digested input:");
            final StringBuilder sb = new StringBuilder(len);
            for (int i = offset; i < offset + len; ++i) {
                sb.append((char)input[i]);
            }
            DigesterOutputStream.LOG.debug(sb.toString());
        }
        this.md.update(input, offset, len);
    }
    
    public byte[] getDigestValue() {
        return this.md.digest();
    }
    
    public InputStream getInputStream() {
        if (this.buffer) {
            return new ByteArrayInputStream(this.bos.toByteArray());
        }
        return null;
    }
    
    @Override
    public void close() throws IOException {
        if (this.buffer) {
            this.bos.close();
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)DigesterOutputStream.class);
    }
}
