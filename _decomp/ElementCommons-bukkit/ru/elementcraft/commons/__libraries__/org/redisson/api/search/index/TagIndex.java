// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

public interface TagIndex extends FieldIndex
{
    TagIndex as(final String p0);
    
    TagIndex separator(final String p0);
    
    TagIndex sortMode(final SortMode p0);
    
    TagIndex caseSensitive();
    
    TagIndex noIndex();
    
    TagIndex withSuffixTrie();
    
    TagIndex indexEmpty();
    
    TagIndex indexMissing();
}
