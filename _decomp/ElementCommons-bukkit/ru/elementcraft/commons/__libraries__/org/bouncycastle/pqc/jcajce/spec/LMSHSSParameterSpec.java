// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;

public class LMSHSSParameterSpec implements AlgorithmParameterSpec
{
    private final LMSParameterSpec[] specs;
    
    public LMSHSSParameterSpec(final LMSParameterSpec[] array) {
        this.specs = array.clone();
    }
    
    public LMSParameterSpec[] getLMSSpecs() {
        return this.specs.clone();
    }
}
