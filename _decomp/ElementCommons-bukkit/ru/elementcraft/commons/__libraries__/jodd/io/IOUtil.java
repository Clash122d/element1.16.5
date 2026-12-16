// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.io;

import java.io.OutputStreamWriter;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.BufferedReader;
import java.io.BufferedInputStream;
import java.io.CharArrayWriter;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.Writer;
import java.io.Reader;
import java.io.IOException;
import java.io.Flushable;
import java.io.Closeable;

public class IOUtil
{
    public static int ioBufferSize;
    private static final int ZERO = 0;
    private static final int NEGATIVE_ONE = -1;
    private static final int ALL = -1;
    
    public static void close(final Closeable closeable) {
        if (closeable != null) {
            if (closeable instanceof Flushable) {
                try {
                    ((Flushable)closeable).flush();
                }
                catch (final IOException ex) {}
            }
            try {
                closeable.close();
            }
            catch (final IOException ex2) {}
        }
    }
    
    public static int copy(final Reader input, final Writer output) throws IOException {
        final int numToRead = bufferSize();
        final char[] buffer = new char[numToRead];
        int totalRead = 0;
        int read;
        while ((read = input.read(buffer, 0, numToRead)) >= 0) {
            output.write(buffer, 0, read);
            totalRead += read;
        }
        output.flush();
        return totalRead;
    }
    
    public static int copy(final InputStream input, final OutputStream output) throws IOException {
        final int numToRead = bufferSize();
        final byte[] buffer = new byte[numToRead];
        int totalRead = 0;
        int read;
        while ((read = input.read(buffer, 0, numToRead)) >= 0) {
            output.write(buffer, 0, read);
            totalRead += read;
        }
        output.flush();
        return totalRead;
    }
    
    public static int copy(final Reader input, final Writer output, final int count) throws IOException {
        if (count == -1) {
            return copy(input, output);
        }
        int numToRead = count;
        final char[] buffer = new char[numToRead];
        int totalRead;
        int read;
        for (totalRead = 0; numToRead > 0; numToRead -= read, totalRead += read) {
            read = input.read(buffer, 0, bufferSize(numToRead));
            if (read == -1) {
                break;
            }
            output.write(buffer, 0, read);
        }
        output.flush();
        return totalRead;
    }
    
    public static int copy(final InputStream input, final OutputStream output, final int count) throws IOException {
        if (count == -1) {
            return copy(input, output);
        }
        int numToRead = count;
        final byte[] buffer = new byte[numToRead];
        int totalRead;
        int read;
        for (totalRead = 0; numToRead > 0; numToRead -= read, totalRead += read) {
            read = input.read(buffer, 0, bufferSize(numToRead));
            if (read == -1) {
                break;
            }
            output.write(buffer, 0, read);
        }
        output.flush();
        return totalRead;
    }
    
    public static byte[] readAvailableBytes(final InputStream input) throws IOException {
        int numToRead;
        byte[] buffer;
        int totalRead;
        int read;
        for (numToRead = input.available(), buffer = new byte[numToRead], totalRead = 0; totalRead < numToRead && (read = input.read(buffer, totalRead, numToRead - totalRead)) >= 0; totalRead += read) {}
        if (totalRead < numToRead) {
            throw new IOException("Failed to completely read InputStream");
        }
        return buffer;
    }
    
    public static <T extends OutputStream> T copy(final Reader input, final T output) throws IOException {
        return copy(input, output, encoding());
    }
    
    public static <T extends OutputStream> T copy(final Reader input, final T output, final int count) throws IOException {
        return copy(input, output, encoding(), count);
    }
    
    public static <T extends OutputStream> T copy(final Reader input, final T output, final Charset encoding) throws IOException {
        return copy(input, output, encoding, -1);
    }
    
    public static <T extends OutputStream> T copy(final Reader input, final T output, final Charset encoding, final int count) throws IOException {
        try (final Writer out = outputStreamWriterOf(output, encoding)) {
            copy(input, out, count);
            return output;
        }
    }
    
    public static ByteArrayOutputStream copyToOutputStream(final InputStream input) throws IOException {
        return copyToOutputStream(input, -1);
    }
    
    public static ByteArrayOutputStream copyToOutputStream(final InputStream input, final int count) throws IOException {
        try (final ByteArrayOutputStream output = createFastByteArrayOutputStream()) {
            copy(input, (OutputStream)output, count);
            return output;
        }
    }
    
    public static ByteArrayOutputStream copyToOutputStream(final Reader input) throws IOException {
        return copyToOutputStream(input, encoding());
    }
    
    public static ByteArrayOutputStream copyToOutputStream(final Reader input, final Charset encoding) throws IOException {
        return copyToOutputStream(input, encoding, -1);
    }
    
    public static ByteArrayOutputStream copyToOutputStream(final Reader input, final int count) throws IOException {
        return copyToOutputStream(input, encoding(), count);
    }
    
    public static ByteArrayOutputStream copyToOutputStream(final Reader input, final Charset encoding, final int count) throws IOException {
        try (final ByteArrayOutputStream output = createFastByteArrayOutputStream()) {
            copy(input, output, encoding, count);
            return output;
        }
    }
    
    public static <T extends Writer> T copy(final InputStream input, final T output) throws IOException {
        return copy(input, output, encoding());
    }
    
