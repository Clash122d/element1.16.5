// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DESParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherKeyGenerator;

public class DESKeyGenerator extends CipherKeyGenerator
{
    @Override
    public void init(final KeyGenerationParameters keyGenerationParameters) {
        super.init(keyGenerationParameters);
        if (this.strength == 0 || this.strength == 7) {
            this.strength = 8;
        }
        else if (this.strength != 8) {
            throw new IllegalArgumentException("DES key must be 64 bits long.");
        }
    }
    
    @Override
    public byte[] generateKey() {
        final byte[] array = new byte[8];
        do {
            this.random.nextBytes(array);
            DESParameters.setOddParity(array);
        } while (DESParameters.isWeakKey(array, 0));
        return array;
    }
}
