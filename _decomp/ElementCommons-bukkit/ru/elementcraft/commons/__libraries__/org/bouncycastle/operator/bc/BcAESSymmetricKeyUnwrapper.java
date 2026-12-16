// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Wrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.AESWrapEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.KeyParameter;

public class BcAESSymmetricKeyUnwrapper extends BcSymmetricKeyUnwrapper
{
    public BcAESSymmetricKeyUnwrapper(final KeyParameter keyParameter) {
        super(AESUtil.determineKeyEncAlg(keyParameter), new AESWrapEngine(), keyParameter);
    }
}
