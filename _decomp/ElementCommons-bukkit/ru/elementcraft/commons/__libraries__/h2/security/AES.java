// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security;

import ru.elementcraft.commons.__libraries__.h2.util.Bits;

public class AES implements BlockCipher
{
    private static final int[] RCON;
    private static final int[] FS;
    private static final int[] FT0;
    private static final int[] FT1;
    private static final int[] FT2;
    private static final int[] FT3;
    private static final int[] RS;
    private static final int[] RT0;
    private static final int[] RT1;
    private static final int[] RT2;
    private static final int[] RT3;
    private final int[] encKey;
    private final int[] decKey;
    
    public AES() {
        this.encKey = new int[44];
        this.decKey = new int[44];
    }
    
    private static int rot8(final int n) {
        return n >>> 8 | n << 24;
    }
    
    private static int xtime(final int n) {
        return (n << 1 ^ (((n & 0x80) != 0x0) ? 27 : 0)) & 0xFF;
    }
    
    private static int mul(final int[] array, final int[] array2, final int n, final int n2) {
        return (n != 0 && n2 != 0) ? array[(array2[n] + array2[n2]) % 255] : 0;
    }
    
    private static int getDec(final int n) {
        return AES.RT0[AES.FS[n >> 24 & 0xFF]] ^ AES.RT1[AES.FS[n >> 16 & 0xFF]] ^ AES.RT2[AES.FS[n >> 8 & 0xFF]] ^ AES.RT3[AES.FS[n & 0xFF]];
    }
    
    @Override
    public void setKey(final byte[] array) {
        int i = 0;
        int n = 0;
        while (i < 4) {
            this.encKey[i] = (this.decKey[i] = ((array[n++] & 0xFF) << 24 | (array[n++] & 0xFF) << 16 | (array[n++] & 0xFF) << 8 | (array[n++] & 0xFF)));
            ++i;
        }
        int n2 = 0;
        for (int j = 0; j < 10; ++j, n2 += 4) {
            this.encKey[n2 + 4] = (this.encKey[n2] ^ AES.RCON[j] ^ AES.FS[this.encKey[n2 + 3] >> 16 & 0xFF] << 24 ^ AES.FS[this.encKey[n2 + 3] >> 8 & 0xFF] << 16 ^ AES.FS[this.encKey[n2 + 3] & 0xFF] << 8 ^ AES.FS[this.encKey[n2 + 3] >> 24 & 0xFF]);
            this.encKey[n2 + 5] = (this.encKey[n2 + 1] ^ this.encKey[n2 + 4]);
            this.encKey[n2 + 6] = (this.encKey[n2 + 2] ^ this.encKey[n2 + 5]);
            this.encKey[n2 + 7] = (this.encKey[n2 + 3] ^ this.encKey[n2 + 6]);
        }
        int n3 = 0;
        this.decKey[n3++] = this.encKey[n2++];
        this.decKey[n3++] = this.encKey[n2++];
        this.decKey[n3++] = this.encKey[n2++];
        this.decKey[n3++] = this.encKey[n2++];
        for (int k = 1; k < 10; ++k) {
            n2 -= 8;
            this.decKey[n3++] = getDec(this.encKey[n2++]);
            this.decKey[n3++] = getDec(this.encKey[n2++]);
            this.decKey[n3++] = getDec(this.encKey[n2++]);
            this.decKey[n3++] = getDec(this.encKey[n2++]);
        }
        n2 -= 8;
        this.decKey[n3++] = this.encKey[n2++];
        this.decKey[n3++] = this.encKey[n2++];
        this.decKey[n3++] = this.encKey[n2++];
        this.decKey[n3] = this.encKey[n2];
    }
    
    @Override
    public void encrypt(final byte[] array, final int n, final int n2) {
        for (int i = n; i < n + n2; i += 16) {
            this.encryptBlock(array, array, i);
        }
    }
    
    @Override
    public void decrypt(final byte[] array, final int n, final int n2) {
        for (int i = n; i < n + n2; i += 16) {
            this.decryptBlock(array, array, i);
        }
    }
    
