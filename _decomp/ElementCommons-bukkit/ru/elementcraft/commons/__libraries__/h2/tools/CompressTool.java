// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import ru.elementcraft.commons.__libraries__.h2.compress.LZFInputStream;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipInputStream;
import java.util.zip.GZIPInputStream;
import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.compress.LZFOutputStream;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.h2.compress.CompressDeflate;
import ru.elementcraft.commons.__libraries__.h2.compress.CompressLZF;
import ru.elementcraft.commons.__libraries__.h2.compress.CompressNo;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.compress.Compressor;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;

public class CompressTool
{
    private static final int MAX_BUFFER_SIZE = 393216;
    private byte[] buffer;
    
    private CompressTool() {
    }
    
    private byte[] getBuffer(final int n) {
        if (n > 393216) {
            return Utils.newBytes(n);
        }
        if (this.buffer == null || this.buffer.length < n) {
            this.buffer = Utils.newBytes(n);
        }
        return this.buffer;
    }
    
    public static CompressTool getInstance() {
        return new CompressTool();
    }
    
    public byte[] compress(final byte[] array, String s) {
        final int length = array.length;
        if (array.length < 5) {
            s = "NO";
        }
        final Compressor compressor = getCompressor(s);
        final byte[] buffer = this.getBuffer(((length < 100) ? (length + 100) : length) * 2);
        return Utils.copyBytes(buffer, compress(array, array.length, compressor, buffer));
    }
    
    private static int compress(final byte[] array, final int n, final Compressor compressor, final byte[] array2) {
        array2[0] = (byte)compressor.getAlgorithm();
        final int n2 = 1 + writeVariableInt(array2, 1, n);
        int compress = compressor.compress(array, 0, n, array2, n2);
        if (compress > n + n2 || compress <= 0) {
            array2[0] = 0;
            System.arraycopy(array, 0, array2, n2, n);
            compress = n + n2;
        }
        return compress;
    }
    
    public byte[] expand(final byte[] array) {
        if (array.length == 0) {
            throw DbException.get(90104);
        }
        final Compressor compressor = getCompressor(array[0]);
        try {
            final int variableInt = readVariableInt(array, 1);
            final int n = 1 + getVariableIntLength(variableInt);
            final byte[] bytes = Utils.newBytes(variableInt);
            compressor.expand(array, n, array.length - n, bytes, 0, variableInt);
            return bytes;
        }
        catch (final Exception ex) {
            throw DbException.get(90104, ex, new String[0]);
        }
    }
    
    public static void expand(final byte[] array, final byte[] array2, final int n) {
        final Compressor compressor = getCompressor(array[0]);
        try {
            final int variableInt = readVariableInt(array, 1);
            final int n2 = 1 + getVariableIntLength(variableInt);
            compressor.expand(array, n2, array.length - n2, array2, n, variableInt);
        }
        catch (final Exception ex) {
            throw DbException.get(90104, ex, new String[0]);
        }
    }
    
    public static int readVariableInt(final byte[] array, int n) {
        final int n2 = array[n++] & 0xFF;
        if (n2 < 128) {
            return n2;
        }
        if (n2 < 192) {
            return ((n2 & 0x3F) << 8) + (array[n] & 0xFF);
        }
        if (n2 < 224) {
            return ((n2 & 0x1F) << 16) + ((array[n++] & 0xFF) << 8) + (array[n] & 0xFF);
        }
        if (n2 < 240) {
            return ((n2 & 0xF) << 24) + ((array[n++] & 0xFF) << 16) + ((array[n++] & 0xFF) << 8) + (array[n] & 0xFF);
        }
        return Bits.readInt(array, n);
    }
    
    public static int writeVariableInt(final byte[] array, int n, final int n2) {
        if (n2 < 0) {
            array[n++] = -16;
            Bits.writeInt(array, n, n2);
            return 5;
        }
        if (n2 < 128) {
            array[n] = (byte)n2;
            return 1;
        }
        if (n2 < 16384) {
            array[n++] = (byte)(0x80 | n2 >> 8);
            array[n] = (byte)n2;
            return 2;
        }
        if (n2 < 2097152) {
            array[n++] = (byte)(0xC0 | n2 >> 16);
            array[n++] = (byte)(n2 >> 8);
            array[n] = (byte)n2;
            return 3;
        }
        if (n2 < 268435456) {
            Bits.writeInt(array, n, n2 | 0xE0000000);
            return 4;
        }
        array[n++] = -16;
        Bits.writeInt(array, n, n2);
        return 5;
    }
    
    public static int getVariableIntLength(final int n) {
        if (n < 0) {
            return 5;
        }
        if (n < 128) {
            return 1;
        }
        if (n < 16384) {
            return 2;
        }
        if (n < 2097152) {
            return 3;
        }
        if (n < 268435456) {
            return 4;
        }
        return 5;
    }
    
    private static Compressor getCompressor(String substring) {
        if (substring == null) {
            substring = "LZF";
        }
        final int index = substring.indexOf(32);
        String substring2 = null;
        if (index > 0) {
            substring2 = substring.substring(index + 1);
            substring = substring.substring(0, index);
        }
        final Compressor compressor = getCompressor(getCompressAlgorithm(substring));
        compressor.setOptions(substring2);
        return compressor;
    }
    
    private static int getCompressAlgorithm(String upperEnglish) {
        upperEnglish = StringUtils.toUpperEnglish(upperEnglish);
        if ("NO".equals(upperEnglish)) {
            return 0;
        }
        if ("LZF".equals(upperEnglish)) {
            return 1;
        }
        if ("DEFLATE".equals(upperEnglish)) {
            return 2;
        }
        throw DbException.get(90103, upperEnglish);
    }
    
    private static Compressor getCompressor(final int i) {
        switch (i) {
            case 0: {
                return new CompressNo();
            }
            case 1: {
                return new CompressLZF();
            }
            case 2: {
                return new CompressDeflate();
            }
            default: {
                throw DbException.get(90103, Integer.toString(i));
            }
        }
    }
    
    public static OutputStream wrapOutputStream(OutputStream out, final String s, final String name) {
        try {
            if ("GZIP".equals(s)) {
                out = new GZIPOutputStream(out);
            }
            else if ("ZIP".equals(s)) {
                final ZipOutputStream zipOutputStream = new ZipOutputStream(out);
                zipOutputStream.putNextEntry(new ZipEntry(name));
                out = zipOutputStream;
            }
            else if ("DEFLATE".equals(s)) {
                out = new DeflaterOutputStream(out);
            }
            else if ("LZF".equals(s)) {
                out = new LZFOutputStream(out);
            }
            else if (s != null) {
                throw DbException.get(90103, s);
            }
            return out;
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, null);
        }
    }
    
    public static InputStream wrapInputStream(InputStream in, final String s, final String s2) {
        try {
            if ("GZIP".equals(s)) {
                in = new GZIPInputStream(in);
            }
            else if ("ZIP".equals(s)) {
                final ZipInputStream zipInputStream = new ZipInputStream(in);
                while (true) {
                    final ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        return null;
                    }
                    if (s2.equals(nextEntry.getName())) {
                        in = zipInputStream;
                        break;
                    }
                }
            }
            else if ("DEFLATE".equals(s)) {
                in = new InflaterInputStream(in);
            }
            else if ("LZF".equals(s)) {
                in = new LZFInputStream(in);
            }
            else if (s != null) {
                throw DbException.get(90103, s);
            }
            return in;
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, null);
        }
    }
}
