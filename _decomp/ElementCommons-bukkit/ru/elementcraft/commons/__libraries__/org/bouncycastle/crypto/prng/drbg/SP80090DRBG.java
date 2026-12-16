// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.prng.drbg;

public interface SP80090DRBG
{
    int getBlockSize();
    
    int generate(final byte[] p0, final byte[] p1, final boolean p2);
    
    void reseed(final byte[] p0);
}
