// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format;

import com.loohp.imageframe.libs.org.simpleyaml.utils.StringUtils;
import java.util.Objects;

public class CommentFormatterConfiguration
{
    private String prefixFirst;
    private String prefixMultiline;
    private String suffixMultiline;
    private String suffixLast;
    
    public CommentFormatterConfiguration prefix(final String prefix) {
        return this.prefix(prefix, prefix);
    }
    
    public CommentFormatterConfiguration prefix(final String prefixFirst, final String prefixMultiline) {
        this.prefixFirst = prefixFirst;
        this.prefixMultiline = prefixMultiline;
        return this;
    }
    
    public CommentFormatterConfiguration suffix(final String suffixLast) {
        this.suffixLast = suffixLast;
        return this;
    }
    
    public CommentFormatterConfiguration suffix(final String suffixLast, final String suffixMultiline) {
        this.suffixLast = suffixLast;
        this.suffixMultiline = suffixMultiline;
        return this;
    }
    
    public String prefixFirst(final String defaultPrefix) {
        return (this.prefixFirst != null) ? this.prefixFirst : defaultPrefix;
    }
    
    public String prefixFirst() {
        return this.prefixFirst("");
    }
    
    public String prefixMultiline(final String defaultPrefix) {
        return (this.prefixMultiline != null) ? this.prefixMultiline : this.prefixFirst(defaultPrefix);
    }
    
    public String prefixMultiline() {
        return this.prefixMultiline("");
    }
    
    public String suffixMultiline(final String defaultSuffix) {
        return (this.suffixMultiline != null) ? this.suffixMultiline : defaultSuffix;
    }
    
    public String suffixMultiline() {
        return this.suffixMultiline("");
    }
    
    public String suffixLast(final String defaultSuffix) {
        return (this.suffixLast != null) ? this.suffixLast : defaultSuffix;
    }
    
    public String suffixLast() {
        return this.suffixLast("");
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CommentFormatterConfiguration that = (CommentFormatterConfiguration)o;
        return Objects.equals(this.prefixFirst, that.prefixFirst) && Objects.equals(this.prefixMultiline, that.prefixMultiline) && Objects.equals(this.suffixMultiline, that.suffixMultiline) && Objects.equals(this.suffixLast, that.suffixLast);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.prefixFirst, this.prefixMultiline, this.suffixMultiline, this.suffixLast);
    }
    
    @Override
    public String toString() {
        return StringUtils.quoteNewLines("{prefixFirst='" + this.prefixFirst + '\'' + ", prefixMultiline='" + this.prefixMultiline + '\'' + ", suffixMultiline='" + this.suffixMultiline + '\'' + ", suffixLast='" + this.suffixLast + '\'' + '}');
    }
}
