// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import javax.crypto.spec.IvParameterSpec;

public class AEADParameterSpec extends IvParameterSpec
{
    private final byte[] associatedData;
    private final int macSizeInBits;
    
    public AEADParameterSpec(final byte[] array, final int n) {
        this(array, n, null);
    }
    
    public AEADParameterSpec(final byte[] iv, final int macSizeInBits, final byte[] array) {
        super(iv);
        this.macSizeInBits = macSizeInBits;
        this.associatedData = Arrays.clone(array);
    }
    
    public int getMacSizeInBits() {
        return this.macSizeInBits;
    }
    
    public byte[] getAssociatedData() {
        return Arrays.clone(this.associatedData);
    }
    
    public byte[] getNonce() {
        return this.getIV();
    }
}
