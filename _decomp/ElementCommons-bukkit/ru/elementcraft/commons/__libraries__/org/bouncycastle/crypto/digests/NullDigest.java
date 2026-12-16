// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;

public class NullDigest implements Digest
{
    private OpenByteArrayOutputStream bOut;
    
    public NullDigest() {
        this.bOut = new OpenByteArrayOutputStream();
    }
    
    public String getAlgorithmName() {
        return "NULL";
    }
    
    public int getDigestSize() {
        return this.bOut.size();
    }
    
    public void update(final byte b) {
        this.bOut.write(b);
    }
    
    public void update(final byte[] b, final int off, final int len) {
        this.bOut.write(b, off, len);
    }
    
    public int doFinal(final byte[] array, final int n) {
        final int size = this.bOut.size();
        this.bOut.copy(array, n);
        this.reset();
        return size;
    }
    
    public void reset() {
        this.bOut.reset();
    }
    
    private static class OpenByteArrayOutputStream extends ByteArrayOutputStream
    {
        @Override
        public void reset() {
            super.reset();
            Arrays.clear(this.buf);
        }
        
        void copy(final byte[] array, final int n) {
            System.arraycopy(this.buf, 0, array, n, this.size());
        }
    }
}
