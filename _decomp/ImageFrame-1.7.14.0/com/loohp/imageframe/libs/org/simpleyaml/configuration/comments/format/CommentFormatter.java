// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.format;

import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import com.loohp.imageframe.libs.org.simpleyaml.utils.StringUtils;
import java.io.StringReader;
import java.io.IOException;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.KeyTree;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.comments.CommentType;
import java.io.Reader;

public interface CommentFormatter
{
    String parse(final Reader p0, final CommentType p1, final KeyTree.Node p2) throws IOException;
    
    String dump(final String p0, final CommentType p1, final KeyTree.Node p2);
    
    default String parse(final String raw, final CommentType type, final KeyTree.Node node) throws IOException {
        return this.parse(new StringReader(raw), type, node);
    }
    
    default String parse(final Reader raw, final CommentType type) throws IOException {
        return this.parse(raw, type, null);
    }
    
    default String parse(final String raw, final CommentType type) throws IOException {
        return this.parse(raw, type, null);
    }
    
    default String parse(final Reader raw) throws IOException {
        return this.parse(raw, CommentType.BLOCK);
    }
    
    default String parse(final String raw) throws IOException {
        return this.parse(raw, CommentType.BLOCK);
    }
    
    default String dump(final String comment, final CommentType type) {
        return this.dump(comment, type, null);
    }
    
    default String dump(final String comment) {
        return this.dump(comment, CommentType.BLOCK);
    }
    
    default String format(final int indent, String prefixFirst, String prefixMultiline, final String comment, final CommentType type, final String suffixMultiline, String suffixLast) {
        if (comment == null) {
            return "";
        }
        final Stream<String> stream = Arrays.stream(StringUtils.lines(comment, comment.trim().isEmpty()));
        final String indentation = StringUtils.indentation(indent);
        final String indentLine = "\n" + indentation;
        String delimiter;
        if (suffixMultiline == null) {
            delimiter = indentLine;
        }
        else {
            delimiter = String.join(indentLine, (CharSequence[])StringUtils.lines(suffixMultiline, false)) + indentLine;
        }
        if (prefixFirst == null) {
            prefixFirst = "";
        }
        else {
            prefixFirst = String.join(indentLine, (CharSequence[])StringUtils.lines(prefixFirst, false));
        }
        if (prefixMultiline == null) {
            prefixMultiline = prefixFirst;
        }
        else {
            prefixMultiline = String.join(indentLine, (CharSequence[])StringUtils.lines(prefixMultiline, false));
        }
        if (type == CommentType.BLOCK) {
            prefixFirst = indentation + prefixFirst;
        }
        delimiter += prefixMultiline;
        if (suffixLast == null) {
            suffixLast = "";
        }
        else {
            suffixLast = String.join(indentLine, (CharSequence[])StringUtils.lines(suffixLast, false));
        }
        return stream.collect(Collectors.joining(delimiter, prefixFirst, suffixLast));
    }
    
    default String format(final String prefixFirst, final String prefixMultiline, final String comment, final String suffixMultiline, final String suffixLast) {
        return format(0, prefixFirst, prefixMultiline, comment, CommentType.BLOCK, suffixMultiline, suffixLast);
    }
    
    default String format(final int indent, final String comment, final CommentType type, final CommentFormatterConfiguration configuration) {
        return format(indent, configuration.prefixFirst(), configuration.prefixMultiline(), comment, type, configuration.suffixMultiline(), configuration.suffixLast());
    }
}
