// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format;

import com.loohp.imageframe.libs.org.simpleyaml.utils.StringUtils;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.KeyTree;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.CommentType;

public class BlankLineYamlCommentFormatter extends YamlCommentFormatter
{
    public BlankLineYamlCommentFormatter() {
        this(new YamlCommentFormatterConfiguration());
    }
    
    public BlankLineYamlCommentFormatter(final YamlCommentFormatterConfiguration blockFormatter) {
        this(blockFormatter, new YamlSideCommentFormatterConfiguration());
    }
    
    public BlankLineYamlCommentFormatter(final YamlCommentFormatterConfiguration blockFormatter, final YamlSideCommentFormatterConfiguration sideFormatter) {
        super(blockFormatter, sideFormatter);
        this.stripPrefix(true).trim(false);
        blockFormatter.prefix('\n' + blockFormatter.prefixFirst(), blockFormatter.prefixMultiline());
    }
    
    @Override
    public String dump(final String comment, final CommentType type, final KeyTree.Node node) {
        if (type == CommentType.SIDE) {
            final String defaultPrefixFirst = this.sideFormatter.prefixFirst();
            final String blankLineSideFirstPrefix = '\n' + StringUtils.stripIndentation(defaultPrefixFirst);
            this.sideFormatter.prefix(blankLineSideFirstPrefix, this.sideFormatter.prefixMultiline());
            final String dump = super.dump(comment, type, node);
            this.sideFormatter.prefix(defaultPrefixFirst, this.sideFormatter.prefixMultiline());
            return dump;
        }
        return super.dump(comment, type, node);
    }
}
