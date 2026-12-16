// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

public interface NumericIndex extends FieldIndex
{
    NumericIndex as(final String p0);
    
    NumericIndex sortMode(final SortMode p0);
    
    NumericIndex noIndex();
    
    NumericIndex indexMissing();
}
