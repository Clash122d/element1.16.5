// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.rfc8032.Ed448;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed448PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Xof;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Signer;

public class Ed448phSigner implements Signer
{
    private final Xof prehash;
    private final byte[] context;
    private boolean forSigning;
    private Ed448PrivateKeyParameters privateKey;
    private Ed448PublicKeyParameters publicKey;
    
    public Ed448phSigner(final byte[] array) {
        this.prehash = Ed448.createPrehash();
        this.context = Arrays.clone(array);
    }
    
    public void init(final boolean forSigning, final CipherParameters cipherParameters) {
        this.forSigning = forSigning;
        if (forSigning) {
            this.privateKey = (Ed448PrivateKeyParameters)cipherParameters;
            this.publicKey = null;
        }
        else {
            this.privateKey = null;
            this.publicKey = (Ed448PublicKeyParameters)cipherParameters;
        }
        this.reset();
    }
    
    public void update(final byte b) {
        this.prehash.update(b);
    }
    
    public void update(final byte[] array, final int n, final int n2) {
        this.prehash.update(array, n, n2);
    }
    
    public byte[] generateSignature() {
        if (!this.forSigning || null == this.privateKey) {
            throw new IllegalStateException("Ed448phSigner not initialised for signature generation.");
        }
        final byte[] array = new byte[64];
        if (64 != this.prehash.doFinal(array, 0, 64)) {
            throw new IllegalStateException("Prehash digest failed");
        }
        final byte[] array2 = new byte[114];
        this.privateKey.sign(1, this.context, array, 0, 64, array2, 0);
        return array2;
    }
    
    public boolean verifySignature(final byte[] array) {
        if (this.forSigning || null == this.publicKey) {
            throw new IllegalStateException("Ed448phSigner not initialised for verification");
        }
        if (114 != array.length) {
            this.prehash.reset();
            return false;
        }
        return Ed448.verifyPrehash(array, 0, this.publicKey.getEncoded(), 0, this.context, this.prehash);
    }
    
    public void reset() {
        this.prehash.reset();
    }
}
