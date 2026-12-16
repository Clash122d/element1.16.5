// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.qtesla;

import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;

public class QTESLAKeyGenerationParameters extends KeyGenerationParameters
{
    private final int securityCategory;
    
    public QTESLAKeyGenerationParameters(final int securityCategory, final SecureRandom secureRandom) {
        super(secureRandom, -1);
        QTESLASecurityCategory.getPrivateSize(securityCategory);
        this.securityCategory = securityCategory;
    }
    
    public int getSecurityCategory() {
        return this.securityCategory;
    }
}
