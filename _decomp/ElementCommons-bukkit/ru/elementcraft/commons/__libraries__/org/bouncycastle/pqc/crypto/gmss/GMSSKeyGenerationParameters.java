// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.gmss;

import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;

public class GMSSKeyGenerationParameters extends KeyGenerationParameters
{
    private GMSSParameters params;
    
    public GMSSKeyGenerationParameters(final SecureRandom secureRandom, final GMSSParameters params) {
        super(secureRandom, 1);
        this.params = params;
    }
    
    public GMSSParameters getParameters() {
        return this.params;
    }
}
