// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms;

import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;

public class LMSKeyGenerationParameters extends KeyGenerationParameters
{
    private final LMSParameters lmsParameters;
    
    public LMSKeyGenerationParameters(final LMSParameters lmsParameters, final SecureRandom secureRandom) {
        super(secureRandom, LmsUtils.calculateStrength(lmsParameters));
        this.lmsParameters = lmsParameters;
    }
    
    public LMSParameters getParameters() {
        return this.lmsParameters;
    }
}
