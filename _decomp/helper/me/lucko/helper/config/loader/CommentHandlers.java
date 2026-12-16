// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.loader;

import com.google.common.collect.Collections2;
import java.util.ArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.nio.CharBuffer;
import java.util.Collection;
import java.io.IOException;
import java.util.Optional;
import java.io.BufferedReader;

public enum CommentHandlers implements CommentHandler
{
    HASH((CommentHandler)new AbstractPrefixHandler("#")), 
    DOUBLE_SLASH((CommentHandler)new AbstractPrefixHandler("//")), 
    SLASH_BLOCK((CommentHandler)new AbstractDelineatedHandler("/*", "*/", "*")), 
    XML_STYLE((CommentHandler)new AbstractDelineatedHandler("<!--", "-->", "~"));
    
    private static final int READAHEAD_LEN = 4096;
    private final CommentHandler delegate;
    
    private CommentHandlers(final CommentHandler delegate) {
        this.delegate = delegate;
    }
    
    @Override
    public Optional<String> extractHeader(final BufferedReader reader) throws IOException {
        return this.delegate.extractHeader(reader);
    }
    
    @Override
    public Collection<String> toComment(final Collection<String> lines) {
        return this.delegate.toComment(lines);
    }
    
    public static String extractComment(final BufferedReader reader, final CommentHandler... allowedHeaderTypes) throws IOException {
        reader.mark(4096);
        for (final CommentHandler handler : allowedHeaderTypes) {
            final Optional<String> comment = handler.extractHeader(reader);
            if (comment.isPresent()) {
                return comment.get();
            }
            reader.reset();
        }
        return null;
    }
    
    static boolean beginsWithPrefix(final String commentPrefix, final BufferedReader reader) throws IOException {
        final CharBuffer buf = CharBuffer.allocate(commentPrefix.length());
        if (reader.read(buf) != buf.limit()) {
            return false;
        }
        buf.flip();
        return commentPrefix.contentEquals(buf);
    }
    
    private static final class AbstractDelineatedHandler implements CommentHandler
    {
        private final String startSequence;
        private final String endSequence;
        private final String lineIndentSequence;
        
        private AbstractDelineatedHandler(final String startSequence, final String endSequence, final String lineIndentSequence) {
            this.startSequence = startSequence;
            this.endSequence = endSequence;
            this.lineIndentSequence = lineIndentSequence;
        }
        
        @Override
        public Optional<String> extractHeader(final BufferedReader reader) throws IOException {
            if (!CommentHandlers.beginsWithPrefix(this.startSequence, reader)) {
                return Optional.empty();
            }
            final StringBuilder build = new StringBuilder();
            String line = reader.readLine();
            if (line == null) {
                return Optional.empty();
            }
            if (this.handleSingleLine(build, line)) {
                for (line = reader.readLine(); line != null; line = reader.readLine()) {
                    if (!this.handleSingleLine(build, line)) {
                        break;
                    }
                }
            }
            line = reader.readLine();
            if (line != null && !line.trim().isEmpty()) {
                return Optional.empty();
            }
            if (build.length() > 0) {
                return Optional.of(build.toString());
            }
            return Optional.empty();
        }
        
        private boolean handleSingleLine(final StringBuilder builder, String line) {
            boolean moreLines = true;
            if (line.trim().endsWith(this.endSequence)) {
                line = line.substring(0, line.lastIndexOf(this.endSequence));
                if (line.endsWith(" ")) {
                    line = line.substring(0, line.length() - 1);
                }
                moreLines = false;
                if (line.isEmpty()) {
                    return false;
                }
            }
            if (line.trim().startsWith(this.lineIndentSequence)) {
                line = line.substring(line.indexOf(this.lineIndentSequence) + 1);
            }
            if (line.startsWith(" ")) {
                line = line.substring(1);
            }
            if (builder.length() > 0) {
                builder.append("\n");
            }
            builder.append(line.replace("\r", "").replace("\n", "").replace("\r\n", ""));
            return moreLines;
        }
        
        @Override
        public Collection<String> toComment(final Collection<String> lines) {
            if (lines.size() == 1) {
                return lines.stream().map(i -> this.startSequence + " " + i + " " + this.endSequence).collect((Collector<? super Object, ?, Collection<String>>)Collectors.toList());
            }
            final Collection<String> ret = new ArrayList<String>();
            ret.add(this.startSequence);
            ret.addAll(lines.stream().map(i -> " " + this.lineIndentSequence + " " + i).collect((Collector<? super Object, ?, Collection<? extends String>>)Collectors.toList()));
            ret.add(" " + this.endSequence);
            return ret;
        }
    }
    
    private static final class AbstractPrefixHandler implements CommentHandler
    {
        private final String commentPrefix;
        
        AbstractPrefixHandler(final String commentPrefix) {
            this.commentPrefix = commentPrefix;
        }
        
        @Override
        public Optional<String> extractHeader(final BufferedReader reader) throws IOException {
            if (!CommentHandlers.beginsWithPrefix(this.commentPrefix, reader)) {
                return Optional.empty();
            }
            boolean firstLine = true;
            final StringBuilder build = new StringBuilder();
            String line = reader.readLine();
            while (line != null) {
                if (firstLine || line.trim().startsWith(this.commentPrefix)) {
                    line = (firstLine ? line : line.substring(line.indexOf(this.commentPrefix) + 1));
                    firstLine = false;
                    if (line.startsWith(" ")) {
                        line = line.substring(1);
                    }
                    if (build.length() > 0) {
                        build.append("\n");
                    }
                    build.append(line);
                    line = reader.readLine();
                }
                else {
                    if (line.trim().isEmpty()) {
                        break;
                    }
                    return Optional.empty();
                }
            }
            return (build.length() > 0) ? Optional.of(build.toString()) : Optional.empty();
        }
        
        @Override
        public Collection<String> toComment(final Collection<String> lines) {
            return Collections2.transform((Collection)lines, s -> {
                if (s.startsWith(" ")) {
                    return this.commentPrefix + s;
                }
                return this.commentPrefix + " " + s;
            });
        }
    }
}
