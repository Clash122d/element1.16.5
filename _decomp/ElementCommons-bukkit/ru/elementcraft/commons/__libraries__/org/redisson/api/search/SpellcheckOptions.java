// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SpellcheckOptions
{
    private Integer distance;
    private Integer dialect;
    private List<String> includedTerms;
    private List<String> excludedTerms;
    private String excludedDictionary;
    private String includedDictionary;
    
    private SpellcheckOptions() {
        this.includedTerms = Collections.emptyList();
        this.excludedTerms = Collections.emptyList();
    }
    
    public static SpellcheckOptions defaults() {
        return new SpellcheckOptions();
    }
    
    public SpellcheckOptions distance(final Integer distance) {
        this.distance = distance;
        return this;
    }
    
    public SpellcheckOptions dialect(final Integer dialect) {
        this.dialect = dialect;
        return this;
    }
    
    public SpellcheckOptions includedTerms(final String dictionary, final String... includedTerms) {
        this.includedDictionary = dictionary;
        this.includedTerms = Arrays.asList(includedTerms);
        return this;
    }
    
    public SpellcheckOptions excludedTerms(final String dictionary, final String... excludedTerms) {
        this.excludedDictionary = dictionary;
        this.excludedTerms = Arrays.asList(excludedTerms);
        return this;
    }
    
    public Integer getDistance() {
        return this.distance;
    }
    
    public Integer getDialect() {
        return this.dialect;
    }
    
    public List<String> getIncludedTerms() {
        return this.includedTerms;
    }
    
    public List<String> getExcludedTerms() {
        return this.excludedTerms;
    }
    
    public String getExcludedDictionary() {
        return this.excludedDictionary;
    }
    
    public String getIncludedDictionary() {
        return this.includedDictionary;
    }
}
