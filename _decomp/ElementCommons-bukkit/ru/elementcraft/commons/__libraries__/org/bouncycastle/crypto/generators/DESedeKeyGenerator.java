// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DESParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DESedeParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;

public class DESedeKeyGenerator extends DESKeyGenerator
{
    private static final int MAX_IT = 20;
    
    @Override
    public void init(final KeyGenerationParameters keyGenerationParameters) {
        this.random = keyGenerationParameters.getRandom();
        this.strength = (keyGenerationParameters.getStrength() + 7) / 8;
        if (this.strength == 0 || this.strength == 21) {
            this.strength = 24;
        }
        else if (this.strength == 14) {
            this.strength = 16;
        }
        else if (this.strength != 24 && this.strength != 16) {
            throw new IllegalArgumentException("DESede key must be 192 or 128 bits long.");
        }
    }
    
    @Override
    public byte[] generateKey() {
        final byte[] array = new byte[this.strength];
        int n = 0;
        do {
            this.random.nextBytes(array);
            DESParameters.setOddParity(array);
        } while (++n < 20 && (DESedeParameters.isWeakKey(array, 0, array.length) || !DESedeParameters.isRealEDEKey(array, 0)));
        if (DESedeParameters.isWeakKey(array, 0, array.length) || !DESedeParameters.isRealEDEKey(array, 0)) {
            throw new IllegalStateException("Unable to generate DES-EDE key");
        }
        return array;
    }
}