    public static <T extends Writer> T copy(final InputStream input, final T output, final int count) throws IOException {
        return copy(input, output, encoding(), count);
    }
    
    public static <T extends Writer> T copy(final InputStream input, final T output, final Charset encoding) throws IOException {
        return copy(input, output, encoding, -1);
    }
    
    public static <T extends Writer> T copy(final InputStream input, final T output, final Charset encoding, final int count) throws IOException {
        copy((Reader)inputStreamReadeOf(input, encoding), (Writer)output, count);
        return output;
    }
    
    public static CharArrayWriter copy(final InputStream input) throws IOException {
        return copy(input, encoding());
    }
    
    public static CharArrayWriter copy(final InputStream input, final int count) throws IOException {
        return copy(input, encoding(), count);
    }
    
    public static CharArrayWriter copy(final InputStream input, final Charset encoding) throws IOException {
        return copy(input, encoding, -1);
    }
    
    public static CharArrayWriter copy(final InputStream input, final Charset encoding, final int count) throws IOException {
        try (final CharArrayWriter output = createFastCharArrayWriter()) {
            copy(input, output, encoding, count);
            return output;
        }
    }
    
    public static CharArrayWriter copy(final Reader input) throws IOException {
        return copy(input, -1);
    }
    
    public static CharArrayWriter copy(final Reader input, final int count) throws IOException {
        try (final CharArrayWriter output = createFastCharArrayWriter()) {
            copy(input, (Writer)output, count);
            return output;
        }
    }
    
    public static byte[] readBytes(final InputStream input) throws IOException {
        return readBytes(input, -1);
    }
    
    public static byte[] readBytes(final InputStream input, final int count) throws IOException {
        return copyToOutputStream(input, count).toByteArray();
    }
    
    public static byte[] readBytes(final Reader input) throws IOException {
        return readBytes(input, encoding());
    }
    
    public static byte[] readBytes(final Reader input, final int count) throws IOException {
        return readBytes(input, encoding(), count);
    }
    
    public static byte[] readBytes(final Reader input, final Charset encoding) throws IOException {
        return readBytes(input, encoding, -1);
    }
    
    public static byte[] readBytes(final Reader input, final Charset encoding, final int count) throws IOException {
        return copyToOutputStream(input, encoding, count).toByteArray();
    }
    
    public static char[] readChars(final Reader input) throws IOException {
        return readChars(input, -1);
    }
    
    public static char[] readChars(final Reader input, final int count) throws IOException {
        return copy(input, count).toCharArray();
    }
    
    public static char[] readChars(final InputStream input) throws IOException {
        return readChars(input, -1);
    }
    
    public static char[] readChars(final InputStream input, final Charset encoding) throws IOException {
        return readChars(input, encoding, -1);
    }
    
    public static char[] readChars(final InputStream input, final int count) throws IOException {
        return readChars(input, encoding(), count);
    }
    
    public static char[] readChars(final InputStream input, final Charset encoding, final int count) throws IOException {
        return copy(input, encoding, count).toCharArray();
    }
    
    public static boolean compare(InputStream input1, InputStream input2) throws IOException {
        if (!(input1 instanceof BufferedInputStream)) {
            input1 = new BufferedInputStream(input1);
        }
        if (!(input2 instanceof BufferedInputStream)) {
            input2 = new BufferedInputStream(input2);
        }
        for (int ch = input1.read(); ch != -1; ch = input1.read()) {
            final int ch2 = input2.read();
            if (ch != ch2) {
                return false;
            }
        }
        final int ch2 = input2.read();
        return ch2 == -1;
    }
    
    public static boolean compare(Reader input1, Reader input2) throws IOException {
        if (!(input1 instanceof BufferedReader)) {
            input1 = new BufferedReader(input1);
        }
        if (!(input2 instanceof BufferedReader)) {
            input2 = new BufferedReader(input2);
        }
        for (int ch = input1.read(); ch != -1; ch = input1.read()) {
            final int ch2 = input2.read();
            if (ch != ch2) {
                return false;
            }
        }
        final int ch2 = input2.read();
        return ch2 == -1;
    }
    
    private static int bufferSize() {
        return IOUtil.ioBufferSize;
    }
    
    private static int bufferSize(final int count) {
        final int ioBufferSize = IOUtil.ioBufferSize;
        return Math.min(count, ioBufferSize);
    }
    
    private static Charset encoding() {
        return StandardCharsets.UTF_8;
    }
    
    private static CharArrayWriter createFastCharArrayWriter() {
        return new CharArrayWriter(bufferSize());
    }
    
    private static ByteArrayOutputStream createFastByteArrayOutputStream() {
        return new ByteArrayOutputStream(bufferSize());
    }
    
    public static InputStreamReader inputStreamReadeOf(final InputStream input) {
        return inputStreamReadeOf(input, encoding());
    }
    
    public static InputStreamReader inputStreamReadeOf(final InputStream input, final Charset encoding) {
        return new InputStreamReader(input, encoding);
    }
    
    public static OutputStreamWriter outputStreamWriterOf(final OutputStream output) {
        return outputStreamWriterOf(output, encoding());
    }
    
    public static OutputStreamWriter outputStreamWriterOf(final OutputStream output, final Charset encoding) {
        return new OutputStreamWriter(output, encoding);
    }
    
    static {
        IOUtil.ioBufferSize = 16384;
    }
}
