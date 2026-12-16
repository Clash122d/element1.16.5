// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.ec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;

public interface ECPairTransform
{
    void init(final CipherParameters p0);
    
    ECPair transform(final ECPair p0);
}
