// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.openssl;

public interface PEMEncryptor
{
    String getAlgorithm();
    
    byte[] getIV();
    
    byte[] encrypt(final byte[] p0) throws PEMException;
}
