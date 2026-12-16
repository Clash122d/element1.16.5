// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms;

public class LMSParameters
{
    private final LMSigParameters lmSigParam;
    private final LMOtsParameters lmOTSParam;
    
    public LMSParameters(final LMSigParameters lmSigParam, final LMOtsParameters lmOTSParam) {
        this.lmSigParam = lmSigParam;
        this.lmOTSParam = lmOTSParam;
    }
    
    public LMSigParameters getLMSigParam() {
        return this.lmSigParam;
    }
    
    public LMOtsParameters getLMOTSParam() {
        return this.lmOTSParam;
    }
}
