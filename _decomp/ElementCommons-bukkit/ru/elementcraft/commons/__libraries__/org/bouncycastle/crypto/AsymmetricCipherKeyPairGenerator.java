// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto;

public interface AsymmetricCipherKeyPairGenerator
{
    void init(final KeyGenerationParameters p0);
    
    AsymmetricCipherKeyPair generateKeyPair();
}
