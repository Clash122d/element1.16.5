// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.qtesla;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public final class QTESLAPublicKeyParameters extends AsymmetricKeyParameter
{
    private int securityCategory;
    private byte[] publicKey;
    
    public QTESLAPublicKeyParameters(final int securityCategory, final byte[] array) {
        super(false);
        if (array.length != QTESLASecurityCategory.getPublicSize(securityCategory)) {
            throw new IllegalArgumentException("invalid key size for security category");
        }
        this.securityCategory = securityCategory;
        this.publicKey = Arrays.clone(array);
    }
    
    public int getSecurityCategory() {
        return this.securityCategory;
    }
    
    public byte[] getPublicData() {
        return Arrays.clone(this.publicKey);
    }
}
