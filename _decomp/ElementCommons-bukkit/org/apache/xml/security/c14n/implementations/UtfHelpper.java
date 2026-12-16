// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n.implementations;

import java.security.AccessController;
import java.io.IOException;
import java.util.Map;
import java.io.OutputStream;

public final class UtfHelpper
{
    private static final boolean OLD_UTF8;
    
    private UtfHelpper() {
    }
    
    public static void writeByte(final String str, final OutputStream out, final Map<String, byte[]> cache) throws IOException {
        byte[] result = cache.get(str);
        if (result == null) {
            result = getStringInUtf8(str);
            cache.put(str, result);
        }
        out.write(result);
    }
    
    public static void writeCodePointToUtf8(final int c, final OutputStream out) throws IOException {
        if (!Character.isValidCodePoint(c) || (c >= 55296 && c <= 56319) || (c >= 56320 && c <= 57343)) {
            out.write(63);
            return;
        }
        if (UtfHelpper.OLD_UTF8 && c >= 65536) {
            out.write(63);
            out.write(63);
            return;
        }
        if (c < 128) {
            out.write(c);
            return;
        }
        byte extraByte = 0;
        if (c < 2048) {
            extraByte = 1;
        }
        else if (c < 65536) {
            extraByte = 2;
        }
        else if (c < 2097152) {
            extraByte = 3;
        }
        else if (c < 67108864) {
            extraByte = 4;
        }
        else {
            if (c > Integer.MAX_VALUE) {
                out.write(63);
                return;
            }
            extraByte = 5;
        }
        int shift = 6 * extraByte;
        byte write = (byte)(254 << 6 - extraByte | c >>> shift);
        out.write(write);
        for (int i = extraByte - 1; i >= 0; --i) {
            shift -= 6;
            write = (byte)(0x80 | (c >>> shift & 0x3F));
            out.write(write);
        }
    }
    
    public static void writeStringToUtf8(final String str, final OutputStream out) throws IOException {
        final int length = str.length();
        int i = 0;
        while (i < length) {
            final int c = str.codePointAt(i);
            i += Character.charCount(c);
            if (!Character.isValidCodePoint(c) || (c >= 55296 && c <= 56319) || (c >= 56320 && c <= 57343)) {
                out.write(63);
            }
            else if (UtfHelpper.OLD_UTF8 && c >= 65536) {
                out.write(63);
                out.write(63);
            }
            else if (c < 128) {
                out.write(c);
            }
            else {
                byte extraByte = 0;
                if (c < 2048) {
                    extraByte = 1;
                }
                else if (c < 65536) {
                    extraByte = 2;
                }
                else if (c < 2097152) {
                    extraByte = 3;
                }
                else if (c < 67108864) {
                    extraByte = 4;
                }
                else {
                    if (c > Integer.MAX_VALUE) {
                        out.write(63);
                        continue;
                    }
                    extraByte = 5;
                }
                int shift = 6 * extraByte;
                byte write = (byte)(254 << 6 - extraByte | c >>> shift);
                out.write(write);
                for (int j = extraByte - 1; j >= 0; --j) {
                    shift -= 6;
                    write = (byte)(0x80 | (c >>> shift & 0x3F));
                    out.write(write);
                }
            }
        }
    }
    
    public static byte[] getStringInUtf8(final String str) {
        final int length = str.length();
        boolean expanded = false;
        byte[] result = new byte[length];
        int i = 0;
        int out = 0;
        while (i < length) {
            final int c = str.codePointAt(i);
            i += Character.charCount(c);
            if (!Character.isValidCodePoint(c) || (c >= 55296 && c <= 56319) || (c >= 56320 && c <= 57343)) {
                result[out++] = 63;
            }
            else if (UtfHelpper.OLD_UTF8 && c >= 65536) {
                result[out++] = 63;
                result[out++] = 63;
            }
            else if (c < 128) {
                result[out++] = (byte)c;
            }
            else {
                if (!expanded) {
                    final byte[] newResult = new byte[6 * length];
                    System.arraycopy(result, 0, newResult, 0, out);
                    result = newResult;
                    expanded = true;
                }
                byte extraByte = 0;
                if (c < 2048) {
                    extraByte = 1;
                }
                else if (c < 65536) {
                    extraByte = 2;
                }
                else if (c < 2097152) {
                    extraByte = 3;
                }
                else if (c < 67108864) {
                    extraByte = 4;
                }
                else {
                    if (c > Integer.MAX_VALUE) {
                        result[out++] = 63;
                        continue;
                    }
                    extraByte = 5;
                }
                int shift = 6 * extraByte;
                byte write = (byte)(254 << 6 - extraByte | c >>> shift);
                result[out++] = write;
                for (int j = extraByte - 1; j >= 0; --j) {
                    shift -= 6;
                    write = (byte)(0x80 | (c >>> shift & 0x3F));
                    result[out++] = write;
                }
            }
        }
        if (expanded) {
            final byte[] newResult = new byte[out];
            System.arraycopy(result, 0, newResult, 0, out);
            result = newResult;
        }
        return result;
    }
    
    static {
        OLD_UTF8 = AccessController.doPrivileged(() -> Boolean.getBoolean("org.apache.xml.security.c14n.oldUtf8"));
    }
}
