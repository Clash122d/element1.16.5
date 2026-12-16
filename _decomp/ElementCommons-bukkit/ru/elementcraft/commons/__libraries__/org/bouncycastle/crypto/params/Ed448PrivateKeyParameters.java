// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import java.io.IOException;
import java.io.EOFException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.Streams;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.rfc8032.Ed448;
import java.security.SecureRandom;

public final class Ed448PrivateKeyParameters extends AsymmetricKeyParameter
{
    public static final int KEY_SIZE = 57;
    public static final int SIGNATURE_SIZE = 114;
    private final byte[] data;
    private Ed448PublicKeyParameters cachedPublicKey;
    
    public Ed448PrivateKeyParameters(final SecureRandom secureRandom) {
        super(true);
        Ed448.generatePrivateKey(secureRandom, this.data = new byte[57]);
    }
    
    public Ed448PrivateKeyParameters(final byte[] array, final int n) {
        super(true);
        System.arraycopy(array, n, this.data = new byte[57], 0, 57);
    }
    
    public Ed448PrivateKeyParameters(final InputStream inputStream) throws IOException {
        super(true);
        this.data = new byte[57];
        if (57 != Streams.readFully(inputStream, this.data)) {
            throw new EOFException("EOF encountered in middle of Ed448 private key");
        }
    }
    
    public void encode(final byte[] array, final int n) {
        System.arraycopy(this.data, 0, array, n, 57);
    }
    
    public byte[] getEncoded() {
        return Arrays.clone(this.data);
    }
    
    public Ed448PublicKeyParameters generatePublicKey() {
        synchronized (this.data) {
            if (null == this.cachedPublicKey) {
                final byte[] array = new byte[57];
                Ed448.generatePublicKey(this.data, 0, array, 0);
                this.cachedPublicKey = new Ed448PublicKeyParameters(array, 0);
            }
            return this.cachedPublicKey;
        }
    }
    
    @Deprecated
    public void sign(final int n, final Ed448PublicKeyParameters ed448PublicKeyParameters, final byte[] array, final byte[] array2, final int n2, final int n3, final byte[] array3, final int n4) {
        this.sign(n, array, array2, n2, n3, array3, n4);
    }
    
    public void sign(final int n, final byte[] array, final byte[] array2, final int n2, final int n3, final byte[] array3, final int n4) {
        final Ed448PublicKeyParameters generatePublicKey = this.generatePublicKey();
        final byte[] array4 = new byte[57];
        generatePublicKey.encode(array4, 0);
        switch (n) {
            case 0: {
                Ed448.sign(this.data, 0, array4, 0, array, array2, n2, n3, array3, n4);
                break;
            }
            case 1: {
                if (64 != n3) {
                    throw new IllegalArgumentException("msgLen");
                }
                Ed448.signPrehash(this.data, 0, array4, 0, array, array2, n2, array3, n4);
                break;
            }
            default: {
                throw new IllegalArgumentException("algorithm");
            }
        }
    }
}
