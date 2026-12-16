// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;

public class CramerShoupKeyGenerationParameters extends KeyGenerationParameters
{
    private CramerShoupParameters params;
    
    public CramerShoupKeyGenerationParameters(final SecureRandom secureRandom, final CramerShoupParameters params) {
        super(secureRandom, getStrength(params));
        this.params = params;
    }
    
    public CramerShoupParameters getParameters() {
        return this.params;
    }
    
    static int getStrength(final CramerShoupParameters cramerShoupParameters) {
        return cramerShoupParameters.getP().bitLength();
    }
}
