// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;

public class DSAValidationParameters
{
    private int usageIndex;
    private byte[] seed;
    private int counter;
    
    public DSAValidationParameters(final byte[] array, final int n) {
        this(array, n, -1);
    }
    
    public DSAValidationParameters(final byte[] array, final int counter, final int usageIndex) {
        this.seed = Arrays.clone(array);
        this.counter = counter;
        this.usageIndex = usageIndex;
    }
    
    public int getCounter() {
        return this.counter;
    }
    
    public byte[] getSeed() {
        return Arrays.clone(this.seed);
    }
    
    public int getUsageIndex() {
        return this.usageIndex;
    }
    
    @Override
    public int hashCode() {
        return this.counter ^ Arrays.hashCode(this.seed);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof DSAValidationParameters)) {
            return false;
        }
        final DSAValidationParameters dsaValidationParameters = (DSAValidationParameters)o;
        return dsaValidationParameters.counter == this.counter && Arrays.areEqual(this.seed, dsaValidationParameters.seed);
    }
}
