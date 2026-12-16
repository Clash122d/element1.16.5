// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;

public class DHValidationParameters
{
    private byte[] seed;
    private int counter;
    
    public DHValidationParameters(final byte[] array, final int counter) {
        this.seed = Arrays.clone(array);
        this.counter = counter;
    }
    
    public int getCounter() {
        return this.counter;
    }
    
    public byte[] getSeed() {
        return Arrays.clone(this.seed);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof DHValidationParameters)) {
            return false;
        }
        final DHValidationParameters dhValidationParameters = (DHValidationParameters)o;
        return dhValidationParameters.counter == this.counter && Arrays.areEqual(this.seed, dhValidationParameters.seed);
    }
    
    @Override
    public int hashCode() {
        return this.counter ^ Arrays.hashCode(this.seed);
    }
}
