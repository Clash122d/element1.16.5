// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.modes.kgcm;

public interface KGCMMultiplier
{
    void init(final long[] p0);
    
    void multiplyH(final long[] p0);
}
