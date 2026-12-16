// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;

public class Ed25519KeyGenerationParameters extends KeyGenerationParameters
{
    public Ed25519KeyGenerationParameters(final SecureRandom secureRandom) {
        super(secureRandom, 256);
    }
}
