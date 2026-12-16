// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import java.io.IOException;
import java.io.EOFException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.Streams;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.rfc8032.Ed25519;
import java.security.SecureRandom;

public final class Ed25519PrivateKeyParameters extends AsymmetricKeyParameter
{
    public static final int KEY_SIZE = 32;
    public static final int SIGNATURE_SIZE = 64;
    private final byte[] data;
    private Ed25519PublicKeyParameters cachedPublicKey;
    
    public Ed25519PrivateKeyParameters(final SecureRandom secureRandom) {
        super(true);
        Ed25519.generatePrivateKey(secureRandom, this.data = new byte[32]);
    }
    
    public Ed25519PrivateKeyParameters(final byte[] array, final int n) {
        super(true);
        System.arraycopy(array, n, this.data = new byte[32], 0, 32);
    }
    
    public Ed25519PrivateKeyParameters(final InputStream inputStream) throws IOException {
        super(true);
        this.data = new byte[32];
        if (32 != Streams.readFully(inputStream, this.data)) {
            throw new EOFException("EOF encountered in middle of Ed25519 private key");
        }
    }
    
    public void encode(final byte[] array, final int n) {
        System.arraycopy(this.data, 0, array, n, 32);
    }
    
    public byte[] getEncoded() {
        return Arrays.clone(this.data);
    }
    
    public Ed25519PublicKeyParameters generatePublicKey() {
        synchronized (this.data) {
            if (null == this.cachedPublicKey) {
                final byte[] array = new byte[32];
                Ed25519.generatePublicKey(this.data, 0, array, 0);
                this.cachedPublicKey = new Ed25519PublicKeyParameters(array, 0);
            }
            return this.cachedPublicKey;
        }
    }
    
    @Deprecated
    public void sign(final int n, final Ed25519PublicKeyParameters ed25519PublicKeyParameters, final byte[] array, final byte[] array2, final int n2, final int n3, final byte[] array3, final int n4) {
        this.sign(n, array, array2, n2, n3, array3, n4);
    }
    
    public void sign(final int n, final byte[] array, final byte[] array2, final int n2, final int n3, final byte[] array3, final int n4) {
        final Ed25519PublicKeyParameters generatePublicKey = this.generatePublicKey();
        final byte[] array4 = new byte[32];
        generatePublicKey.encode(array4, 0);
        switch (n) {
            case 0: {
                if (null != array) {
                    throw new IllegalArgumentException("ctx");
                }
                Ed25519.sign(this.data, 0, array4, 0, array2, n2, n3, array3, n4);
                break;
            }
            case 1: {
                Ed25519.sign(this.data, 0, array4, 0, array, array2, n2, n3, array3, n4);
                break;
            }
            case 2: {
                if (64 != n3) {
                    throw new IllegalArgumentException("msgLen");
                }
                Ed25519.signPrehash(this.data, 0, array4, 0, array, array2, n2, array3, n4);
                break;
            }
            default: {
                throw new IllegalArgumentException("algorithm");
            }
        }
    }
}
