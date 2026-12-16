// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

public final class TagIndexParams implements TagIndex
{
    private final String fieldName;
    private String as;
    private SortMode sortMode;
    private boolean noIndex;
    private boolean caseSensitive;
    private boolean withSuffixTrie;
    private String separator;
    private boolean indexEmpty;
    private boolean indexMissing;
    
    TagIndexParams(final String name) {
        this.fieldName = name;
    }
    
    @Override
    public TagIndexParams as(final String as) {
        this.as = as;
        return this;
    }
    
    @Override
    public TagIndexParams separator(final String separator) {
        if (separator.length() != 1) {
            throw new IllegalArgumentException("Separator should be a single character");
        }
        this.separator = separator;
        return this;
    }
    
    @Override
    public TagIndexParams sortMode(final SortMode sortMode) {
        this.sortMode = sortMode;
        return this;
    }
    
    @Override
    public TagIndexParams caseSensitive() {
        this.caseSensitive = true;
        return this;
    }
    
    @Override
    public TagIndexParams noIndex() {
        this.noIndex = true;
        return this;
    }
    
    @Override
    public TagIndexParams withSuffixTrie() {
        this.withSuffixTrie = true;
        return this;
    }
    
    @Override
    public TagIndexParams indexEmpty() {
        this.indexEmpty = true;
        return this;
    }
    
    @Override
    public TagIndexParams indexMissing() {
        this.indexMissing = true;
        return this;
    }
    
    public String getFieldName() {
        return this.fieldName;
    }
    
    public String getAs() {
        return this.as;
    }
    
    public SortMode getSortMode() {
        return this.sortMode;
    }
    
    public boolean isCaseSensitive() {
        return this.caseSensitive;
    }
    
    public boolean isNoIndex() {
        return this.noIndex;
    }
    
    public boolean isWithSuffixTrie() {
        return this.withSuffixTrie;
    }
    
    public String getSeparator() {
        return this.separator;
    }
    
    public boolean isIndexEmpty() {
        return this.indexEmpty;
    }
    
    public boolean isIndexMissing() {
        return this.indexMissing;
    }
}
