// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

public interface TextIndex extends FieldIndex
{
    TextIndex as(final String p0);
    
    TextIndex sortMode(final SortMode p0);
    
    TextIndex noStem();
    
    TextIndex noIndex();
    
    TextIndex withSuffixTrie();
    
    TextIndex phonetic(final PhoneticMatcher p0);
    
    TextIndex weight(final Double p0);
    
    TextIndex indexEmpty();
    
    TextIndex indexMissing();
}
