// 
// Decompiled by Procyon v0.6.0
// 

package com.google.common.hash;

@ElementTypesAreNonnullByDefault
interface LongAddable
{
    void increment();
    
    void add(final long x);
    
    long sum();
}
