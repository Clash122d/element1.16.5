// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.macs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.XofUtils;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.DataLengthException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.KeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Strings;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.CSHAKEDigest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Xof;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Mac;

public class KMAC implements Mac, Xof
{
    private static final byte[] padding;
    private final CSHAKEDigest cshake;
    private final int bitLength;
    private final int outputLength;
    private byte[] key;
    private boolean initialised;
    private boolean firstOutput;
    
    public KMAC(final int bitLength, final byte[] array) {
        this.cshake = new CSHAKEDigest(bitLength, Strings.toByteArray("KMAC"), array);
        this.bitLength = bitLength;
        this.outputLength = bitLength * 2 / 8;
    }
    
    public void init(final CipherParameters cipherParameters) throws IllegalArgumentException {
        this.key = Arrays.clone(((KeyParameter)cipherParameters).getKey());
        this.initialised = true;
        this.reset();
    }
    
    public String getAlgorithmName() {
        return "KMAC" + this.cshake.getAlgorithmName().substring(6);
    }
    
    public int getByteLength() {
        return this.cshake.getByteLength();
    }
    
    public int getMacSize() {
        return this.outputLength;
    }
    
    public int getDigestSize() {
        return this.outputLength;
    }
    
    public void update(final byte b) throws IllegalStateException {
        if (!this.initialised) {
            throw new IllegalStateException("KMAC not initialized");
        }
        this.cshake.update(b);
    }
    
    public void update(final byte[] array, final int n, final int n2) throws DataLengthException, IllegalStateException {
        if (!this.initialised) {
            throw new IllegalStateException("KMAC not initialized");
        }
        this.cshake.update(array, n, n2);
    }
    
    public int doFinal(final byte[] array, final int n) throws DataLengthException, IllegalStateException {
        if (this.firstOutput) {
            if (!this.initialised) {
                throw new IllegalStateException("KMAC not initialized");
            }
            final byte[] rightEncode = XofUtils.rightEncode(this.getMacSize() * 8);
            this.cshake.update(rightEncode, 0, rightEncode.length);
        }
        final int doFinal = this.cshake.doFinal(array, n, this.getMacSize());
        this.reset();
        return doFinal;
    }
    
    public int doFinal(final byte[] array, final int n, final int n2) {
        if (this.firstOutput) {
            if (!this.initialised) {
                throw new IllegalStateException("KMAC not initialized");
            }
            final byte[] rightEncode = XofUtils.rightEncode(n2 * 8);
            this.cshake.update(rightEncode, 0, rightEncode.length);
        }
        final int doFinal = this.cshake.doFinal(array, n, n2);
        this.reset();
        return doFinal;
    }
    
    public int doOutput(final byte[] array, final int n, final int n2) {
        if (this.firstOutput) {
            if (!this.initialised) {
                throw new IllegalStateException("KMAC not initialized");
            }
            final byte[] rightEncode = XofUtils.rightEncode(0L);
            this.cshake.update(rightEncode, 0, rightEncode.length);
            this.firstOutput = false;
        }
        return this.cshake.doOutput(array, n, n2);
    }
    
    public void reset() {
        this.cshake.reset();
        if (this.key != null) {
            if (this.bitLength == 128) {
                this.bytePad(this.key, 168);
            }
            else {
                this.bytePad(this.key, 136);
            }
        }
        this.firstOutput = true;
    }
    
    private void bytePad(final byte[] array, final int n) {
        final byte[] leftEncode = XofUtils.leftEncode(n);
        this.update(leftEncode, 0, leftEncode.length);
        final byte[] encode = encode(array);
        this.update(encode, 0, encode.length);
        int i = n - (leftEncode.length + encode.length) % n;
        if (i > 0 && i != n) {
            while (i > KMAC.padding.length) {
                this.update(KMAC.padding, 0, KMAC.padding.length);
                i -= KMAC.padding.length;
            }
            this.update(KMAC.padding, 0, i);
        }
    }
    
    private static byte[] encode(final byte[] array) {
        return Arrays.concatenate(XofUtils.leftEncode(array.length * 8), array);
    }
    
    static {
        padding = new byte[100];
    }
}
