// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.prng;

public interface EntropySource
{
    boolean isPredictionResistant();
    
    byte[] getEntropy();
    
    int entropySize();
}
