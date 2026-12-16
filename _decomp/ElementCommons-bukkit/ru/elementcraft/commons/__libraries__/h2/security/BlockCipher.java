// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security;

public interface BlockCipher
{
    public static final int ALIGN = 16;
    
    void setKey(final byte[] p0);
    
    void encrypt(final byte[] p0, final int p1, final int p2);
    
    void decrypt(final byte[] p0, final int p1, final int p2);
    
    int getKeyLength();
}
