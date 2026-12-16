// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec;

public abstract class AbstractECLookupTable implements ECLookupTable
{
    public ECPoint lookupVar(final int n) {
        return this.lookup(n);
    }
}
