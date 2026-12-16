// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec;

public interface ECLookupTable
{
    int getSize();
    
    ECPoint lookup(final int p0);
    
    ECPoint lookupVar(final int p0);
}
