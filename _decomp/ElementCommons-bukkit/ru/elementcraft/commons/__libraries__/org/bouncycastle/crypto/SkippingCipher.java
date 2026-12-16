// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto;

public interface SkippingCipher
{
    long skip(final long p0);
    
    long seekTo(final long p0);
    
    long getPosition();
}
