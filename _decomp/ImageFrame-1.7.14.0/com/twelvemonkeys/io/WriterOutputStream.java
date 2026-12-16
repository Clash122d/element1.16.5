// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.nio.CharBuffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.io.StringWriter;
import com.twelvemonkeys.lang.DateUtil;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.io.Writer;
import java.io.OutputStream;

public class WriterOutputStream extends OutputStream
{
    protected Writer writer;
    protected final Decoder decoder;
    final ByteArrayOutputStream bufferStream;
    private volatile boolean isFlushing;
    private static final boolean NIO_AVAILABLE;
    
    private static boolean isNIOAvailable() {
        try {
            Class.forName("java.nio.charset.Charset");
            return true;
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    public WriterOutputStream(final Writer writer, final String s) {
        this.bufferStream = new FastByteArrayOutputStream(1024);
        this.isFlushing = false;
        this.writer = writer;
        this.decoder = getDecoder(s);
    }
    
    public WriterOutputStream(final Writer writer) {
        this(writer, null);
    }
    
    private static Decoder getDecoder(final String s) {
        if (WriterOutputStream.NIO_AVAILABLE) {
            return new CharsetDecoder(s);
        }
        return new StringDecoder(s);
    }
    
    @Override
    public void close() throws IOException {
        this.flush();
        this.writer.close();
        this.writer = null;
    }
    
    @Override
    public void flush() throws IOException {
        this.flushBuffer();
        this.writer.flush();
    }
    
    @Override
    public final void write(final byte[] array) throws IOException {
        if (array == null) {
            throw new NullPointerException("bytes == null");
        }
        this.write(array, 0, array.length);
    }
    
    @Override
    public final void write(final byte[] array, final int n, final int n2) throws IOException {
        this.flushBuffer();
        this.decoder.decodeTo(this.writer, array, n, n2);
    }
    
    @Override
    public final void write(final int b) {
        this.bufferStream.write(b);
    }
    
    private void flushBuffer() throws IOException {
        if (!this.isFlushing && this.bufferStream.size() > 0) {
            this.isFlushing = true;
            this.bufferStream.writeTo(this);
            this.bufferStream.reset();
            this.isFlushing = false;
        }
    }
    
    public static void main(final String[] array) throws IOException {
        final int n = 1000000;
        final byte[] bytes = "\ufffd\ufffd\ufffd\ufffd\ufffd\ufffd klashf lkash ljah lhaaklhghdfgu ksd".getBytes("UTF-8");
        final PrintWriter printWriter = new PrintWriter(new NullOutputStream());
        final StringDecoder stringDecoder = new StringDecoder("UTF-8");
        for (int i = 0; i < 10000; ++i) {
            stringDecoder.decodeTo(printWriter, bytes, 0, bytes.length);
        }
        final long currentTimeMillis = System.currentTimeMillis();
        for (int j = 0; j < n; ++j) {
            stringDecoder.decodeTo(printWriter, bytes, 0, bytes.length);
        }
        final long delta = DateUtil.delta(currentTimeMillis);
        System.out.println("StringDecoder");
        System.out.println("time: " + delta);
        final StringWriter stringWriter = new StringWriter();
        stringDecoder.decodeTo(stringWriter, bytes, 0, bytes.length);
        final String string = stringWriter.toString();
        System.out.println("str: \"" + string + "\"");
        System.out.println("chars.length: " + string.length());
        System.out.println();
        if (WriterOutputStream.NIO_AVAILABLE) {
            final CharsetDecoder charsetDecoder = new CharsetDecoder("UTF-8");
            for (int k = 0; k < 10000; ++k) {
                charsetDecoder.decodeTo(printWriter, bytes, 0, bytes.length);
            }
            final long currentTimeMillis2 = System.currentTimeMillis();
            for (int l = 0; l < n; ++l) {
                charsetDecoder.decodeTo(printWriter, bytes, 0, bytes.length);
            }
            final long delta2 = DateUtil.delta(currentTimeMillis2);
            System.out.println("CharsetDecoder");
            System.out.println("time: " + delta2);
            final StringWriter stringWriter2 = new StringWriter();
            charsetDecoder.decodeTo(stringWriter2, bytes, 0, bytes.length);
            final String string2 = stringWriter2.toString();
            System.out.println("str: \"" + string2 + "\"");
            System.out.println("chars.length: " + string2.length());
            System.out.println();
        }
        final WriterOutputStream writerOutputStream = new WriterOutputStream(new PrintWriter(System.out), "UTF-8");
        writerOutputStream.write(bytes);
        writerOutputStream.flush();
        System.out.println();
        final byte[] array2 = bytes;
        for (int length = array2.length, n2 = 0; n2 < length; ++n2) {
            writerOutputStream.write(array2[n2] & 0xFF);
        }
        writerOutputStream.flush();
    }
    
    static {
        NIO_AVAILABLE = isNIOAvailable();
    }
    
    private static final class CharsetDecoder implements Decoder
    {
        final Charset mCharset;
        
        CharsetDecoder(final String s) {
            this.mCharset = Charset.forName((s != null) ? s : System.getProperty("file.encoding", "ISO-8859-1"));
        }
        
        @Override
        public void decodeTo(final Writer writer, final byte[] array, final int offset, final int length) throws IOException {
            final CharBuffer decode = this.mCharset.decode(ByteBuffer.wrap(array, offset, length));
            writer.write(decode.array(), 0, decode.length());
        }
    }
    
    private static final class StringDecoder implements Decoder
    {
        final String mCharset;
        
        StringDecoder(final String mCharset) {
            this.mCharset = mCharset;
        }
        
        @Override
        public void decodeTo(final Writer writer, final byte[] array, final int n, final int n2) throws IOException {
            writer.write((this.mCharset == null) ? new String(array, n, n2) : new String(array, n, n2, this.mCharset));
        }
    }
    
    private interface Decoder
    {
        void decodeTo(final Writer p0, final byte[] p1, final int p2, final int p3) throws IOException;
    }
}
