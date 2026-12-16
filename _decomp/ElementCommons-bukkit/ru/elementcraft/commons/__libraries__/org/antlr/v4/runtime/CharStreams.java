// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime;

import java.nio.charset.CoderResult;
import java.nio.charset.CharsetDecoder;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.io.Reader;
import java.nio.channels.Channels;
import java.io.InputStream;
import java.nio.file.Paths;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.CodingErrorAction;
import java.nio.file.OpenOption;
import java.nio.file.Files;
import java.nio.charset.Charset;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

public final class CharStreams
{
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    
    private CharStreams() {
    }
    
    public static CharStream fromPath(final Path path) throws IOException {
        return fromPath(path, StandardCharsets.UTF_8);
    }
    
    public static CharStream fromPath(final Path path, final Charset charset) throws IOException {
        final long size = Files.size(path);
        try (final ReadableByteChannel channel = Files.newByteChannel(path, new OpenOption[0])) {
            return fromChannel(channel, charset, 4096, CodingErrorAction.REPLACE, path.toString(), size);
        }
    }
    
    public static CharStream fromFileName(final String fileName) throws IOException {
        return fromPath(Paths.get(fileName, new String[0]), StandardCharsets.UTF_8);
    }
    
    public static CharStream fromFileName(final String fileName, final Charset charset) throws IOException {
        return fromPath(Paths.get(fileName, new String[0]), charset);
    }
    
    public static CharStream fromStream(final InputStream is) throws IOException {
        return fromStream(is, StandardCharsets.UTF_8);
    }
    
    public static CharStream fromStream(final InputStream is, final Charset charset) throws IOException {
        return fromStream(is, charset, -1L);
    }
    
    public static CharStream fromStream(final InputStream is, final Charset charset, final long inputSize) throws IOException {
        try (final ReadableByteChannel channel = Channels.newChannel(is)) {
            return fromChannel(channel, charset, 4096, CodingErrorAction.REPLACE, "<unknown>", inputSize);
        }
    }
    
    public static CharStream fromChannel(final ReadableByteChannel channel) throws IOException {
        return fromChannel(channel, StandardCharsets.UTF_8);
    }
    
    public static CharStream fromChannel(final ReadableByteChannel channel, final Charset charset) throws IOException {
        return fromChannel(channel, 4096, CodingErrorAction.REPLACE, "<unknown>");
    }
    
    public static CodePointCharStream fromReader(final Reader r) throws IOException {
        return fromReader(r, "<unknown>");
    }
    
    public static CodePointCharStream fromReader(final Reader r, final String sourceName) throws IOException {
        try {
            final CodePointBuffer.Builder codePointBufferBuilder = CodePointBuffer.builder(4096);
            final CharBuffer charBuffer = CharBuffer.allocate(4096);
            while (r.read(charBuffer) != -1) {
                charBuffer.flip();
                codePointBufferBuilder.append(charBuffer);
                charBuffer.compact();
            }
            return CodePointCharStream.fromBuffer(codePointBufferBuilder.build(), sourceName);
        }
        finally {
            r.close();
        }
    }
    
    public static CodePointCharStream fromString(final String s) {
        return fromString(s, "<unknown>");
    }
    
    public static CodePointCharStream fromString(final String s, final String sourceName) {
        final CodePointBuffer.Builder codePointBufferBuilder = CodePointBuffer.builder(s.length());
        final CharBuffer cb = CharBuffer.allocate(s.length());
        cb.put(s);
        cb.flip();
        codePointBufferBuilder.append(cb);
        return CodePointCharStream.fromBuffer(codePointBufferBuilder.build(), sourceName);
    }
    
    public static CodePointCharStream fromChannel(final ReadableByteChannel channel, final int bufferSize, final CodingErrorAction decodingErrorAction, final String sourceName) throws IOException {
        return fromChannel(channel, StandardCharsets.UTF_8, bufferSize, decodingErrorAction, sourceName, -1L);
    }
    
    public static CodePointCharStream fromChannel(final ReadableByteChannel channel, final Charset charset, final int bufferSize, final CodingErrorAction decodingErrorAction, final String sourceName, long inputSize) throws IOException {
        try {
            final ByteBuffer utf8BytesIn = ByteBuffer.allocate(bufferSize);
            final CharBuffer utf16CodeUnitsOut = CharBuffer.allocate(bufferSize);
            if (inputSize == -1L) {
                inputSize = bufferSize;
            }
            else if (inputSize > 2147483647L) {
                throw new IOException(String.format("inputSize %d larger than max %d", inputSize, Integer.MAX_VALUE));
            }
            final CodePointBuffer.Builder codePointBufferBuilder = CodePointBuffer.builder((int)inputSize);
            final CharsetDecoder decoder = charset.newDecoder().onMalformedInput(decodingErrorAction).onUnmappableCharacter(decodingErrorAction);
            boolean endOfInput = false;
            while (!endOfInput) {
                final int bytesRead = channel.read(utf8BytesIn);
                endOfInput = (bytesRead == -1);
                utf8BytesIn.flip();
                final CoderResult result = decoder.decode(utf8BytesIn, utf16CodeUnitsOut, endOfInput);
                if (result.isError() && decodingErrorAction.equals(CodingErrorAction.REPORT)) {
                    result.throwException();
                }
                utf16CodeUnitsOut.flip();
                codePointBufferBuilder.append(utf16CodeUnitsOut);
                utf8BytesIn.compact();
                utf16CodeUnitsOut.compact();
            }
            final CoderResult flushResult = decoder.flush(utf16CodeUnitsOut);
            if (flushResult.isError() && decodingErrorAction.equals(CodingErrorAction.REPORT)) {
                flushResult.throwException();
            }
            utf16CodeUnitsOut.flip();
            codePointBufferBuilder.append(utf16CodeUnitsOut);
            final CodePointBuffer codePointBuffer = codePointBufferBuilder.build();
            return CodePointCharStream.fromBuffer(codePointBuffer, sourceName);
        }
        finally {
            channel.close();
        }
    }
}
