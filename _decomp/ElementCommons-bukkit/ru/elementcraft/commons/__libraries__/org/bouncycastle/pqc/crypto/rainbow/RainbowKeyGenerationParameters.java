// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.rainbow;

import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;

public class RainbowKeyGenerationParameters extends KeyGenerationParameters
{
    private RainbowParameters params;
    
    public RainbowKeyGenerationParameters(final SecureRandom secureRandom, final RainbowParameters params) {
        super(secureRandom, params.getVi()[params.getVi().length - 1] - params.getVi()[0]);
        this.params = params;
    }
    
    public RainbowParameters getParameters() {
        return this.params;
    }
}
