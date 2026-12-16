// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.hash;

@ElementTypesAreNonnullByDefault
interface LongAddable
{
    void increment();
    
    void add(final long x);
    
    long sum();
}
