// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto;

public interface SignerWithRecovery extends Signer
{
    boolean hasFullMessage();
    
    byte[] getRecoveredMessage();
    
    void updateWithRecoveredMessage(final byte[] p0) throws InvalidCipherTextException;
}
