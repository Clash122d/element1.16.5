// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.qtesla;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public final class QTESLAPrivateKeyParameters extends AsymmetricKeyParameter
{
    private int securityCategory;
    private byte[] privateKey;
    
    public QTESLAPrivateKeyParameters(final int securityCategory, final byte[] array) {
        super(true);
        if (array.length != QTESLASecurityCategory.getPrivateSize(securityCategory)) {
            throw new IllegalArgumentException("invalid key size for security category");
        }
        this.securityCategory = securityCategory;
        this.privateKey = Arrays.clone(array);
    }
    
    public int getSecurityCategory() {
        return this.securityCategory;
    }
    
    public byte[] getSecret() {
        return Arrays.clone(this.privateKey);
    }
}
