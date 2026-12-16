// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format;

import java.util.Objects;
import com.loohp.imageframe.libs.org.simpleyaml.utils.StringUtils;
import com.loohp.imageframe.libs.org.simpleyaml.utils.Validate;

public class YamlCommentFormatterConfiguration extends CommentFormatterConfiguration
{
    public static final String COMMENT_INDICATOR = "#";
    public static final String DEFAULT_COMMENT_PREFIX = "# ";
    private boolean stripPrefix;
    private boolean trim;
    
    public YamlCommentFormatterConfiguration() {
        this("# ");
    }
    
    public YamlCommentFormatterConfiguration(final String prefix) {
        this.stripPrefix = false;
        this.trim = true;
        this.prefix(prefix);
    }
    
    public YamlCommentFormatterConfiguration(final String prefix, final String prefixMultiline) {
        this.stripPrefix = false;
        this.trim = true;
        this.prefix(prefix, prefixMultiline);
    }
    
    @Override
    public YamlCommentFormatterConfiguration prefix(final String prefix) {
        this.checkCommentPrefix(prefix);
        super.prefix(prefix, prefix);
        return this;
    }
    
    @Override
    public YamlCommentFormatterConfiguration prefix(final String prefixFirst, final String prefixMultiline) {
        this.checkCommentPrefix(prefixFirst);
        this.checkCommentPrefixMultiline(prefixMultiline);
        super.prefix(prefixFirst, prefixMultiline);
        return this;
    }
    
    @Override
    public YamlCommentFormatterConfiguration suffix(final String suffixLast) {
        this.checkCommentSuffix(suffixLast);
        super.suffix(suffixLast);
        return this;
    }
    
    @Override
    public YamlCommentFormatterConfiguration suffix(final String suffixLast, final String suffixMultiline) {
        this.checkCommentSuffix(suffixLast);
        this.checkCommentSuffixMultiline(suffixMultiline);
        super.suffix(suffixLast, suffixMultiline);
        return this;
    }
    
    public YamlCommentFormatterConfiguration stripPrefix(final boolean stripPrefix) {
        this.stripPrefix = stripPrefix;
        return this;
    }
    
    public boolean stripPrefix() {
        return this.stripPrefix;
    }
    
    public YamlCommentFormatterConfiguration trim(final boolean trim) {
        this.trim = trim;
        return this;
    }
    
    public boolean trim() {
        return this.trim;
    }
    
    protected void checkCommentPrefix(final String commentPrefix) {
        Validate.notNull(commentPrefix, "Comment prefix cannot be null");
        final String[] prefixLines = StringUtils.lines(commentPrefix, false);
        for (int lastLineIndex = prefixLines.length - 1, i = 0; i <= lastLineIndex; ++i) {
            final String line = prefixLines[i].trim();
            if (i == lastLineIndex && !line.startsWith("#")) {
                throw new IllegalArgumentException("Last prefix line must be optional space followed by a #");
            }
            if (!line.isEmpty() && !line.startsWith("#")) {
                throw new IllegalArgumentException("All comment prefix lines must be blank or optional space followed by a #");
            }
        }
    }
    
    protected void checkCommentPrefixMultiline(final String commentPrefix) {
        this.checkCommentPrefix(commentPrefix);
    }
    
    protected void checkCommentSuffix(final String commentSuffix) {
        Validate.notNull(commentSuffix, "Comment suffix cannot be null");
        Validate.isTrue(StringUtils.allLinesArePrefixedOrBlank(StringUtils.afterNewLine(commentSuffix), "#"), "All comment suffix lines must be blank or optional space followed by a #");
    }
    
    protected void checkCommentSuffixMultiline(final String commentSuffix) {
        this.checkCommentSuffix(commentSuffix);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final YamlCommentFormatterConfiguration that = (YamlCommentFormatterConfiguration)o;
        return this.stripPrefix == that.stripPrefix && this.trim == that.trim;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.stripPrefix, this.trim);
    }
    
    @Override
    public String toString() {
        return "{stripPrefix=" + this.stripPrefix + ", trim=" + this.trim + ", " + super.toString() + '}';
    }
}
