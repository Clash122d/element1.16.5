// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format;

import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.KeyTree;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.CommentType;

public class PrettyYamlCommentFormatter extends YamlCommentFormatter
{
    public PrettyYamlCommentFormatter() {
        this(new YamlCommentFormatterConfiguration());
    }
    
    public PrettyYamlCommentFormatter(final YamlCommentFormatterConfiguration blockFormatter) {
        this(blockFormatter, new YamlSideCommentFormatterConfiguration());
    }
    
    public PrettyYamlCommentFormatter(final YamlCommentFormatterConfiguration blockFormatter, final YamlSideCommentFormatterConfiguration sideFormatter) {
        super(blockFormatter, sideFormatter);
        this.stripPrefix(true).trim(true);
    }
    
    @Override
    public String dump(final String comment, final CommentType type, final KeyTree.Node node) {
        if (type == CommentType.BLOCK && node != null && node.getIndentation() == 0 && !node.isFirstNode()) {
            final YamlCommentFormatterConfiguration blockCommentFormatterConfiguration = this.formatterConfiguration(CommentType.BLOCK);
            final String defaultPrefixFirst = blockCommentFormatterConfiguration.prefixFirst();
            final String defaultPrefixMultiline = blockCommentFormatterConfiguration.prefixMultiline();
            blockCommentFormatterConfiguration.prefix('\n' + defaultPrefixFirst, defaultPrefixMultiline);
            final String dump = super.dump(comment, type, node);
            blockCommentFormatterConfiguration.prefix(defaultPrefixFirst, defaultPrefixMultiline);
            return dump;
        }
        return super.dump(comment, type, node);
    }
}
