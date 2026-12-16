// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public final class JSONBytesSource extends JSONTextSource
{
    private final byte[] bytes;
    private final int length;
    private int index;
    
    public static <R> R parse(final byte[] bytes, final JSONTarget<R> jsonTarget) {
        final int length = bytes.length;
        Charset charset = null;
        if (length >= 4) {
            final byte b = bytes[0];
            final byte b2 = bytes[1];
            final byte b3 = bytes[2];
            final byte b4 = bytes[3];
            switch (b) {
                case -2: {
                    if (b2 == -1) {
                        charset = StandardCharsets.UTF_16BE;
                        break;
                    }
                    break;
                }
                case -1: {
                    if (b2 != -2) {
                        break;
                    }
                    if (b3 == 0 && b4 == 0) {
                        charset = Charset.forName("UTF-32LE");
                        break;
                    }
                    charset = StandardCharsets.UTF_16LE;
                    break;
                }
                case 0: {
                    if (b2 != 0) {
                        charset = StandardCharsets.UTF_16BE;
                        break;
                    }
                    if ((b3 == 0 && b4 != 0) || (b3 == -2 && b4 == -1)) {
                        charset = Charset.forName("UTF-32BE");
                        break;
                    }
                    break;
                }
                default: {
                    if (b2 != 0) {
                        break;
                    }
                    if (b3 == 0 && b4 == 0) {
                        charset = Charset.forName("UTF-32LE");
                        break;
                    }
                    charset = StandardCharsets.UTF_16LE;
                    break;
                }
            }
        }
        else if (length >= 2) {
            final byte b5 = bytes[0];
            final byte b6 = bytes[1];
            if (b5 != 0) {
                if (b6 == 0) {
                    charset = StandardCharsets.UTF_16LE;
                }
            }
            else if (b6 != 0) {
                charset = StandardCharsets.UTF_16BE;
            }
        }
        ((charset == null) ? new JSONBytesSource(bytes, jsonTarget) : new JSONStringSource(new String(bytes, charset), jsonTarget)).parse();
        return jsonTarget.getResult();
    }
    
    public static byte[] normalize(final byte[] array) {
        return parse(array, (JSONTarget<byte[]>)new JSONByteArrayTarget());
    }
    
    JSONBytesSource(final byte[] bytes, final JSONTarget<?> jsonTarget) {
        super(jsonTarget);
        this.bytes = bytes;
        this.length = bytes.length;
        if (this.nextChar() != 65279) {
            this.index = 0;
        }
    }
    
    @Override
    int nextCharAfterWhitespace() {
        int i = this.index;
        while (i < this.length) {
            final byte b = this.bytes[i++];
            switch (b) {
                case 9:
                case 10:
                case 13:
                case 32: {
                    continue;
                }
                default: {
                    if (b < 0) {
                        throw new IllegalArgumentException();
                    }
                    this.index = i;
                    return b;
                }
            }
        }
        return -1;
    }
    
    @Override
    void readKeyword1(final String s) {
        final int n = s.length() - 1;
        if (this.index + n > this.length) {
            throw new IllegalArgumentException();
        }
        int index = this.index;
        for (int i = 1; i <= n; ++i) {
            if (this.bytes[index] != s.charAt(i)) {
                throw new IllegalArgumentException();
            }
            ++index;
        }
        this.index += n;
    }
    
    @Override
    void parseNumber(final boolean b) {
        final int index = this.index;
        final int offset = index - 1;
        int index2 = this.skipInt(index, b);
        Label_0132: {
            if (index2 < this.length) {
                byte b2 = this.bytes[index2];
                if (b2 == 46) {
                    index2 = this.skipInt(index2 + 1, false);
                    if (index2 >= this.length) {
                        break Label_0132;
                    }
                    b2 = this.bytes[index2];
                }
                if (b2 == 69 || b2 == 101) {
                    if (++index2 >= this.length) {
                        throw new IllegalArgumentException();
                    }
                    final byte b3 = this.bytes[index2];
                    if (b3 == 43 || b3 == 45) {
                        ++index2;
                    }
                    index2 = this.skipInt(index2, false);
                }
            }
        }
        this.target.valueNumber(new BigDecimal(new String(this.bytes, offset, index2 - offset, StandardCharsets.ISO_8859_1)));
        this.index = index2;
    }
    
    private int skipInt(int i, boolean b) {
        while (i < this.length) {
            final byte b2 = this.bytes[i];
            if (b2 < 48 || b2 > 57) {
                break;
            }
            b = true;
            ++i;
        }
        if (!b) {
            throw new IllegalArgumentException();
        }
        return i;
    }
    
    @Override
    int nextChar() {
        if (this.index >= this.length) {
            throw new IllegalArgumentException();
        }
        int n = this.bytes[this.index++] & 0xFF;
        if (n >= 128) {
            if (n >= 224) {
                if (n >= 240) {
                    if (this.index + 2 >= this.length) {
                        throw new IllegalArgumentException();
                    }
                    final int n2 = this.bytes[this.index++] & 0xFF;
                    final int n3 = this.bytes[this.index++] & 0xFF;
                    final int n4 = this.bytes[this.index++] & 0xFF;
                    n = ((n & 0xF) << 18) + ((n2 & 0x3F) << 12) + ((n3 & 0x3F) << 6) + (n4 & 0x3F);
                    if (n < 65536 || n > 1114111 || (n2 & 0xC0) != 0x80 || (n3 & 0xC0) != 0x80 || (n4 & 0xC0) != 0x80) {
                        throw new IllegalArgumentException();
                    }
                }
                else {
                    if (this.index + 1 >= this.length) {
                        throw new IllegalArgumentException();
                    }
                    final int n5 = this.bytes[this.index++] & 0xFF;
                    final int n6 = this.bytes[this.index++] & 0xFF;
                    n = ((n & 0xF) << 12) + ((n5 & 0x3F) << 6) + (n6 & 0x3F);
                    if (n < 2048 || (n5 & 0xC0) != 0x80 || (n6 & 0xC0) != 0x80) {
                        throw new IllegalArgumentException();
                    }
                }
            }
            else {
                if (this.index >= this.length) {
                    throw new IllegalArgumentException();
                }
                final int n7 = this.bytes[this.index++] & 0xFF;
                n = ((n & 0x1F) << 6) + (n7 & 0x3F);
                if (n < 128 || (n7 & 0xC0) != 0x80) {
                    throw new IllegalArgumentException();
                }
            }
        }
        return n;
    }
    
    @Override
    char readHex() {
        if (this.index + 3 >= this.length) {
            throw new IllegalArgumentException();
        }
        int int1;
        try {
            int1 = Integer.parseInt(new String(this.bytes, this.index, 4, StandardCharsets.ISO_8859_1), 16);
        }
        catch (final NumberFormatException ex) {
            throw new IllegalArgumentException();
        }
        this.index += 4;
        return (char)int1;
    }
    
    @Override
    public String toString() {
        return new String(this.bytes, 0, this.index, StandardCharsets.UTF_8) + "[*]" + new String(this.bytes, this.index, this.length, StandardCharsets.UTF_8);
    }
}
