// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;

public class ECKeyGenerationParameters extends KeyGenerationParameters
{
    private ECDomainParameters domainParams;
    
    public ECKeyGenerationParameters(final ECDomainParameters domainParams, final SecureRandom secureRandom) {
        super(secureRandom, domainParams.getN().bitLength());
        this.domainParams = domainParams;
    }
    
    public ECDomainParameters getDomainParameters() {
        return this.domainParams;
    }
}
