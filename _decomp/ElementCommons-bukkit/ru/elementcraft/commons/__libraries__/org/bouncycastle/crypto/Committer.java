// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto;

public interface Committer
{
    Commitment commit(final byte[] p0);
    
    boolean isRevealed(final Commitment p0, final byte[] p1);
}
