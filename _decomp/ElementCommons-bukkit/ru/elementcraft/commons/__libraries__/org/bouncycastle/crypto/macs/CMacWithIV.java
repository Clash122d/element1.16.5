// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.macs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BlockCipher;

public class CMacWithIV extends CMac
{
    public CMacWithIV(final BlockCipher blockCipher) {
        super(blockCipher);
    }
    
    public CMacWithIV(final BlockCipher blockCipher, final int n) {
        super(blockCipher, n);
    }
    
    @Override
    void validate(final CipherParameters cipherParameters) {
    }
}
