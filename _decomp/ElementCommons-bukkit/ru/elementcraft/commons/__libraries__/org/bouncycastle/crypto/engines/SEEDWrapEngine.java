// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BlockCipher;

public class SEEDWrapEngine extends RFC3394WrapEngine
{
    public SEEDWrapEngine() {
        super(new SEEDEngine());
    }
}
