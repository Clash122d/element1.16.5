// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.ec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPoint;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;

public interface ECDecryptor
{
    void init(final CipherParameters p0);
    
    ECPoint decrypt(final ECPair p0);
}
