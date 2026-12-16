// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format;

import java.util.Objects;
import java.io.IOException;
import java.io.BufferedReader;
import com.loohp.imageframe.libs.org.simpleyaml.utils.StringUtils;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.KeyTree;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.CommentType;
import java.io.Reader;
import com.loohp.imageframe.libs.org.simpleyaml.utils.Validate;

public class YamlCommentFormatter implements CommentFormatter
{
    protected final YamlCommentFormatterConfiguration blockFormatter;
    protected final YamlSideCommentFormatterConfiguration sideFormatter;
    
    public YamlCommentFormatter(final YamlCommentFormatterConfiguration blockFormatter, final YamlSideCommentFormatterConfiguration sideFormatter) {
        Validate.notNull(blockFormatter, "blockFormatter configuration cannot be null!");
        Validate.notNull(blockFormatter, "sideFormatter configuration cannot be null!");
        this.blockFormatter = blockFormatter;
        this.sideFormatter = sideFormatter;
    }
    
    public YamlCommentFormatter(final YamlCommentFormatterConfiguration blockFormatter) {
        this(blockFormatter, new YamlSideCommentFormatterConfiguration());
        this.stripPrefix(true);
    }
    
    public YamlCommentFormatter() {
        this(new YamlCommentFormatterConfiguration());
    }
    
    @Override
    public String parse(final Reader raw, final CommentType type, final KeyTree.Node node) throws IOException {
        if (raw == null) {
            return null;
        }
        final YamlCommentFormatterConfiguration formatterConfiguration = this.formatterConfiguration(type);
        final String prefixFirst = StringUtils.stripIndentation(formatterConfiguration.prefixFirst());
        final String prefixMultiline = StringUtils.stripIndentation(formatterConfiguration.prefixMultiline());
        try (final BufferedReader reader = (BufferedReader)((raw instanceof BufferedReader) ? raw : new BufferedReader(raw))) {
            final StringBuilder commentBuilder = new StringBuilder();
            final boolean strip = formatterConfiguration.stripPrefix();
            final String firstLine = reader.readLine();
            if (firstLine != null) {
                commentBuilder.append(this.parseCommentLine(firstLine, prefixFirst, strip));
            }
            String line;
            while ((line = reader.readLine()) != null) {
                commentBuilder.append('\n').append(this.parseCommentLine(line, prefixMultiline, strip));
            }
            final String comment = commentBuilder.toString();
            return formatterConfiguration.trim() ? comment.trim() : comment;
        }
    }
    
    protected String parseCommentLine(final String line, final String prefix, final boolean strip) {
        String commentLine = StringUtils.stripIndentation(line);
        if (strip) {
            commentLine = StringUtils.stripPrefix(commentLine, prefix, "#");
        }
        return commentLine;
    }
    
    @Override
    public String dump(final String comment, final CommentType type, final KeyTree.Node node) {
        final YamlCommentFormatterConfiguration formatterConfiguration = this.formatterConfiguration(type);
        String prefix = null;
        String prefixMultiline = null;
        if (comment != null) {
            if (StringUtils.allLinesArePrefixedOrBlank(comment, "#")) {
                if (type == CommentType.SIDE && !comment.startsWith(" ")) {
                    prefix = " ";
                    prefixMultiline = "";
                }
            }
            else {
                prefix = formatterConfiguration.prefixFirst();
                prefixMultiline = formatterConfiguration.prefixMultiline();
            }
        }
        return CommentFormatter.format(node.getIndentation(), prefix, prefixMultiline, comment, type, formatterConfiguration.suffixMultiline(), formatterConfiguration.suffixLast());
    }
    
    public final YamlCommentFormatterConfiguration blockFormatter() {
        return this.blockFormatter;
    }
    
    public final YamlSideCommentFormatterConfiguration sideFormatter() {
        return this.sideFormatter;
    }
    
    public final YamlCommentFormatterConfiguration formatterConfiguration(final CommentType type) {
        return (type == CommentType.BLOCK) ? this.blockFormatter : this.sideFormatter;
    }
    
    public YamlCommentFormatter stripPrefix(final boolean strip) {
        this.blockFormatter.stripPrefix(strip);
        this.sideFormatter.stripPrefix(strip);
        return this;
    }
    
    public YamlCommentFormatter trim(final boolean trim) {
        this.blockFormatter.trim(trim);
        this.sideFormatter.trim(trim);
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final YamlCommentFormatter that = (YamlCommentFormatter)o;
        return Objects.equals(this.blockFormatter, that.blockFormatter) && Objects.equals(this.sideFormatter, that.sideFormatter);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.blockFormatter, this.sideFormatter);
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "{\nblockFormatter=" + this.blockFormatter + ",\nsideFormatter=" + this.sideFormatter + "\n}";
    }
}
