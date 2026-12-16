// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.spec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.LMOtsParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.LMSigParameters;
import java.security.spec.AlgorithmParameterSpec;

public class LMSParameterSpec implements AlgorithmParameterSpec
{
    private final LMSigParameters lmSigParams;
    private final LMOtsParameters lmOtsParameters;
    
    public LMSParameterSpec(final LMSigParameters lmSigParams, final LMOtsParameters lmOtsParameters) {
        this.lmSigParams = lmSigParams;
        this.lmOtsParameters = lmOtsParameters;
    }
    
    public LMSigParameters getSigParams() {
        return this.lmSigParams;
    }
    
    public LMOtsParameters getOtsParams() {
        return this.lmOtsParameters;
    }
}
