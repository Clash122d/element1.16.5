// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.modes;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BlockCipher;

public interface AEADBlockCipher extends AEADCipher
{
    BlockCipher getUnderlyingCipher();
}
