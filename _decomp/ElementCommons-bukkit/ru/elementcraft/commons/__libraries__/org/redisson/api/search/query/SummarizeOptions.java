// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.query;

import java.util.List;

public final class SummarizeOptions
{
    private List<String> fields;
    private Integer fragsNum;
    private Integer fragSize;
    private String separator;
    
    private SummarizeOptions() {
    }
    
    public static SummarizeOptions defaults() {
        return new SummarizeOptions();
    }
    
    public SummarizeOptions fields(final List<String> fields) {
        this.fields = fields;
        return this;
    }
    
    public SummarizeOptions fragsNum(final Integer fragsNum) {
        this.fragsNum = fragsNum;
        return this;
    }
    
    public SummarizeOptions fragSize(final Integer fragSize) {
        this.fragSize = fragSize;
        return this;
    }
    
    public SummarizeOptions separator(final String separator) {
        this.separator = separator;
        return this;
    }
    
    public List<String> getFields() {
        return this.fields;
    }
    
    public Integer getFragsNum() {
        return this.fragsNum;
    }
    
    public Integer getFragSize() {
        return this.fragSize;
    }
    
    public String getSeparator() {
        return this.separator;
    }
}
