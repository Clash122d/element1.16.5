// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.spec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.qtesla.QTESLASecurityCategory;
import java.security.spec.AlgorithmParameterSpec;

public class QTESLAParameterSpec implements AlgorithmParameterSpec
{
    public static final String PROVABLY_SECURE_I;
    public static final String PROVABLY_SECURE_III;
    private String securityCategory;
    
    public QTESLAParameterSpec(final String securityCategory) {
        this.securityCategory = securityCategory;
    }
    
    public String getSecurityCategory() {
        return this.securityCategory;
    }
    
    static {
        PROVABLY_SECURE_I = QTESLASecurityCategory.getName(5);
        PROVABLY_SECURE_III = QTESLASecurityCategory.getName(6);
    }
}
