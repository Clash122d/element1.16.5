// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.mceliece;

import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;

public class McElieceCCA2KeyGenerationParameters extends KeyGenerationParameters
{
    private McElieceCCA2Parameters params;
    
    public McElieceCCA2KeyGenerationParameters(final SecureRandom secureRandom, final McElieceCCA2Parameters params) {
        super(secureRandom, 128);
        this.params = params;
    }
    
    public McElieceCCA2Parameters getParameters() {
        return this.params;
    }
}
