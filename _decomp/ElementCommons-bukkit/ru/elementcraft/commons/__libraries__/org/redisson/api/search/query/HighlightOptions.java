// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.query;

import java.util.List;

public final class HighlightOptions
{
    private List<String> fields;
    private String openTag;
    private String closeTag;
    
    private HighlightOptions() {
    }
    
    public static HighlightOptions defaults() {
        return new HighlightOptions();
    }
    
    public HighlightOptions fields(final List<String> fields) {
        this.fields = fields;
        return this;
    }
    
    public HighlightOptions tags(final String open, final String close) {
        this.openTag = open;
        this.closeTag = close;
        return this;
    }
    
    public List<String> getFields() {
        return this.fields;
    }
    
    public String getOpenTag() {
        return this.openTag;
    }
    
    public String getCloseTag() {
        return this.closeTag;
    }
}
