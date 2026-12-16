// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.prng;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.prng.drbg.SP80090DRBG;

interface DRBGProvider
{
    String getAlgorithm();
    
    SP80090DRBG get(final EntropySource p0);
}
