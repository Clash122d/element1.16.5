// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.rfc8032.Ed25519;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Signer;

public class Ed25519Signer implements Signer
{
    private final Buffer buffer;
    private boolean forSigning;
    private Ed25519PrivateKeyParameters privateKey;
    private Ed25519PublicKeyParameters publicKey;
    
    public Ed25519Signer() {
        this.buffer = new Buffer();
    }
    
    public void init(final boolean forSigning, final CipherParameters cipherParameters) {
        this.forSigning = forSigning;
        if (forSigning) {
            this.privateKey = (Ed25519PrivateKeyParameters)cipherParameters;
            this.publicKey = null;
        }
        else {
            this.privateKey = null;
            this.publicKey = (Ed25519PublicKeyParameters)cipherParameters;
        }
        this.reset();
    }
    
    public void update(final byte b) {
        this.buffer.write(b);
    }
    
    public void update(final byte[] b, final int off, final int len) {
        this.buffer.write(b, off, len);
    }
    
    public byte[] generateSignature() {
        if (!this.forSigning || null == this.privateKey) {
            throw new IllegalStateException("Ed25519Signer not initialised for signature generation.");
        }
        return this.buffer.generateSignature(this.privateKey);
    }
    
    public boolean verifySignature(final byte[] array) {
        if (this.forSigning || null == this.publicKey) {
            throw new IllegalStateException("Ed25519Signer not initialised for verification");
        }
        return this.buffer.verifySignature(this.publicKey, array);
    }
    
    public void reset() {
        this.buffer.reset();
    }
    
    private static class Buffer extends ByteArrayOutputStream
    {
        synchronized byte[] generateSignature(final Ed25519PrivateKeyParameters ed25519PrivateKeyParameters) {
            final byte[] array = new byte[64];
            ed25519PrivateKeyParameters.sign(0, null, this.buf, 0, this.count, array, 0);
            this.reset();
            return array;
        }
        
        synchronized boolean verifySignature(final Ed25519PublicKeyParameters ed25519PublicKeyParameters, final byte[] array) {
            if (64 != array.length) {
                this.reset();
                return false;
            }
            final boolean verify = Ed25519.verify(array, 0, ed25519PublicKeyParameters.getEncoded(), 0, this.buf, 0, this.count);
            this.reset();
            return verify;
        }
        
        @Override
        public synchronized void reset() {
            Arrays.fill(this.buf, 0, this.count, (byte)0);
            this.count = 0;
        }
    }
}
