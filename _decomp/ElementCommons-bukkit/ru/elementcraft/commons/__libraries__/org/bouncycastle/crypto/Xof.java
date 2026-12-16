// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto;

public interface Xof extends ExtendedDigest
{
    int doFinal(final byte[] p0, final int p1, final int p2);
    
    int doOutput(final byte[] p0, final int p1, final int p2);
}
