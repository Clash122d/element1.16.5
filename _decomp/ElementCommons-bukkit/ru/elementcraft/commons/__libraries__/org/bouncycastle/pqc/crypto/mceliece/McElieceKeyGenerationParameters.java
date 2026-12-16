// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.mceliece;

import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;

public class McElieceKeyGenerationParameters extends KeyGenerationParameters
{
    private McElieceParameters params;
    
    public McElieceKeyGenerationParameters(final SecureRandom secureRandom, final McElieceParameters params) {
        super(secureRandom, 256);
        this.params = params;
    }
    
    public McElieceParameters getParameters() {
        return this.params;
    }
}
