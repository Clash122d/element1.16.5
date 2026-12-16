// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.modes.gcm;

public interface GCMMultiplier
{
    void init(final byte[] p0);
    
    void multiplyH(final byte[] p0);
}
