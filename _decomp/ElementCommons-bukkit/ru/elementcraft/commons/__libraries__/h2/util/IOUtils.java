// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.io.File;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.io.ByteArrayInputStream;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.StringWriter;
import java.io.ByteArrayOutputStream;
import java.io.Writer;
import java.io.OutputStream;
import java.io.Reader;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.io.EOFException;
import java.io.InputStream;

public class IOUtils
{
    private IOUtils() {
    }
    
    public static void closeSilently(final AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                trace("closeSilently", null, autoCloseable);
                autoCloseable.close();
            }
            catch (final Exception ex) {}
        }
    }
    
    public static void skipFully(final InputStream inputStream, long n) throws IOException {
        try {
            while (n > 0L) {
                final long skip = inputStream.skip(n);
                if (skip <= 0L) {
                    throw new EOFException();
                }
                n -= skip;
            }
        }
        catch (final Exception ex) {
            throw DataUtils.convertToIOException(ex);
        }
    }
    
    public static void skipFully(final Reader reader, long n) throws IOException {
        try {
            while (n > 0L) {
                final long skip = reader.skip(n);
                if (skip <= 0L) {
                    throw new EOFException();
                }
                n -= skip;
            }
        }
        catch (final Exception ex) {
            throw DataUtils.convertToIOException(ex);
        }
    }
    
    public static long copyAndClose(final InputStream inputStream, final OutputStream outputStream) throws IOException {
        try {
            final long copyAndCloseInput = copyAndCloseInput(inputStream, outputStream);
            outputStream.close();
            return copyAndCloseInput;
        }
        catch (final Exception ex) {
            throw DataUtils.convertToIOException(ex);
        }
        finally {
            closeSilently(outputStream);
        }
    }
    
    public static long copyAndCloseInput(final InputStream inputStream, final OutputStream outputStream) throws IOException {
        try {
            return copy(inputStream, outputStream);
        }
        catch (final Exception ex) {
            throw DataUtils.convertToIOException(ex);
        }
        finally {
            closeSilently(inputStream);
        }
    }
    
    public static long copy(final InputStream inputStream, final OutputStream outputStream) throws IOException {
        return copy(inputStream, outputStream, Long.MAX_VALUE);
    }
    
    public static long copy(final InputStream inputStream, final OutputStream outputStream, long n) throws IOException {
        try {
            long n2 = 0L;
            int len = (int)Math.min(n, 4096L);
            final byte[] array = new byte[len];
            while (n > 0L) {
                final int read = inputStream.read(array, 0, len);
                if (read < 0) {
                    break;
                }
                if (outputStream != null) {
                    outputStream.write(array, 0, read);
                }
                n2 += read;
                n -= read;
                len = (int)Math.min(n, 4096L);
            }
            return n2;
        }
        catch (final Exception ex) {
            throw DataUtils.convertToIOException(ex);
        }
    }
    
    public static long copyAndCloseInput(final Reader reader, final Writer writer, long n) throws IOException {
        try {
            long n2 = 0L;
            int n3 = (int)Math.min(n, 4096L);
            final char[] array = new char[n3];
            while (n > 0L) {
                final int read = reader.read(array, 0, n3);
                if (read < 0) {
                    break;
                }
                if (writer != null) {
                    writer.write(array, 0, read);
                }
                n2 += read;
                n -= read;
                n3 = (int)Math.min(n, 4096L);
            }
            return n2;
        }
        catch (final Exception ex) {
            throw DataUtils.convertToIOException(ex);
        }
        finally {
            reader.close();
        }
    }
    
    public static byte[] readBytesAndClose(final InputStream inputStream, int b) throws IOException {
        try {
            if (b <= 0) {
                b = Integer.MAX_VALUE;
            }
            final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(4096, b));
            copy(inputStream, byteArrayOutputStream, b);
            return byteArrayOutputStream.toByteArray();
        }
        catch (final Exception ex) {
            throw DataUtils.convertToIOException(ex);
        }
        finally {
            inputStream.close();
        }
    }
    
    public static String readStringAndClose(final Reader reader, int b) throws IOException {
        try {
            if (b <= 0) {
                b = Integer.MAX_VALUE;
            }
            final StringWriter stringWriter = new StringWriter(Math.min(4096, b));
            copyAndCloseInput(reader, stringWriter, b);
            return stringWriter.toString();
        }
        finally {
            reader.close();
        }
    }
    
    public static int readFully(final InputStream inputStream, final byte[] b, final int a) throws IOException {
        try {
            int off = 0;
            int read;
            for (int i = Math.min(a, b.length); i > 0; i -= read) {
                read = inputStream.read(b, off, i);
                if (read < 0) {
                    break;
                }
                off += read;
            }
            return off;
        }
        catch (final Exception ex) {
            throw DataUtils.convertToIOException(ex);
        }
    }
    
    public static int readFully(final Reader reader, final char[] array, final int a) throws IOException {
        try {
            int n = 0;
            int read;
            for (int i = Math.min(a, array.length); i > 0; i -= read) {
                read = reader.read(array, n, i);
                if (read < 0) {
                    break;
                }
                n += read;
            }
            return n;
        }
        catch (final Exception ex) {
            throw DataUtils.convertToIOException(ex);
        }
    }
    
    public static Reader getReader(final InputStream in) {
        return (in == null) ? null : new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
    }
    
    public static Writer getBufferedWriter(final OutputStream out) {
        return (out == null) ? null : new BufferedWriter(new OutputStreamWriter(out, StandardCharsets.UTF_8));
    }
    
    public static Reader getAsciiReader(final InputStream in) {
        return (in == null) ? null : new InputStreamReader(in, StandardCharsets.US_ASCII);
    }
    
    public static void trace(final String str, final String str2, final Object obj) {
        if (SysProperties.TRACE_IO) {
            System.out.println("IOUtils." + str + ' ' + str2 + ' ' + obj);
        }
    }
    
    public static InputStream getInputStreamFromString(final String s) {
        if (s == null) {
            return null;
        }
        return new ByteArrayInputStream(s.getBytes(StandardCharsets.UTF_8));
    }
    
    public static void copyFiles(final String s, final String s2) throws IOException {
        copyAndClose(FileUtils.newInputStream(s), FileUtils.newOutputStream(s2, false));
    }
    
    public static String nameSeparatorsToNative(final String s) {
        return (File.separatorChar == '/') ? s.replace('\\', '/') : s.replace('/', '\\');
    }
}
