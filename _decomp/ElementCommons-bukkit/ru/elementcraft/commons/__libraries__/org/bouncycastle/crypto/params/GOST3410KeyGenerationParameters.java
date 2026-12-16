// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;

public class GOST3410KeyGenerationParameters extends KeyGenerationParameters
{
    private GOST3410Parameters params;
    
    public GOST3410KeyGenerationParameters(final SecureRandom secureRandom, final GOST3410Parameters params) {
        super(secureRandom, params.getP().bitLength() - 1);
        this.params = params;
    }
    
    public GOST3410Parameters getParameters() {
        return this.params;
    }
}
