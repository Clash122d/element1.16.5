// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import java.security.spec.AlgorithmParameterSpec;

public class SM2ParameterSpec implements AlgorithmParameterSpec
{
    private byte[] id;
    
    public SM2ParameterSpec(final byte[] array) {
        if (array == null) {
            throw new NullPointerException("id string cannot be null");
        }
        this.id = Arrays.clone(array);
    }
    
    public byte[] getID() {
        return Arrays.clone(this.id);
    }
}
