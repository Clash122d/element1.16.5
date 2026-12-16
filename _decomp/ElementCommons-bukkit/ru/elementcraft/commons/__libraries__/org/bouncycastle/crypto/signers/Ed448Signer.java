// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.signers;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.rfc8032.Ed448;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed448PublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Signer;

public class Ed448Signer implements Signer
{
    private final Buffer buffer;
    private final byte[] context;
    private boolean forSigning;
    private Ed448PrivateKeyParameters privateKey;
    private Ed448PublicKeyParameters publicKey;
    
    public Ed448Signer(final byte[] array) {
        this.buffer = new Buffer();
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
        this.buffer.write(b);
    }
    
    public void update(final byte[] b, final int off, final int len) {
        this.buffer.write(b, off, len);
    }
    
    public byte[] generateSignature() {
        if (!this.forSigning || null == this.privateKey) {
            throw new IllegalStateException("Ed448Signer not initialised for signature generation.");
        }
        return this.buffer.generateSignature(this.privateKey, this.context);
    }
    
    public boolean verifySignature(final byte[] array) {
        if (this.forSigning || null == this.publicKey) {
            throw new IllegalStateException("Ed448Signer not initialised for verification");
        }
        return this.buffer.verifySignature(this.publicKey, this.context, array);
    }
    
    public void reset() {
        this.buffer.reset();
    }
    
    private static class Buffer extends ByteArrayOutputStream
    {
        synchronized byte[] generateSignature(final Ed448PrivateKeyParameters ed448PrivateKeyParameters, final byte[] array) {
            final byte[] array2 = new byte[114];
            ed448PrivateKeyParameters.sign(0, array, this.buf, 0, this.count, array2, 0);
            this.reset();
            return array2;
        }
        
        synchronized boolean verifySignature(final Ed448PublicKeyParameters ed448PublicKeyParameters, final byte[] array, final byte[] array2) {
            if (114 != array2.length) {
                this.reset();
                return false;
            }
            final boolean verify = Ed448.verify(array2, 0, ed448PublicKeyParameters.getEncoded(), 0, array, this.buf, 0, this.count);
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
