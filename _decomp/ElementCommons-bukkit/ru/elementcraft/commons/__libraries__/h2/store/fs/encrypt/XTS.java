// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.encrypt;

import ru.elementcraft.commons.__libraries__.h2.security.BlockCipher;

class XTS
{
    private static final int GF_128_FEEDBACK = 135;
    private static final int CIPHER_BLOCK_SIZE = 16;
    private final BlockCipher cipher;
    
    XTS(final BlockCipher cipher) {
        this.cipher = cipher;
    }
    
    void encrypt(final long n, final int n2, final byte[] array, final int n3) {
        final byte[] initTweak = this.initTweak(n);
        int n4;
        for (n4 = 0; n4 + 16 <= n2; n4 += 16) {
            if (n4 > 0) {
                updateTweak(initTweak);
            }
            xorTweak(array, n4 + n3, initTweak);
            this.cipher.encrypt(array, n4 + n3, 16);
            xorTweak(array, n4 + n3, initTweak);
        }
        if (n4 < n2) {
            updateTweak(initTweak);
            swap(array, n4 + n3, n4 - 16 + n3, n2 - n4);
            xorTweak(array, n4 - 16 + n3, initTweak);
            this.cipher.encrypt(array, n4 - 16 + n3, 16);
            xorTweak(array, n4 - 16 + n3, initTweak);
        }
    }
    
    void decrypt(final long n, final int n2, final byte[] array, final int n3) {
        byte[] initTweak;
        final byte[] array2 = initTweak = this.initTweak(n);
        int n4;
        for (n4 = 0; n4 + 16 <= n2; n4 += 16) {
            if (n4 > 0) {
                updateTweak(array2);
                if (n4 + 16 + 16 > n2 && n4 + 16 < n2) {
                    initTweak = array2.clone();
                    updateTweak(array2);
                }
            }
            xorTweak(array, n4 + n3, array2);
            this.cipher.decrypt(array, n4 + n3, 16);
            xorTweak(array, n4 + n3, array2);
        }
        if (n4 < n2) {
            swap(array, n4, n4 - 16 + n3, n2 - n4 + n3);
            xorTweak(array, n4 - 16 + n3, initTweak);
            this.cipher.decrypt(array, n4 - 16 + n3, 16);
            xorTweak(array, n4 - 16 + n3, initTweak);
        }
    }
    
    private byte[] initTweak(long n) {
        final byte[] array = new byte[16];
        for (int i = 0; i < 16; ++i, n >>>= 8) {
            array[i] = (byte)(n & 0xFFL);
        }
        this.cipher.encrypt(array, 0, 16);
        return array;
    }
    
    private static void xorTweak(final byte[] array, final int n, final byte[] array2) {
        for (int i = 0; i < 16; ++i) {
            final int n2 = n + i;
            array[n2] ^= array2[i];
        }
    }
    
    private static void updateTweak(final byte[] array) {
        int n = 0;
        int n2 = 0;
        for (int i = 0; i < 16; ++i) {
            n2 = (byte)(array[i] >> 7 & 0x1);
            array[i] = (byte)((array[i] << 1) + n & 0xFF);
            n = n2;
        }
        if (n2 != 0) {
            final int n3 = 0;
            array[n3] ^= (byte)135;
        }
    }
    
    private static void swap(final byte[] array, final int n, final int n2, final int n3) {
        for (int i = 0; i < n3; ++i) {
            final byte b = array[n + i];
            array[n + i] = array[n2 + i];
            array[n2 + i] = b;
        }
    }
}
