// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.OutputLengthException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.DataLengthException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Integers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Pack;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.KeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BlockCipher;

public class NoekeonEngine implements BlockCipher
{
    private static final int SIZE = 16;
    private static final byte[] roundConstants;
    private final int[] k;
    private boolean _initialised;
    private boolean _forEncryption;
    
    public NoekeonEngine() {
        this.k = new int[4];
        this._initialised = false;
    }
    
    public String getAlgorithmName() {
        return "Noekeon";
    }
    
    public int getBlockSize() {
        return 16;
    }
    
    public void init(final boolean forEncryption, final CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof KeyParameter)) {
            throw new IllegalArgumentException("invalid parameter passed to Noekeon init - " + cipherParameters.getClass().getName());
        }
        this._forEncryption = forEncryption;
        this._initialised = true;
        Pack.bigEndianToInt(((KeyParameter)cipherParameters).getKey(), 0, this.k, 0, 4);
        if (!forEncryption) {
            final int n = this.k[0];
            final int n2 = this.k[1];
            final int n3 = this.k[2];
            final int n4 = this.k[3];
            final int n5 = n ^ n3;
            final int n6 = n5 ^ (Integers.rotateLeft(n5, 8) ^ Integers.rotateLeft(n5, 24));
            final int n7 = n2 ^ n6;
            final int n8 = n4 ^ n6;
            final int n9 = n7 ^ n8;
            final int n10 = n9 ^ (Integers.rotateLeft(n9, 8) ^ Integers.rotateLeft(n9, 24));
            final int n11 = n ^ n10;
            final int n12 = n3 ^ n10;
            this.k[0] = n11;
            this.k[1] = n7;
            this.k[2] = n12;
            this.k[3] = n8;
        }
    }
    
    public int processBlock(final byte[] array, final int n, final byte[] array2, final int n2) {
        if (!this._initialised) {
            throw new IllegalStateException(this.getAlgorithmName() + " not initialised");
        }
        if (n > array.length - 16) {
            throw new DataLengthException("input buffer too short");
        }
        if (n2 > array2.length - 16) {
            throw new OutputLengthException("output buffer too short");
        }
        return this._forEncryption ? this.encryptBlock(array, n, array2, n2) : this.decryptBlock(array, n, array2, n2);
    }
    
    public void reset() {
    }
    
    private int encryptBlock(final byte[] array, final int n, final byte[] array2, final int n2) {
        int bigEndianToInt = Pack.bigEndianToInt(array, n);
        int n3 = Pack.bigEndianToInt(array, n + 4);
        int n4 = Pack.bigEndianToInt(array, n + 8);
        int n5 = Pack.bigEndianToInt(array, n + 12);
        final int n6 = this.k[0];
        final int n7 = this.k[1];
        final int n8 = this.k[2];
        final int n9 = this.k[3];
        int n10 = 0;
        int n17;
        int n19;
        int n22;
        int n23;
        while (true) {
            final int n11 = bigEndianToInt ^ (NoekeonEngine.roundConstants[n10] & 0xFF);
            final int n12 = n11 ^ n4;
            final int n13 = n12 ^ (Integers.rotateLeft(n12, 8) ^ Integers.rotateLeft(n12, 24));
            final int n14 = n3 ^ n13;
            final int n15 = n5 ^ n13;
            final int n16 = n11 ^ n6;
            n17 = (n14 ^ n7);
            final int n18 = n4 ^ n8;
            n19 = (n15 ^ n9);
            final int n20 = n17 ^ n19;
            final int n21 = n20 ^ (Integers.rotateLeft(n20, 8) ^ Integers.rotateLeft(n20, 24));
            n22 = (n16 ^ n21);
            n23 = (n18 ^ n21);
            if (++n10 > 16) {
                break;
            }
            final int rotateLeft = Integers.rotateLeft(n17, 1);
            final int rotateLeft2 = Integers.rotateLeft(n23, 5);
            final int rotateLeft3 = Integers.rotateLeft(n19, 2);
            final int n24 = rotateLeft ^ (~rotateLeft3 & ~rotateLeft2);
            final int n25 = n22 ^ (rotateLeft2 & n24);
            final int n26 = rotateLeft3;
            final int n27 = n25;
            final int n28 = n26;
            final int n29 = rotateLeft2 ^ (n28 ^ n24 ^ n27);
            final int n30 = n24 ^ (~n27 & ~n29);
            bigEndianToInt = (n28 ^ (n29 & n30));
            n3 = Integers.rotateLeft(n30, 31);
            n4 = Integers.rotateLeft(n29, 27);
            n5 = Integers.rotateLeft(n27, 30);
        }
        Pack.intToBigEndian(n22, array2, n2);
        Pack.intToBigEndian(n17, array2, n2 + 4);
        Pack.intToBigEndian(n23, array2, n2 + 8);
        Pack.intToBigEndian(n19, array2, n2 + 12);
        return 16;
    }
    
    private int decryptBlock(final byte[] array, final int n, final byte[] array2, final int n2) {
        int bigEndianToInt = Pack.bigEndianToInt(array, n);
        int n3 = Pack.bigEndianToInt(array, n + 4);
        int n4 = Pack.bigEndianToInt(array, n + 8);
        int n5 = Pack.bigEndianToInt(array, n + 12);
        final int n6 = this.k[0];
        final int n7 = this.k[1];
        final int n8 = this.k[2];
        final int n9 = this.k[3];
        int n10 = 16;
        int n16;
        int n18;
        int n22;
        int n23;
        while (true) {
            final int n11 = bigEndianToInt ^ n4;
            final int n12 = n11 ^ (Integers.rotateLeft(n11, 8) ^ Integers.rotateLeft(n11, 24));
            final int n13 = n3 ^ n12;
            final int n14 = n5 ^ n12;
            final int n15 = bigEndianToInt ^ n6;
            n16 = (n13 ^ n7);
            final int n17 = n4 ^ n8;
            n18 = (n14 ^ n9);
            final int n19 = n16 ^ n18;
            final int n20 = n19 ^ (Integers.rotateLeft(n19, 8) ^ Integers.rotateLeft(n19, 24));
            final int n21 = n15 ^ n20;
            n22 = (n17 ^ n20);
            n23 = (n21 ^ (NoekeonEngine.roundConstants[n10] & 0xFF));
            if (--n10 < 0) {
                break;
            }
            final int rotateLeft = Integers.rotateLeft(n16, 1);
            final int rotateLeft2 = Integers.rotateLeft(n22, 5);
            final int rotateLeft3 = Integers.rotateLeft(n18, 2);
            final int n24 = rotateLeft ^ (~rotateLeft3 & ~rotateLeft2);
            final int n25 = n23 ^ (rotateLeft2 & n24);
            final int n26 = rotateLeft3;
            final int n27 = n25;
            final int n28 = n26;
            final int n29 = rotateLeft2 ^ (n28 ^ n24 ^ n27);
            final int n30 = n24 ^ (~n27 & ~n29);
            bigEndianToInt = (n28 ^ (n29 & n30));
            n3 = Integers.rotateLeft(n30, 31);
            n4 = Integers.rotateLeft(n29, 27);
            n5 = Integers.rotateLeft(n27, 30);
        }
        Pack.intToBigEndian(n23, array2, n2);
        Pack.intToBigEndian(n16, array2, n2 + 4);
        Pack.intToBigEndian(n22, array2, n2 + 8);
        Pack.intToBigEndian(n18, array2, n2 + 12);
        return 16;
    }
    
    static {
        roundConstants = new byte[] { -128, 27, 54, 108, -40, -85, 77, -102, 47, 94, -68, 99, -58, -105, 53, 106, -44 };
    }
}
