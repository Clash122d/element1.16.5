// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format;

import com.loohp.imageframe.libs.org.simpleyaml.utils.Validate;

public class YamlSideCommentFormatterConfiguration extends YamlCommentFormatterConfiguration
{
    public static final String DEFAULT_SIDE_COMMENT_PREFIX = " # ";
    
    public YamlSideCommentFormatterConfiguration() {
        this(" # ");
    }
    
    public YamlSideCommentFormatterConfiguration(final String sidePrefix) {
        super(sidePrefix);
    }
    
    public YamlSideCommentFormatterConfiguration(final String sidePrefix, final String prefixMultiline) {
        super(sidePrefix, prefixMultiline);
    }
    
    @Override
    public YamlSideCommentFormatterConfiguration prefix(final String sidePrefix) {
        super.prefix(sidePrefix, "# ");
        return this;
    }
    
    @Override
    public YamlSideCommentFormatterConfiguration prefix(final String prefixFirst, final String prefixMultiline) {
        super.prefix(prefixFirst, prefixMultiline);
        return this;
    }
    
    @Override
    public YamlSideCommentFormatterConfiguration suffix(final String suffixLast) {
        super.suffix(suffixLast);
        return this;
    }
    
    @Override
    public YamlSideCommentFormatterConfiguration suffix(final String suffixLast, final String suffixMultiline) {
        super.suffix(suffixLast, suffixMultiline);
        return this;
    }
    
    @Override
    public YamlSideCommentFormatterConfiguration trim(final boolean trim) {
        super.trim(trim);
        return this;
    }
    
    @Override
    public YamlSideCommentFormatterConfiguration stripPrefix(final boolean stripPrefix) {
        super.stripPrefix(stripPrefix);
        return this;
    }
    
    @Override
    protected void checkCommentPrefix(final String sidePrefix) {
        Validate.isTrue(sidePrefix != null && !sidePrefix.isEmpty() && Character.isWhitespace(sidePrefix.charAt(0)), "Side comment prefix must start with space");
        super.checkCommentPrefix(sidePrefix);
    }
    
    @Override
    protected void checkCommentPrefixMultiline(final String commentPrefix) {
        super.checkCommentPrefix(commentPrefix);
    }
}
