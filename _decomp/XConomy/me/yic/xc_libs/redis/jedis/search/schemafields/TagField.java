// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.schemafields;

import me.yic.xc_libs.redis.jedis.search.SearchProtocol;
import me.yic.xc_libs.redis.jedis.params.IParams;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.search.FieldName;

public class TagField extends SchemaField
{
    private boolean sortable;
    private boolean sortableUNF;
    private boolean noIndex;
    private byte[] separator;
    private boolean caseSensitive;
    private boolean withSuffixTrie;
    
    public TagField(final String fieldName) {
        super(fieldName);
    }
    
    public TagField(final FieldName fieldName) {
        super(fieldName);
    }
    
    public static TagField of(final String fieldName) {
        return new TagField(fieldName);
    }
    
    public static TagField of(final FieldName fieldName) {
        return new TagField(fieldName);
    }
    
    @Override
    public TagField as(final String attribute) {
        super.as(attribute);
        return this;
    }
    
    public TagField sortable() {
        this.sortable = true;
        return this;
    }
    
    public TagField sortableUNF() {
        this.sortableUNF = true;
        return this;
    }
    
    public TagField sortableUnNormalizedForm() {
        return this.sortableUNF();
    }
    
    public TagField noIndex() {
        this.noIndex = true;
        return this;
    }
    
    public TagField separator(final char separator) {
        if (separator < '\u0080') {
            this.separator = new byte[] { (byte)separator };
        }
        else {
            this.separator = SafeEncoder.encode(String.valueOf(separator));
        }
        return this;
    }
    
    public TagField caseSensitive() {
        this.caseSensitive = true;
        return this;
    }
    
    public TagField withSuffixTrie() {
        this.withSuffixTrie = true;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        args.addParams(this.fieldName);
        args.add(SearchProtocol.SearchKeyword.TAG);
        if (this.separator != null) {
            args.add(SearchProtocol.SearchKeyword.SEPARATOR).add(this.separator);
        }
        if (this.sortableUNF) {
            args.add(SearchProtocol.SearchKeyword.SORTABLE).add(SearchProtocol.SearchKeyword.UNF);
        }
        else if (this.sortable) {
            args.add(SearchProtocol.SearchKeyword.SORTABLE);
        }
        if (this.noIndex) {
            args.add(SearchProtocol.SearchKeyword.NOINDEX);
        }
        if (this.caseSensitive) {
            args.add(SearchProtocol.SearchKeyword.CASESENSITIVE);
        }
        if (this.withSuffixTrie) {
            args.add(SearchProtocol.SearchKeyword.WITHSUFFIXTRIE);
        }
    }
}
