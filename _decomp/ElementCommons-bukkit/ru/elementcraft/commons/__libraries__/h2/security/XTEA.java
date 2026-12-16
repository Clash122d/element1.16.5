// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;

public class XTEA implements BlockCipher
{
    private static final int DELTA = -1640531527;
    private int k0;
    private int k1;
    private int k2;
    private int k3;
    private int k4;
    private int k5;
    private int k6;
    private int k7;
    private int k8;
    private int k9;
    private int k10;
    private int k11;
    private int k12;
    private int k13;
    private int k14;
    private int k15;
    private int k16;
    private int k17;
    private int k18;
    private int k19;
    private int k20;
    private int k21;
    private int k22;
    private int k23;
    private int k24;
    private int k25;
    private int k26;
    private int k27;
    private int k28;
    private int k29;
    private int k30;
    private int k31;
    
    @Override
    public void setKey(final byte[] array) {
        final int[] array2 = new int[4];
        for (int i = 0; i < 16; i += 4) {
            array2[i / 4] = Bits.readInt(array, i);
        }
        final int[] array3 = new int[32];
        for (int j = 0, n = 0; j < 32; array3[j++] = n + array2[n & 0x3], n -= 1640531527, array3[j++] = n + array2[n >>> 11 & 0x3]) {}
        this.k0 = array3[0];
        this.k1 = array3[1];
        this.k2 = array3[2];
        this.k3 = array3[3];
        this.k4 = array3[4];
        this.k5 = array3[5];
        this.k6 = array3[6];
        this.k7 = array3[7];
        this.k8 = array3[8];
        this.k9 = array3[9];
        this.k10 = array3[10];
        this.k11 = array3[11];
        this.k12 = array3[12];
        this.k13 = array3[13];
        this.k14 = array3[14];
        this.k15 = array3[15];
        this.k16 = array3[16];
        this.k17 = array3[17];
        this.k18 = array3[18];
        this.k19 = array3[19];
        this.k20 = array3[20];
        this.k21 = array3[21];
        this.k22 = array3[22];
        this.k23 = array3[23];
        this.k24 = array3[24];
        this.k25 = array3[25];
        this.k26 = array3[26];
        this.k27 = array3[27];
        this.k28 = array3[28];
        this.k29 = array3[29];
        this.k30 = array3[30];
        this.k31 = array3[31];
    }
    
    @Override
    public void encrypt(final byte[] array, final int n, final int i) {
        if (i % 16 != 0) {
            throw DbException.getInternalError("unaligned len " + i);
        }
        for (int j = n; j < n + i; j += 8) {
            this.encryptBlock(array, array, j);
        }
    }
    
    @Override
    public void decrypt(final byte[] array, final int n, final int i) {
        if (i % 16 != 0) {
            throw DbException.getInternalError("unaligned len " + i);
        }
        for (int j = n; j < n + i; j += 8) {
            this.decryptBlock(array, array, j);
        }
    }
    
    private void encryptBlock(final byte[] array, final byte[] array2, final int n) {
        final int int1 = Bits.readInt(array, n);
        final int int2 = Bits.readInt(array, n + 4);
        final int n2 = int1 + ((int2 << 4 ^ int2 >>> 5) + int2 ^ this.k0);
        final int n3 = int2 + ((n2 >>> 5 ^ n2 << 4) + n2 ^ this.k1);
        final int n4 = n2 + ((n3 << 4 ^ n3 >>> 5) + n3 ^ this.k2);
        final int n5 = n3 + ((n4 >>> 5 ^ n4 << 4) + n4 ^ this.k3);
        final int n6 = n4 + ((n5 << 4 ^ n5 >>> 5) + n5 ^ this.k4);
        final int n7 = n5 + ((n6 >>> 5 ^ n6 << 4) + n6 ^ this.k5);
        final int n8 = n6 + ((n7 << 4 ^ n7 >>> 5) + n7 ^ this.k6);
        final int n9 = n7 + ((n8 >>> 5 ^ n8 << 4) + n8 ^ this.k7);
        final int n10 = n8 + ((n9 << 4 ^ n9 >>> 5) + n9 ^ this.k8);
        final int n11 = n9 + ((n10 >>> 5 ^ n10 << 4) + n10 ^ this.k9);
        final int n12 = n10 + ((n11 << 4 ^ n11 >>> 5) + n11 ^ this.k10);
        final int n13 = n11 + ((n12 >>> 5 ^ n12 << 4) + n12 ^ this.k11);
        final int n14 = n12 + ((n13 << 4 ^ n13 >>> 5) + n13 ^ this.k12);
        final int n15 = n13 + ((n14 >>> 5 ^ n14 << 4) + n14 ^ this.k13);
        final int n16 = n14 + ((n15 << 4 ^ n15 >>> 5) + n15 ^ this.k14);
        final int n17 = n15 + ((n16 >>> 5 ^ n16 << 4) + n16 ^ this.k15);
        final int n18 = n16 + ((n17 << 4 ^ n17 >>> 5) + n17 ^ this.k16);
        final int n19 = n17 + ((n18 >>> 5 ^ n18 << 4) + n18 ^ this.k17);
        final int n20 = n18 + ((n19 << 4 ^ n19 >>> 5) + n19 ^ this.k18);
        final int n21 = n19 + ((n20 >>> 5 ^ n20 << 4) + n20 ^ this.k19);
        final int n22 = n20 + ((n21 << 4 ^ n21 >>> 5) + n21 ^ this.k20);
        final int n23 = n21 + ((n22 >>> 5 ^ n22 << 4) + n22 ^ this.k21);
        final int n24 = n22 + ((n23 << 4 ^ n23 >>> 5) + n23 ^ this.k22);
        final int n25 = n23 + ((n24 >>> 5 ^ n24 << 4) + n24 ^ this.k23);
        final int n26 = n24 + ((n25 << 4 ^ n25 >>> 5) + n25 ^ this.k24);
        final int n27 = n25 + ((n26 >>> 5 ^ n26 << 4) + n26 ^ this.k25);
        final int n28 = n26 + ((n27 << 4 ^ n27 >>> 5) + n27 ^ this.k26);
        final int n29 = n27 + ((n28 >>> 5 ^ n28 << 4) + n28 ^ this.k27);
        final int n30 = n28 + ((n29 << 4 ^ n29 >>> 5) + n29 ^ this.k28);
        final int n31 = n29 + ((n30 >>> 5 ^ n30 << 4) + n30 ^ this.k29);
        final int n32 = n30 + ((n31 << 4 ^ n31 >>> 5) + n31 ^ this.k30);
        final int n33 = n31 + ((n32 >>> 5 ^ n32 << 4) + n32 ^ this.k31);
        Bits.writeInt(array2, n, n32);
        Bits.writeInt(array2, n + 4, n33);
    }
    