    private void encryptBlock(final byte[] array, final byte[] array2, final int n) {
        final int[] encKey = this.encKey;
        final int n2 = Bits.readInt(array, n) ^ encKey[0];
        final int n3 = Bits.readInt(array, n + 4) ^ encKey[1];
        final int n4 = Bits.readInt(array, n + 8) ^ encKey[2];
        final int n5 = Bits.readInt(array, n + 12) ^ encKey[3];
        final int n6 = AES.FT0[n2 >> 24 & 0xFF] ^ AES.FT1[n3 >> 16 & 0xFF] ^ AES.FT2[n4 >> 8 & 0xFF] ^ AES.FT3[n5 & 0xFF] ^ encKey[4];
        final int n7 = AES.FT0[n3 >> 24 & 0xFF] ^ AES.FT1[n4 >> 16 & 0xFF] ^ AES.FT2[n5 >> 8 & 0xFF] ^ AES.FT3[n2 & 0xFF] ^ encKey[5];
        final int n8 = AES.FT0[n4 >> 24 & 0xFF] ^ AES.FT1[n5 >> 16 & 0xFF] ^ AES.FT2[n2 >> 8 & 0xFF] ^ AES.FT3[n3 & 0xFF] ^ encKey[6];
        final int n9 = AES.FT0[n5 >> 24 & 0xFF] ^ AES.FT1[n2 >> 16 & 0xFF] ^ AES.FT2[n3 >> 8 & 0xFF] ^ AES.FT3[n4 & 0xFF] ^ encKey[7];
        final int n10 = AES.FT0[n6 >> 24 & 0xFF] ^ AES.FT1[n7 >> 16 & 0xFF] ^ AES.FT2[n8 >> 8 & 0xFF] ^ AES.FT3[n9 & 0xFF] ^ encKey[8];
        final int n11 = AES.FT0[n7 >> 24 & 0xFF] ^ AES.FT1[n8 >> 16 & 0xFF] ^ AES.FT2[n9 >> 8 & 0xFF] ^ AES.FT3[n6 & 0xFF] ^ encKey[9];
        final int n12 = AES.FT0[n8 >> 24 & 0xFF] ^ AES.FT1[n9 >> 16 & 0xFF] ^ AES.FT2[n6 >> 8 & 0xFF] ^ AES.FT3[n7 & 0xFF] ^ encKey[10];
        final int n13 = AES.FT0[n9 >> 24 & 0xFF] ^ AES.FT1[n6 >> 16 & 0xFF] ^ AES.FT2[n7 >> 8 & 0xFF] ^ AES.FT3[n8 & 0xFF] ^ encKey[11];
        final int n14 = AES.FT0[n10 >> 24 & 0xFF] ^ AES.FT1[n11 >> 16 & 0xFF] ^ AES.FT2[n12 >> 8 & 0xFF] ^ AES.FT3[n13 & 0xFF] ^ encKey[12];
        final int n15 = AES.FT0[n11 >> 24 & 0xFF] ^ AES.FT1[n12 >> 16 & 0xFF] ^ AES.FT2[n13 >> 8 & 0xFF] ^ AES.FT3[n10 & 0xFF] ^ encKey[13];
        final int n16 = AES.FT0[n12 >> 24 & 0xFF] ^ AES.FT1[n13 >> 16 & 0xFF] ^ AES.FT2[n10 >> 8 & 0xFF] ^ AES.FT3[n11 & 0xFF] ^ encKey[14];
        final int n17 = AES.FT0[n13 >> 24 & 0xFF] ^ AES.FT1[n10 >> 16 & 0xFF] ^ AES.FT2[n11 >> 8 & 0xFF] ^ AES.FT3[n12 & 0xFF] ^ encKey[15];
        final int n18 = AES.FT0[n14 >> 24 & 0xFF] ^ AES.FT1[n15 >> 16 & 0xFF] ^ AES.FT2[n16 >> 8 & 0xFF] ^ AES.FT3[n17 & 0xFF] ^ encKey[16];
        final int n19 = AES.FT0[n15 >> 24 & 0xFF] ^ AES.FT1[n16 >> 16 & 0xFF] ^ AES.FT2[n17 >> 8 & 0xFF] ^ AES.FT3[n14 & 0xFF] ^ encKey[17];
        final int n20 = AES.FT0[n16 >> 24 & 0xFF] ^ AES.FT1[n17 >> 16 & 0xFF] ^ AES.FT2[n14 >> 8 & 0xFF] ^ AES.FT3[n15 & 0xFF] ^ encKey[18];
        final int n21 = AES.FT0[n17 >> 24 & 0xFF] ^ AES.FT1[n14 >> 16 & 0xFF] ^ AES.FT2[n15 >> 8 & 0xFF] ^ AES.FT3[n16 & 0xFF] ^ encKey[19];
        final int n22 = AES.FT0[n18 >> 24 & 0xFF] ^ AES.FT1[n19 >> 16 & 0xFF] ^ AES.FT2[n20 >> 8 & 0xFF] ^ AES.FT3[n21 & 0xFF] ^ encKey[20];
        final int n23 = AES.FT0[n19 >> 24 & 0xFF] ^ AES.FT1[n20 >> 16 & 0xFF] ^ AES.FT2[n21 >> 8 & 0xFF] ^ AES.FT3[n18 & 0xFF] ^ encKey[21];
        final int n24 = AES.FT0[n20 >> 24 & 0xFF] ^ AES.FT1[n21 >> 16 & 0xFF] ^ AES.FT2[n18 >> 8 & 0xFF] ^ AES.FT3[n19 & 0xFF] ^ encKey[22];
        final int n25 = AES.FT0[n21 >> 24 & 0xFF] ^ AES.FT1[n18 >> 16 & 0xFF] ^ AES.FT2[n19 >> 8 & 0xFF] ^ AES.FT3[n20 & 0xFF] ^ encKey[23];
        final int n26 = AES.FT0[n22 >> 24 & 0xFF] ^ AES.FT1[n23 >> 16 & 0xFF] ^ AES.FT2[n24 >> 8 & 0xFF] ^ AES.FT3[n25 & 0xFF] ^ encKey[24];
        final int n27 = AES.FT0[n23 >> 24 & 0xFF] ^ AES.FT1[n24 >> 16 & 0xFF] ^ AES.FT2[n25 >> 8 & 0xFF] ^ AES.FT3[n22 & 0xFF] ^ encKey[25];
        final int n28 = AES.FT0[n24 >> 24 & 0xFF] ^ AES.FT1[n25 >> 16 & 0xFF] ^ AES.FT2[n22 >> 8 & 0xFF] ^ AES.FT3[n23 & 0xFF] ^ encKey[26];
        final int n29 = AES.FT0[n25 >> 24 & 0xFF] ^ AES.FT1[n22 >> 16 & 0xFF] ^ AES.FT2[n23 >> 8 & 0xFF] ^ AES.FT3[n24 & 0xFF] ^ encKey[27];
        final int n30 = AES.FT0[n26 >> 24 & 0xFF] ^ AES.FT1[n27 >> 16 & 0xFF] ^ AES.FT2[n28 >> 8 & 0xFF] ^ AES.FT3[n29 & 0xFF] ^ encKey[28];
        final int n31 = AES.FT0[n27 >> 24 & 0xFF] ^ AES.FT1[n28 >> 16 & 0xFF] ^ AES.FT2[n29 >> 8 & 0xFF] ^ AES.FT3[n26 & 0xFF] ^ encKey[29];
        final int n32 = AES.FT0[n28 >> 24 & 0xFF] ^ AES.FT1[n29 >> 16 & 0xFF] ^ AES.FT2[n26 >> 8 & 0xFF] ^ AES.FT3[n27 & 0xFF] ^ encKey[30];
        final int n33 = AES.FT0[n29 >> 24 & 0xFF] ^ AES.FT1[n26 >> 16 & 0xFF] ^ AES.FT2[n27 >> 8 & 0xFF] ^ AES.FT3[n28 & 0xFF] ^ encKey[31];
        final int n34 = AES.FT0[n30 >> 24 & 0xFF] ^ AES.FT1[n31 >> 16 & 0xFF] ^ AES.FT2[n32 >> 8 & 0xFF] ^ AES.FT3[n33 & 0xFF] ^ encKey[32];
        final int n35 = AES.FT0[n31 >> 24 & 0xFF] ^ AES.FT1[n32 >> 16 & 0xFF] ^ AES.FT2[n33 >> 8 & 0xFF] ^ AES.FT3[n30 & 0xFF] ^ encKey[33];
        final int n36 = AES.FT0[n32 >> 24 & 0xFF] ^ AES.FT1[n33 >> 16 & 0xFF] ^ AES.FT2[n30 >> 8 & 0xFF] ^ AES.FT3[n31 & 0xFF] ^ encKey[34];
        final int n37 = AES.FT0[n33 >> 24 & 0xFF] ^ AES.FT1[n30 >> 16 & 0xFF] ^ AES.FT2[n31 >> 8 & 0xFF] ^ AES.FT3[n32 & 0xFF] ^ encKey[35];
        final int n38 = AES.FT0[n34 >> 24 & 0xFF] ^ AES.FT1[n35 >> 16 & 0xFF] ^ AES.FT2[n36 >> 8 & 0xFF] ^ AES.FT3[n37 & 0xFF] ^ encKey[36];
        final int n39 = AES.FT0[n35 >> 24 & 0xFF] ^ AES.FT1[n36 >> 16 & 0xFF] ^ AES.FT2[n37 >> 8 & 0xFF] ^ AES.FT3[n34 & 0xFF] ^ encKey[37];
        final int n40 = AES.FT0[n36 >> 24 & 0xFF] ^ AES.FT1[n37 >> 16 & 0xFF] ^ AES.FT2[n34 >> 8 & 0xFF] ^ AES.FT3[n35 & 0xFF] ^ encKey[38];
        final int n41 = AES.FT0[n37 >> 24 & 0xFF] ^ AES.FT1[n34 >> 16 & 0xFF] ^ AES.FT2[n35 >> 8 & 0xFF] ^ AES.FT3[n36 & 0xFF] ^ encKey[39];
        final int n42 = (AES.FS[n38 >> 24 & 0xFF] << 24 | AES.FS[n39 >> 16 & 0xFF] << 16 | AES.FS[n40 >> 8 & 0xFF] << 8 | AES.FS[n41 & 0xFF]) ^ encKey[40];
        final int n43 = (AES.FS[n39 >> 24 & 0xFF] << 24 | AES.FS[n40 >> 16 & 0xFF] << 16 | AES.FS[n41 >> 8 & 0xFF] << 8 | AES.FS[n38 & 0xFF]) ^ encKey[41];
        final int n44 = (AES.FS[n40 >> 24 & 0xFF] << 24 | AES.FS[n41 >> 16 & 0xFF] << 16 | AES.FS[n38 >> 8 & 0xFF] << 8 | AES.FS[n39 & 0xFF]) ^ encKey[42];
        final int n45 = (AES.FS[n41 >> 24 & 0xFF] << 24 | AES.FS[n38 >> 16 & 0xFF] << 16 | AES.FS[n39 >> 8 & 0xFF] << 8 | AES.FS[n40 & 0xFF]) ^ encKey[43];
        Bits.writeInt(array2, n, n42);
        Bits.writeInt(array2, n + 4, n43);
        Bits.writeInt(array2, n + 8, n44);
        Bits.writeInt(array2, n + 12, n45);
    }
    
