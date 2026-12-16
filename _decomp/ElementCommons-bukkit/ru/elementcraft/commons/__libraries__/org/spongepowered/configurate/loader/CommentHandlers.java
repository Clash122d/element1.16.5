// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.loader;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.Strings;
import java.nio.CharBuffer;
import java.util.Iterator;
import java.util.stream.Stream;
import java.io.IOException;
import java.io.BufferedReader;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.Immutable;

@Immutable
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
    public String extractHeader(final BufferedReader reader) throws IOException {
        return this.delegate.extractHeader(reader);
    }
    
    @Override
    public Stream<String> toComment(final Stream<String> lines) {
        return this.delegate.toComment(lines);
    }
    
    public static String extractComment(final BufferedReader reader, final Iterable<CommentHandler> allowedHeaderTypes) throws IOException {
        reader.mark(4096);
        for (final CommentHandler handler : allowedHeaderTypes) {
            final String comment = handler.extractHeader(reader);
            if (comment != null) {
                return comment;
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
    
    @Immutable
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
        public String extractHeader(final BufferedReader reader) throws IOException {
            if (!CommentHandlers.beginsWithPrefix(this.startSequence, reader)) {
                return null;
            }
            final StringBuilder build = new StringBuilder();
            String line = reader.readLine();
            if (line == null) {
                return null;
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
                return null;
            }
            if (build.length() > 0) {
                return build.toString();
            }
            return null;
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
            if (line.length() > 0 && line.charAt(0) == ' ') {
                line = line.substring(1);
            }
            if (builder.length() > 0) {
                builder.append("\n");
            }
            builder.append(line.replace("\r", "").replace("\n", "").replace("\r\n", ""));
            return moreLines;
        }
        
        @Override
        public Stream<String> toComment(final Stream<String> lines) {
            final Stream.Builder<String> build = Stream.builder();
            boolean first = true;
            final Iterator<String> it = lines.iterator();
            while (it.hasNext()) {
                final String next = it.next();
                if (first) {
                    if (!it.hasNext()) {
                        build.add(this.startSequence + " " + next + " " + this.endSequence);
                        return build.build();
                    }
                    build.add(this.startSequence);
                    first = false;
                }
                build.add(" " + this.lineIndentSequence + " " + next);
            }
            build.add(" " + this.endSequence);
            return build.build();
        }
    }
    
    @Immutable
    private static final class AbstractPrefixHandler implements CommentHandler
    {
        private final String commentPrefix;
        
        AbstractPrefixHandler(final String commentPrefix) {
            this.commentPrefix = commentPrefix;
        }
        
        @Override
        public String extractHeader(final BufferedReader reader) throws IOException {
            if (!CommentHandlers.beginsWithPrefix(this.commentPrefix, reader)) {
                return null;
            }
            boolean firstLine = true;
            final StringBuilder build = new StringBuilder();
            for (String line = reader.readLine(); line != null; line = reader.readLine()) {
                if (firstLine) {
                    if (line.length() > 0 && line.charAt(0) == ' ') {
                        line = line.substring(1);
                    }
                    build.append(line);
                    firstLine = false;
                }
                else if (line.trim().startsWith(this.commentPrefix)) {
                    line = line.substring(line.indexOf(this.commentPrefix) + 1);
                    if (line.length() > 0 && line.charAt(0) == ' ') {
                        line = line.substring(1);
                    }
                    if (build.length() > 0) {
                        build.append("\n");
                    }
                    build.append(line);
                }
                else {
                    if (Strings.isBlank(line)) {
                        break;
                    }
                    return null;
                }
            }
            return (build.length() > 0) ? build.toString() : null;
        }
        
        @Override
        public Stream<String> toComment(final Stream<String> lines) {
            return lines.map(s -> {
                if (s.length() > 0 && s.charAt(0) == ' ') {
                    return this.commentPrefix + s;
                }
                else {
                    return this.commentPrefix + " " + s;
                }
            });
        }
    }
}
