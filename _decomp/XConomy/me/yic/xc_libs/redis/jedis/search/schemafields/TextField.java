// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.schemafields;

import me.yic.xc_libs.redis.jedis.search.SearchProtocol;
import me.yic.xc_libs.redis.jedis.params.IParams;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.search.FieldName;

public class TextField extends SchemaField
{
    private boolean sortable;
    private boolean sortableUNF;
    private boolean noStem;
    private boolean noIndex;
    private String phoneticMatcher;
    private Double weight;
    private boolean withSuffixTrie;
    
    public TextField(final String fieldName) {
        super(fieldName);
    }
    
    public TextField(final FieldName fieldName) {
        super(fieldName);
    }
    
    public static TextField of(final String fieldName) {
        return new TextField(fieldName);
    }
    
    public static TextField of(final FieldName fieldName) {
        return new TextField(fieldName);
    }
    
    @Override
    public TextField as(final String attribute) {
        super.as(attribute);
        return this;
    }
    
    public TextField sortable() {
        this.sortable = true;
        return this;
    }
    
    public TextField sortableUNF() {
        this.sortableUNF = true;
        return this;
    }
    
    public TextField sortableUnNormalizedForm() {
        return this.sortableUNF();
    }
    
    public TextField noStem() {
        this.noStem = true;
        return this;
    }
    
    public TextField noIndex() {
        this.noIndex = true;
        return this;
    }
    
    public TextField phonetic(final String matcher) {
        this.phoneticMatcher = matcher;
        return this;
    }
    
    public TextField weight(final double weight) {
        this.weight = weight;
        return this;
    }
    
    public TextField withSuffixTrie() {
        this.withSuffixTrie = true;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        args.addParams(this.fieldName);
        args.add(SearchProtocol.SearchKeyword.TEXT);
        if (this.sortableUNF) {
            args.add(SearchProtocol.SearchKeyword.SORTABLE).add(SearchProtocol.SearchKeyword.UNF);
        }
        else if (this.sortable) {
            args.add(SearchProtocol.SearchKeyword.SORTABLE);
        }
        if (this.noStem) {
            args.add(SearchProtocol.SearchKeyword.NOSTEM);
        }
        if (this.noIndex) {
            args.add(SearchProtocol.SearchKeyword.NOINDEX);
        }
        if (this.phoneticMatcher != null) {
            args.add(SearchProtocol.SearchKeyword.PHONETIC).add(this.phoneticMatcher);
        }
        if (this.weight != null) {
            args.add(SearchProtocol.SearchKeyword.WEIGHT).add(this.weight);
        }
        if (this.withSuffixTrie) {
            args.add(SearchProtocol.SearchKeyword.WITHSUFFIXTRIE);
        }
    }
}