    private void decryptBlock(final byte[] array, final byte[] array2, final int n) {
        final int[] decKey = this.decKey;
        final int n2 = Bits.readInt(array, n) ^ decKey[0];
        final int n3 = Bits.readInt(array, n + 4) ^ decKey[1];
        final int n4 = Bits.readInt(array, n + 8) ^ decKey[2];
        final int n5 = Bits.readInt(array, n + 12) ^ decKey[3];
        final int n6 = AES.RT0[n2 >> 24 & 0xFF] ^ AES.RT1[n5 >> 16 & 0xFF] ^ AES.RT2[n4 >> 8 & 0xFF] ^ AES.RT3[n3 & 0xFF] ^ decKey[4];
        final int n7 = AES.RT0[n3 >> 24 & 0xFF] ^ AES.RT1[n2 >> 16 & 0xFF] ^ AES.RT2[n5 >> 8 & 0xFF] ^ AES.RT3[n4 & 0xFF] ^ decKey[5];
        final int n8 = AES.RT0[n4 >> 24 & 0xFF] ^ AES.RT1[n3 >> 16 & 0xFF] ^ AES.RT2[n2 >> 8 & 0xFF] ^ AES.RT3[n5 & 0xFF] ^ decKey[6];
        final int n9 = AES.RT0[n5 >> 24 & 0xFF] ^ AES.RT1[n4 >> 16 & 0xFF] ^ AES.RT2[n3 >> 8 & 0xFF] ^ AES.RT3[n2 & 0xFF] ^ decKey[7];
        final int n10 = AES.RT0[n6 >> 24 & 0xFF] ^ AES.RT1[n9 >> 16 & 0xFF] ^ AES.RT2[n8 >> 8 & 0xFF] ^ AES.RT3[n7 & 0xFF] ^ decKey[8];
        final int n11 = AES.RT0[n7 >> 24 & 0xFF] ^ AES.RT1[n6 >> 16 & 0xFF] ^ AES.RT2[n9 >> 8 & 0xFF] ^ AES.RT3[n8 & 0xFF] ^ decKey[9];
        final int n12 = AES.RT0[n8 >> 24 & 0xFF] ^ AES.RT1[n7 >> 16 & 0xFF] ^ AES.RT2[n6 >> 8 & 0xFF] ^ AES.RT3[n9 & 0xFF] ^ decKey[10];
        final int n13 = AES.RT0[n9 >> 24 & 0xFF] ^ AES.RT1[n8 >> 16 & 0xFF] ^ AES.RT2[n7 >> 8 & 0xFF] ^ AES.RT3[n6 & 0xFF] ^ decKey[11];
        final int n14 = AES.RT0[n10 >> 24 & 0xFF] ^ AES.RT1[n13 >> 16 & 0xFF] ^ AES.RT2[n12 >> 8 & 0xFF] ^ AES.RT3[n11 & 0xFF] ^ decKey[12];
        final int n15 = AES.RT0[n11 >> 24 & 0xFF] ^ AES.RT1[n10 >> 16 & 0xFF] ^ AES.RT2[n13 >> 8 & 0xFF] ^ AES.RT3[n12 & 0xFF] ^ decKey[13];
        final int n16 = AES.RT0[n12 >> 24 & 0xFF] ^ AES.RT1[n11 >> 16 & 0xFF] ^ AES.RT2[n10 >> 8 & 0xFF] ^ AES.RT3[n13 & 0xFF] ^ decKey[14];
        final int n17 = AES.RT0[n13 >> 24 & 0xFF] ^ AES.RT1[n12 >> 16 & 0xFF] ^ AES.RT2[n11 >> 8 & 0xFF] ^ AES.RT3[n10 & 0xFF] ^ decKey[15];
        final int n18 = AES.RT0[n14 >> 24 & 0xFF] ^ AES.RT1[n17 >> 16 & 0xFF] ^ AES.RT2[n16 >> 8 & 0xFF] ^ AES.RT3[n15 & 0xFF] ^ decKey[16];
        final int n19 = AES.RT0[n15 >> 24 & 0xFF] ^ AES.RT1[n14 >> 16 & 0xFF] ^ AES.RT2[n17 >> 8 & 0xFF] ^ AES.RT3[n16 & 0xFF] ^ decKey[17];
        final int n20 = AES.RT0[n16 >> 24 & 0xFF] ^ AES.RT1[n15 >> 16 & 0xFF] ^ AES.RT2[n14 >> 8 & 0xFF] ^ AES.RT3[n17 & 0xFF] ^ decKey[18];
        final int n21 = AES.RT0[n17 >> 24 & 0xFF] ^ AES.RT1[n16 >> 16 & 0xFF] ^ AES.RT2[n15 >> 8 & 0xFF] ^ AES.RT3[n14 & 0xFF] ^ decKey[19];
        final int n22 = AES.RT0[n18 >> 24 & 0xFF] ^ AES.RT1[n21 >> 16 & 0xFF] ^ AES.RT2[n20 >> 8 & 0xFF] ^ AES.RT3[n19 & 0xFF] ^ decKey[20];
        final int n23 = AES.RT0[n19 >> 24 & 0xFF] ^ AES.RT1[n18 >> 16 & 0xFF] ^ AES.RT2[n21 >> 8 & 0xFF] ^ AES.RT3[n20 & 0xFF] ^ decKey[21];
        final int n24 = AES.RT0[n20 >> 24 & 0xFF] ^ AES.RT1[n19 >> 16 & 0xFF] ^ AES.RT2[n18 >> 8 & 0xFF] ^ AES.RT3[n21 & 0xFF] ^ decKey[22];
        final int n25 = AES.RT0[n21 >> 24 & 0xFF] ^ AES.RT1[n20 >> 16 & 0xFF] ^ AES.RT2[n19 >> 8 & 0xFF] ^ AES.RT3[n18 & 0xFF] ^ decKey[23];
        final int n26 = AES.RT0[n22 >> 24 & 0xFF] ^ AES.RT1[n25 >> 16 & 0xFF] ^ AES.RT2[n24 >> 8 & 0xFF] ^ AES.RT3[n23 & 0xFF] ^ decKey[24];
        final int n27 = AES.RT0[n23 >> 24 & 0xFF] ^ AES.RT1[n22 >> 16 & 0xFF] ^ AES.RT2[n25 >> 8 & 0xFF] ^ AES.RT3[n24 & 0xFF] ^ decKey[25];
        final int n28 = AES.RT0[n24 >> 24 & 0xFF] ^ AES.RT1[n23 >> 16 & 0xFF] ^ AES.RT2[n22 >> 8 & 0xFF] ^ AES.RT3[n25 & 0xFF] ^ decKey[26];
        final int n29 = AES.RT0[n25 >> 24 & 0xFF] ^ AES.RT1[n24 >> 16 & 0xFF] ^ AES.RT2[n23 >> 8 & 0xFF] ^ AES.RT3[n22 & 0xFF] ^ decKey[27];
        final int n30 = AES.RT0[n26 >> 24 & 0xFF] ^ AES.RT1[n29 >> 16 & 0xFF] ^ AES.RT2[n28 >> 8 & 0xFF] ^ AES.RT3[n27 & 0xFF] ^ decKey[28];
        final int n31 = AES.RT0[n27 >> 24 & 0xFF] ^ AES.RT1[n26 >> 16 & 0xFF] ^ AES.RT2[n29 >> 8 & 0xFF] ^ AES.RT3[n28 & 0xFF] ^ decKey[29];
        final int n32 = AES.RT0[n28 >> 24 & 0xFF] ^ AES.RT1[n27 >> 16 & 0xFF] ^ AES.RT2[n26 >> 8 & 0xFF] ^ AES.RT3[n29 & 0xFF] ^ decKey[30];
        final int n33 = AES.RT0[n29 >> 24 & 0xFF] ^ AES.RT1[n28 >> 16 & 0xFF] ^ AES.RT2[n27 >> 8 & 0xFF] ^ AES.RT3[n26 & 0xFF] ^ decKey[31];
        final int n34 = AES.RT0[n30 >> 24 & 0xFF] ^ AES.RT1[n33 >> 16 & 0xFF] ^ AES.RT2[n32 >> 8 & 0xFF] ^ AES.RT3[n31 & 0xFF] ^ decKey[32];
        final int n35 = AES.RT0[n31 >> 24 & 0xFF] ^ AES.RT1[n30 >> 16 & 0xFF] ^ AES.RT2[n33 >> 8 & 0xFF] ^ AES.RT3[n32 & 0xFF] ^ decKey[33];
        final int n36 = AES.RT0[n32 >> 24 & 0xFF] ^ AES.RT1[n31 >> 16 & 0xFF] ^ AES.RT2[n30 >> 8 & 0xFF] ^ AES.RT3[n33 & 0xFF] ^ decKey[34];
        final int n37 = AES.RT0[n33 >> 24 & 0xFF] ^ AES.RT1[n32 >> 16 & 0xFF] ^ AES.RT2[n31 >> 8 & 0xFF] ^ AES.RT3[n30 & 0xFF] ^ decKey[35];
        final int n38 = AES.RT0[n34 >> 24 & 0xFF] ^ AES.RT1[n37 >> 16 & 0xFF] ^ AES.RT2[n36 >> 8 & 0xFF] ^ AES.RT3[n35 & 0xFF] ^ decKey[36];
        final int n39 = AES.RT0[n35 >> 24 & 0xFF] ^ AES.RT1[n34 >> 16 & 0xFF] ^ AES.RT2[n37 >> 8 & 0xFF] ^ AES.RT3[n36 & 0xFF] ^ decKey[37];
        final int n40 = AES.RT0[n36 >> 24 & 0xFF] ^ AES.RT1[n35 >> 16 & 0xFF] ^ AES.RT2[n34 >> 8 & 0xFF] ^ AES.RT3[n37 & 0xFF] ^ decKey[38];
        final int n41 = AES.RT0[n37 >> 24 & 0xFF] ^ AES.RT1[n36 >> 16 & 0xFF] ^ AES.RT2[n35 >> 8 & 0xFF] ^ AES.RT3[n34 & 0xFF] ^ decKey[39];
        final int n42 = (AES.RS[n38 >> 24 & 0xFF] << 24 | AES.RS[n41 >> 16 & 0xFF] << 16 | AES.RS[n40 >> 8 & 0xFF] << 8 | AES.RS[n39 & 0xFF]) ^ decKey[40];
        final int n43 = (AES.RS[n39 >> 24 & 0xFF] << 24 | AES.RS[n38 >> 16 & 0xFF] << 16 | AES.RS[n41 >> 8 & 0xFF] << 8 | AES.RS[n40 & 0xFF]) ^ decKey[41];
        final int n44 = (AES.RS[n40 >> 24 & 0xFF] << 24 | AES.RS[n39 >> 16 & 0xFF] << 16 | AES.RS[n38 >> 8 & 0xFF] << 8 | AES.RS[n41 & 0xFF]) ^ decKey[42];
        final int n45 = (AES.RS[n41 >> 24 & 0xFF] << 24 | AES.RS[n40 >> 16 & 0xFF] << 16 | AES.RS[n39 >> 8 & 0xFF] << 8 | AES.RS[n38 & 0xFF]) ^ decKey[43];
        Bits.writeInt(array2, n, n42);
        Bits.writeInt(array2, n + 4, n43);
        Bits.writeInt(array2, n + 8, n44);
        Bits.writeInt(array2, n + 12, n45);
    }
    
