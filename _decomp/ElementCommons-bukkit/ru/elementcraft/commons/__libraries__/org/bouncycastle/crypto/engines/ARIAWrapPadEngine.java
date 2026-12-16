// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BlockCipher;

public class ARIAWrapPadEngine extends RFC5649WrapEngine
{
    public ARIAWrapPadEngine() {
        super(new ARIAEngine());
    }
}
