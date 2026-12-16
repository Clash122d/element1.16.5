// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.qtesla;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.KeyGenerationParameters;
import java.security.SecureRandom;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;

public final class QTESLAKeyPairGenerator implements AsymmetricCipherKeyPairGenerator
{
    private int securityCategory;
    private SecureRandom secureRandom;
    
    public void init(final KeyGenerationParameters keyGenerationParameters) {
        final QTESLAKeyGenerationParameters qteslaKeyGenerationParameters = (QTESLAKeyGenerationParameters)keyGenerationParameters;
        this.secureRandom = qteslaKeyGenerationParameters.getRandom();
        this.securityCategory = qteslaKeyGenerationParameters.getSecurityCategory();
    }
    
    public AsymmetricCipherKeyPair generateKeyPair() {
        final byte[] allocatePrivate = this.allocatePrivate(this.securityCategory);
        final byte[] allocatePublic = this.allocatePublic(this.securityCategory);
        switch (this.securityCategory) {
            case 5: {
                QTesla1p.generateKeyPair(allocatePublic, allocatePrivate, this.secureRandom);
                break;
            }
            case 6: {
                QTesla3p.generateKeyPair(allocatePublic, allocatePrivate, this.secureRandom);
                break;
            }
            default: {
                throw new IllegalArgumentException("unknown security category: " + this.securityCategory);
            }
        }
        return new AsymmetricCipherKeyPair(new QTESLAPublicKeyParameters(this.securityCategory, allocatePublic), new QTESLAPrivateKeyParameters(this.securityCategory, allocatePrivate));
    }
    
    private byte[] allocatePrivate(final int n) {
        return new byte[QTESLASecurityCategory.getPrivateSize(n)];
    }
    
    private byte[] allocatePublic(final int n) {
        return new byte[QTESLASecurityCategory.getPublicSize(n)];
    }
}