    @Override
    public int getKeyLength() {
        return 16;
    }
    
    static {
        RCON = new int[10];
        FS = new int[256];
        FT0 = new int[256];
        FT1 = new int[256];
        FT2 = new int[256];
        FT3 = new int[256];
        RS = new int[256];
        RT0 = new int[256];
        RT1 = new int[256];
        RT2 = new int[256];
        RT3 = new int[256];
        final int[] array = new int[256];
        final int[] array2 = new int[256];
        for (int i = 0, n = 1; i < 256; ++i, n ^= xtime(n)) {
            array2[array[i] = n] = i;
        }
        for (int j = 0, xtime = 1; j < 10; ++j, xtime = xtime(xtime)) {
            AES.RCON[j] = xtime << 24;
        }
        AES.FS[0] = 99;
        AES.RS[99] = 0;
        for (int k = 1; k < 256; ++k) {
            final int n3;
            final int n2 = n3 = array[255 - array2[k]];
            final int n4 = (n3 << 1 | n3 >> 7) & 0xFF;
            final int n5 = n2 ^ n4;
            final int n6 = (n4 << 1 | n4 >> 7) & 0xFF;
            final int n7 = n5 ^ n6;
            final int n8 = (n6 << 1 | n6 >> 7) & 0xFF;
            final int n9 = n7 ^ n8 ^ (((n8 << 1 | n8 >> 7) & 0xFF) ^ 0x63);
            AES.FS[k] = (n9 & 0xFF);
            AES.RS[n9] = (k & 0xFF);
        }
        for (int l = 0; l < 256; ++l) {
            final int n10 = AES.FS[l];
            final int xtime2 = xtime(n10);
            AES.FT0[l] = (n10 ^ xtime2 ^ n10 << 8 ^ n10 << 16 ^ xtime2 << 24);
            AES.FT1[l] = rot8(AES.FT0[l]);
            AES.FT2[l] = rot8(AES.FT1[l]);
            AES.FT3[l] = rot8(AES.FT2[l]);
            final int n11 = AES.RS[l];
            AES.RT0[l] = (mul(array, array2, 11, n11) ^ mul(array, array2, 13, n11) << 8 ^ mul(array, array2, 9, n11) << 16 ^ mul(array, array2, 14, n11) << 24);
            AES.RT1[l] = rot8(AES.RT0[l]);
            AES.RT2[l] = rot8(AES.RT1[l]);
            AES.RT3[l] = rot8(AES.RT2[l]);
        }
    }
}
