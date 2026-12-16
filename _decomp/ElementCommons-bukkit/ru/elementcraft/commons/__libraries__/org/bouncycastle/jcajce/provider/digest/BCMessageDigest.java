// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.digest;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Xof;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;
import java.security.MessageDigest;

public class BCMessageDigest extends MessageDigest
{
    protected Digest digest;
    protected int digestSize;
    
    protected BCMessageDigest(final Digest digest) {
        super(digest.getAlgorithmName());
        this.digest = digest;
        this.digestSize = digest.getDigestSize();
    }
    
    protected BCMessageDigest(final Xof digest, final int n) {
        super(digest.getAlgorithmName());
        this.digest = digest;
        this.digestSize = n / 8;
    }
    
    public void engineReset() {
        this.digest.reset();
    }
    
    public void engineUpdate(final byte b) {
        this.digest.update(b);
    }
    
    public void engineUpdate(final byte[] array, final int n, final int n2) {
        this.digest.update(array, n, n2);
    }
    
    public int engineGetDigestLength() {
        return this.digestSize;
    }
    
    public byte[] engineDigest() {
        final byte[] array = new byte[this.digestSize];
        this.digest.doFinal(array, 0);
        return array;
    }
}
