// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BlockCipher;

public class ARIAWrapEngine extends RFC3394WrapEngine
{
    public ARIAWrapEngine() {
        super(new ARIAEngine());
    }
    
    public ARIAWrapEngine(final boolean b) {
        super(new ARIAEngine(), b);
    }
}
