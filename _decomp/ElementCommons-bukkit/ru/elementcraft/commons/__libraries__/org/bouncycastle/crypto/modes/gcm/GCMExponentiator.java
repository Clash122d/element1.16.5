// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.modes.gcm;

public interface GCMExponentiator
{
    void init(final byte[] p0);
    
    void exponentiateX(final long p0, final byte[] p1);
}