    private void decryptBlock(final byte[] array, final byte[] array2, final int n) {
        final int int1 = Bits.readInt(array, n);
        final int n2 = Bits.readInt(array, n + 4) - ((int1 >>> 5 ^ int1 << 4) + int1 ^ this.k31);
        final int n3 = int1 - ((n2 << 4 ^ n2 >>> 5) + n2 ^ this.k30);
        final int n4 = n2 - ((n3 >>> 5 ^ n3 << 4) + n3 ^ this.k29);
        final int n5 = n3 - ((n4 << 4 ^ n4 >>> 5) + n4 ^ this.k28);
        final int n6 = n4 - ((n5 >>> 5 ^ n5 << 4) + n5 ^ this.k27);
        final int n7 = n5 - ((n6 << 4 ^ n6 >>> 5) + n6 ^ this.k26);
        final int n8 = n6 - ((n7 >>> 5 ^ n7 << 4) + n7 ^ this.k25);
        final int n9 = n7 - ((n8 << 4 ^ n8 >>> 5) + n8 ^ this.k24);
        final int n10 = n8 - ((n9 >>> 5 ^ n9 << 4) + n9 ^ this.k23);
        final int n11 = n9 - ((n10 << 4 ^ n10 >>> 5) + n10 ^ this.k22);
        final int n12 = n10 - ((n11 >>> 5 ^ n11 << 4) + n11 ^ this.k21);
        final int n13 = n11 - ((n12 << 4 ^ n12 >>> 5) + n12 ^ this.k20);
        final int n14 = n12 - ((n13 >>> 5 ^ n13 << 4) + n13 ^ this.k19);
        final int n15 = n13 - ((n14 << 4 ^ n14 >>> 5) + n14 ^ this.k18);
        final int n16 = n14 - ((n15 >>> 5 ^ n15 << 4) + n15 ^ this.k17);
        final int n17 = n15 - ((n16 << 4 ^ n16 >>> 5) + n16 ^ this.k16);
        final int n18 = n16 - ((n17 >>> 5 ^ n17 << 4) + n17 ^ this.k15);
        final int n19 = n17 - ((n18 << 4 ^ n18 >>> 5) + n18 ^ this.k14);
        final int n20 = n18 - ((n19 >>> 5 ^ n19 << 4) + n19 ^ this.k13);
        final int n21 = n19 - ((n20 << 4 ^ n20 >>> 5) + n20 ^ this.k12);
        final int n22 = n20 - ((n21 >>> 5 ^ n21 << 4) + n21 ^ this.k11);
        final int n23 = n21 - ((n22 << 4 ^ n22 >>> 5) + n22 ^ this.k10);
        final int n24 = n22 - ((n23 >>> 5 ^ n23 << 4) + n23 ^ this.k9);
        final int n25 = n23 - ((n24 << 4 ^ n24 >>> 5) + n24 ^ this.k8);
        final int n26 = n24 - ((n25 >>> 5 ^ n25 << 4) + n25 ^ this.k7);
        final int n27 = n25 - ((n26 << 4 ^ n26 >>> 5) + n26 ^ this.k6);
        final int n28 = n26 - ((n27 >>> 5 ^ n27 << 4) + n27 ^ this.k5);
        final int n29 = n27 - ((n28 << 4 ^ n28 >>> 5) + n28 ^ this.k4);
        final int n30 = n28 - ((n29 >>> 5 ^ n29 << 4) + n29 ^ this.k3);
        final int n31 = n29 - ((n30 << 4 ^ n30 >>> 5) + n30 ^ this.k2);
        final int n32 = n30 - ((n31 >>> 5 ^ n31 << 4) + n31 ^ this.k1);
        Bits.writeInt(array2, n, n31 - ((n32 << 4 ^ n32 >>> 5) + n32 ^ this.k0));
        Bits.writeInt(array2, n + 4, n32);
    }
    
    @Override
    public int getKeyLength() {
        return 16;
    }
}
