// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.util;

import java.security.spec.AlgorithmParameterSpec;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.io.IOException;
import org.apache.xml.security.encryption.XMLCipherUtil;
import java.io.OutputStream;
import java.security.Key;
import javax.crypto.Cipher;
import java.io.FilterOutputStream;

public class IVSplittingOutputStream extends FilterOutputStream
{
    private ReplaceableOuputStream replaceableOuputStream;
    private final byte[] iv;
    private final int ivLength;
    private int pos;
    private final Cipher cipher;
    private final Key secretKey;
    
    public IVSplittingOutputStream(final OutputStream out, final Cipher cipher, final Key secretKey, final int ivLength) {
        super(out);
        this.ivLength = ivLength;
        this.iv = new byte[ivLength];
        this.cipher = cipher;
        this.secretKey = secretKey;
    }
    
    public byte[] getIv() {
        return this.iv;
    }
    
    public boolean isIVComplete() {
        return this.pos == this.iv.length;
    }
    
    private void initializeCipher() throws IOException {
        final AlgorithmParameterSpec iv = XMLCipherUtil.constructBlockCipherParameters(this.cipher.getAlgorithm().toUpperCase().contains("GCM"), this.getIv());
        try {
            this.cipher.init(2, this.secretKey, iv);
        }
        catch (final InvalidKeyException e) {
            throw new IOException(e);
        }
        catch (final InvalidAlgorithmParameterException e2) {
            throw new IOException(e2);
        }
    }
    
    @Override
    public void write(final int b) throws IOException {
        if (this.pos >= this.ivLength) {
            this.initializeCipher();
            this.out.write(b);
            this.replaceableOuputStream.setNewOutputStream(this.out);
            return;
        }
        this.iv[this.pos++] = (byte)b;
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.write(b, 0, b.length);
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        final int missingBytes = this.ivLength - this.pos;
        if (missingBytes > len) {
            System.arraycopy(b, off, this.iv, this.pos, len);
            this.pos += len;
        }
        else {
            System.arraycopy(b, off, this.iv, this.pos, missingBytes);
            this.pos += missingBytes;
            this.initializeCipher();
            this.out.write(b, off + missingBytes, len - missingBytes);
            this.replaceableOuputStream.setNewOutputStream(this.out);
        }
    }
    
    public void setParentOutputStream(final ReplaceableOuputStream replaceableOuputStream) {
        this.replaceableOuputStream = replaceableOuputStream;
    }
}
