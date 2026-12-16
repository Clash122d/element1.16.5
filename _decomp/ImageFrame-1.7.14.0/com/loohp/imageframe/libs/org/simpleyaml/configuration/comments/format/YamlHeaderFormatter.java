// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format;

import java.util.Objects;
import com.loohp.imageframe.libs.org.simpleyaml.utils.StringUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.KeyTree;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.CommentType;
import com.loohp.imageframe.libs.org.simpleyaml.utils.Validate;

public class YamlHeaderFormatter implements CommentFormatter
{
    protected YamlCommentFormatterConfiguration configuration;
    
    protected YamlHeaderFormatter(final YamlCommentFormatterConfiguration configuration) {
        Validate.notNull(configuration);
        this.configuration = configuration;
    }
    
    public YamlHeaderFormatter(final String commentPrefix, final boolean strip) {
        this(new YamlCommentFormatterConfiguration().prefix(commentPrefix).stripPrefix(strip).suffix("\n\n"));
    }
    
    public YamlHeaderFormatter() {
        this("# ", false);
    }
    
    @Override
    public String parse(final String raw, final CommentType type, final KeyTree.Node node) throws IOException {
        if (raw == null) {
            return null;
        }
        return this.parse(new StringReader(raw), type, node);
    }
    
    @Override
    public String parse(final Reader raw, final CommentType type, final KeyTree.Node node) throws IOException {
        if (raw == null) {
            return null;
        }
        try (final BufferedReader reader = (BufferedReader)((raw instanceof BufferedReader) ? raw : new BufferedReader(raw))) {
            final StringBuilder headerBuilder = new StringBuilder();
            boolean headerFound = false;
            String line;
            while ((line = reader.readLine()) != null) {
                final String trim = line.trim();
                if (trim.isEmpty()) {
                    if (headerFound) {
                        break;
                    }
                    headerBuilder.append('\n');
                }
                else {
                    if (!trim.startsWith("#")) {
                        headerFound = false;
                        break;
                    }
                    if (this.stripPrefix()) {
                        line = StringUtils.stripPrefix(trim, this.commentPrefix(), "#");
                    }
                    if (headerFound) {
                        headerBuilder.append('\n');
                    }
                    else {
                        headerFound = true;
                    }
                    headerBuilder.append(line);
                }
            }
            if (headerFound) {
                return headerBuilder.toString();
            }
        }
        return null;
    }
    
    @Override
    public String dump(final String header, final CommentType type, final KeyTree.Node node) {
        if (header == null) {
            return null;
        }
        String prefixFirst = null;
        String prefixMultiline = null;
        String suffixLast = null;
        String suffixMultiline = null;
        if (!StringUtils.allLinesArePrefixed(header, "#")) {
            prefixMultiline = this.commentPrefix();
            prefixFirst = this.configuration.prefixFirst(prefixMultiline);
            suffixMultiline = this.configuration.suffixMultiline();
            if (!prefixFirst.equals(prefixMultiline)) {
                final String prefixFirstSuffix = '\n' + prefixMultiline;
                if (!prefixFirst.endsWith(prefixFirstSuffix)) {
                    prefixFirst += prefixFirstSuffix;
                }
            }
        }
        if (!header.endsWith(this.configuration.suffixLast())) {
            suffixLast = this.configuration.suffixLast();
        }
        if (suffixLast != null && suffixMultiline != null && !suffixMultiline.isEmpty()) {
            final String suffixLastPrefix = suffixMultiline + '\n';
            if (!suffixLast.startsWith(suffixLastPrefix)) {
                suffixLast = suffixLastPrefix + suffixLast;
            }
        }
        return CommentFormatter.format(prefixFirst, prefixMultiline, header, suffixMultiline, suffixLast);
    }
    
    public boolean stripPrefix() {
        return this.configuration.stripPrefix();
    }
    
    public YamlHeaderFormatter stripPrefix(final boolean stripPrefix) {
        this.configuration.stripPrefix(stripPrefix);
        return this;
    }
    
    public String commentPrefix() {
        return this.configuration.prefixMultiline("# ");
    }
    
    public YamlHeaderFormatter commentPrefix(final String commentPrefix) {
        String prefixFirst = this.configuration.prefixFirst("# ");
        if (prefixFirst.equals("# ")) {
            prefixFirst = commentPrefix;
        }
        this.configuration.prefix(prefixFirst, commentPrefix);
        return this;
    }
    
    public YamlHeaderFormatter prefixFirst(final String commentPrefixFirst) {
        this.configuration.prefix(commentPrefixFirst, this.commentPrefix());
        return this;
    }
    
    public YamlHeaderFormatter commentSuffix(final String suffixMultiline) {
        this.configuration.suffix(this.configuration.suffixLast("\n\n"), suffixMultiline);
        return this;
    }
    
    public YamlHeaderFormatter suffixLast(String suffixLast) {
        if (suffixLast == null) {
            suffixLast = "\n\n";
        }
        else if (!suffixLast.endsWith("\n\n")) {
            suffixLast += "\n\n";
        }
        this.configuration.suffix(suffixLast);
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
        final YamlHeaderFormatter that = (YamlHeaderFormatter)o;
        return Objects.equals(this.configuration, that.configuration);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.configuration);
    }
}
