// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.xmss;

import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;

public final class XMSSMTKeyGenerationParameters extends KeyGenerationParameters
{
    private final XMSSMTParameters xmssmtParameters;
    
    public XMSSMTKeyGenerationParameters(final XMSSMTParameters xmssmtParameters, final SecureRandom secureRandom) {
        super(secureRandom, -1);
        this.xmssmtParameters = xmssmtParameters;
    }
    
    public XMSSMTParameters getParameters() {
        return this.xmssmtParameters;
    }
}
