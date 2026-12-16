// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.util;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import java.io.IOException;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public final class Hex
{
    private static final Log LOG;
    private static final byte[] HEX_BYTES;
    private static final char[] HEX_CHARS;
    
    private Hex() {
    }
    
    public static String getString(final byte b) {
        final char[] chars = { Hex.HEX_CHARS[getHighNibble(b)], Hex.HEX_CHARS[getLowNibble(b)] };
        return new String(chars);
    }
    
    public static String getString(final byte[] bytes) {
        final StringBuilder string = new StringBuilder(bytes.length * 2);
        for (final byte b : bytes) {
            string.append(Hex.HEX_CHARS[getHighNibble(b)]).append(Hex.HEX_CHARS[getLowNibble(b)]);
        }
        return string.toString();
    }
    
    public static byte[] getBytes(final byte b) {
        return new byte[] { Hex.HEX_BYTES[getHighNibble(b)], Hex.HEX_BYTES[getLowNibble(b)] };
    }
    
    public static byte[] getBytes(final byte[] bytes) {
        final byte[] asciiBytes = new byte[bytes.length * 2];
        for (int i = 0; i < bytes.length; ++i) {
            asciiBytes[i * 2] = Hex.HEX_BYTES[getHighNibble(bytes[i])];
            asciiBytes[i * 2 + 1] = Hex.HEX_BYTES[getLowNibble(bytes[i])];
        }
        return asciiBytes;
    }
    
    public static char[] getChars(final short num) {
        final char[] hex = { Hex.HEX_CHARS[num >> 12 & 0xF], Hex.HEX_CHARS[num >> 8 & 0xF], Hex.HEX_CHARS[num >> 4 & 0xF], Hex.HEX_CHARS[num & 0xF] };
        return hex;
    }
    
    public static char[] getCharsUTF16BE(final String text) {
        final char[] hex = new char[text.length() * 4];
        int stringIdx = 0;
        int charIdx = 0;
        while (stringIdx < text.length()) {
            final char c = text.charAt(stringIdx);
            hex[charIdx++] = Hex.HEX_CHARS[c >> 12 & 0xF];
            hex[charIdx++] = Hex.HEX_CHARS[c >> 8 & 0xF];
            hex[charIdx++] = Hex.HEX_CHARS[c >> 4 & 0xF];
            hex[charIdx++] = Hex.HEX_CHARS[c & '\u000f'];
            ++stringIdx;
        }
        return hex;
    }
    
    public static void writeHexByte(final byte b, final OutputStream output) throws IOException {
        output.write(Hex.HEX_BYTES[getHighNibble(b)]);
        output.write(Hex.HEX_BYTES[getLowNibble(b)]);
    }
    
    public static void writeHexBytes(final byte[] bytes, final OutputStream output) throws IOException {
        for (final byte b : bytes) {
            writeHexByte(b, output);
        }
    }
    
    private static int getHighNibble(final byte b) {
        return (b & 0xF0) >> 4;
    }
    
    private static int getLowNibble(final byte b) {
        return b & 0xF;
    }
    
    public static byte[] decodeBase64(final String base64Value) {
        try {
            final Class<?> b64Class = Class.forName("java.util.Base64");
            final Method getDecoderMethod = b64Class.getMethod("getDecoder", (Class<?>[])new Class[0]);
            final Object base64Decoder = getDecoderMethod.invoke(b64Class, new Object[0]);
            final Method decodeMethod = base64Decoder.getClass().getMethod("decode", String.class);
            return (byte[])decodeMethod.invoke(base64Decoder, base64Value.replaceAll("\\s", ""));
        }
        catch (final ClassNotFoundException ex) {
            Hex.LOG.debug(ex);
        }
        catch (final IllegalAccessException ex2) {
            Hex.LOG.debug(ex2);
        }
        catch (final IllegalArgumentException ex3) {
            Hex.LOG.debug(ex3);
        }
        catch (final NoSuchMethodException ex4) {
            Hex.LOG.debug(ex4);
        }
        catch (final SecurityException ex5) {
            Hex.LOG.debug(ex5);
        }
        catch (final InvocationTargetException ex6) {
            Hex.LOG.debug(ex6);
        }
        try {
            final Class<?> datatypeConverterClass = Class.forName("javax.xml.bind.DatatypeConverter");
            final Method parseBase64BinaryMethod = datatypeConverterClass.getMethod("parseBase64Binary", String.class);
            return (byte[])parseBase64BinaryMethod.invoke(null, base64Value);
        }
        catch (final ClassNotFoundException ex) {
            Hex.LOG.debug(ex);
        }
        catch (final IllegalAccessException ex2) {
            Hex.LOG.debug(ex2);
        }
        catch (final IllegalArgumentException ex3) {
            Hex.LOG.debug(ex3);
        }
        catch (final NoSuchMethodException ex4) {
            Hex.LOG.debug(ex4);
        }
        catch (final SecurityException ex5) {
            Hex.LOG.debug(ex5);
        }
        catch (final InvocationTargetException ex6) {
            Hex.LOG.debug(ex6);
        }
        Hex.LOG.error("Can't decode base64 value, try adding javax.xml.bind:jaxb-api to your build");
        return new byte[0];
    }
    
    public static byte[] decodeHex(final String s) throws IOException {
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        int i = 0;
        while (i < s.length() - 1) {
            if (s.charAt(i) == '\n' || s.charAt(i) == '\r') {
                ++i;
            }
            else {
                final String hexByte = s.substring(i, i + 2);
                try {
                    baos.write(Integer.parseInt(hexByte, 16));
                }
                catch (final NumberFormatException ex) {
                    Hex.LOG.error("Can't parse " + hexByte + ", aborting decode", ex);
                    break;
                }
                i += 2;
            }
        }
        return baos.toByteArray();
    }
    
    static {
        LOG = LogFactory.getLog(Hex.class);
        HEX_BYTES = new byte[] { 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70 };
        HEX_CHARS = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F' };
    }
}
