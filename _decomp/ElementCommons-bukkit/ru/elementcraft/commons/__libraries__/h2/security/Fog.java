// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security;

import ru.elementcraft.commons.__libraries__.h2.util.Bits;

public class Fog implements BlockCipher
{
    private int key;
    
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
        final int int1 = Bits.readInt(array, n);
        final int int2 = Bits.readInt(array, n + 4);
        final int int3 = Bits.readInt(array, n + 8);
        final int int4 = Bits.readInt(array, n + 12);
        final int key = this.key;
        final int rotateLeft = Integer.rotateLeft(int1 ^ key, int2);
        final int rotateLeft2 = Integer.rotateLeft(int3 ^ key, int2);
        final int rotateLeft3 = Integer.rotateLeft(int2 ^ key, rotateLeft);
        final int rotateLeft4 = Integer.rotateLeft(int4 ^ key, rotateLeft);
        Bits.writeInt(array2, n, rotateLeft);
        Bits.writeInt(array2, n + 4, rotateLeft3);
        Bits.writeInt(array2, n + 8, rotateLeft2);
        Bits.writeInt(array2, n + 12, rotateLeft4);
    }
    
    private void decryptBlock(final byte[] array, final byte[] array2, final int n) {
        final int int1 = Bits.readInt(array, n);
        final int int2 = Bits.readInt(array, n + 4);
        final int int3 = Bits.readInt(array, n + 8);
        final int int4 = Bits.readInt(array, n + 12);
        final int key = this.key;
        final int n2 = Integer.rotateRight(int2, int1) ^ key;
        final int n3 = Integer.rotateRight(int4, int1) ^ key;
        final int n4 = Integer.rotateRight(int1, n2) ^ key;
        final int n5 = Integer.rotateRight(int3, n2) ^ key;
        Bits.writeInt(array2, n, n4);
        Bits.writeInt(array2, n + 4, n2);
        Bits.writeInt(array2, n + 8, n5);
        Bits.writeInt(array2, n + 12, n3);
    }
    
    @Override
    public int getKeyLength() {
        return 16;
    }
    
    @Override
    public void setKey(final byte[] array) {
        this.key = (int)Bits.readLong(array, 0);
    }
}
