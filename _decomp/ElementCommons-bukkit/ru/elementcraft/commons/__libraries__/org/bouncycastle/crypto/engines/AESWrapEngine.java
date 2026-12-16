// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BlockCipher;

public class AESWrapEngine extends RFC3394WrapEngine
{
    public AESWrapEngine() {
        super(new AESEngine());
    }
    
    public AESWrapEngine(final boolean b) {
        super(new AESEngine(), b);
    }
}
