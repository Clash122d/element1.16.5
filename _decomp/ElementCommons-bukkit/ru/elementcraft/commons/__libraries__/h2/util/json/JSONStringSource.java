// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.math.BigDecimal;

public final class JSONStringSource extends JSONTextSource
{
    private final String string;
    private final int length;
    private int index;
    
    public static <R> R parse(final String s, final JSONTarget<R> jsonTarget) {
        new JSONStringSource(s, jsonTarget).parse();
        return jsonTarget.getResult();
    }
    
    public static byte[] normalize(final String s) {
        return parse(s, (JSONTarget<byte[]>)new JSONByteArrayTarget());
    }
    
    JSONStringSource(final String string, final JSONTarget<?> jsonTarget) {
        super(jsonTarget);
        this.string = string;
        this.length = string.length();
        if (this.length == 0) {
            throw new IllegalArgumentException();
        }
        if (string.charAt(this.index) == '\ufeff') {
            ++this.index;
        }
    }
    
    @Override
    int nextCharAfterWhitespace() {
        int i = this.index;
        while (i < this.length) {
            final char char1 = this.string.charAt(i++);
            switch (char1) {
                case 9:
                case 10:
                case 13:
                case 32: {
                    continue;
                }
                default: {
                    this.index = i;
                    return char1;
                }
            }
        }
        return -1;
    }
    
    @Override
    void readKeyword1(final String other) {
        final int len = other.length() - 1;
        if (!this.string.regionMatches(this.index, other, 1, len)) {
            throw new IllegalArgumentException();
        }
        this.index += len;
    }
    
    @Override
    void parseNumber(final boolean b) {
        final int index = this.index;
        final int beginIndex = index - 1;
        int index2 = this.skipInt(index, b);
        Label_0138: {
            if (index2 < this.length) {
                char c = this.string.charAt(index2);
                if (c == '.') {
                    index2 = this.skipInt(index2 + 1, false);
                    if (index2 >= this.length) {
                        break Label_0138;
                    }
                    c = this.string.charAt(index2);
                }
                if (c == 'E' || c == 'e') {
                    if (++index2 >= this.length) {
                        throw new IllegalArgumentException();
                    }
                    final char char1 = this.string.charAt(index2);
                    if (char1 == '+' || char1 == '-') {
                        ++index2;
                    }
                    index2 = this.skipInt(index2, false);
                }
            }
        }
        this.target.valueNumber(new BigDecimal(this.string.substring(beginIndex, index2)));
        this.index = index2;
    }
    
    private int skipInt(int i, boolean b) {
        while (i < this.length) {
            final char char1 = this.string.charAt(i);
            if (char1 < '0' || char1 > '9') {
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
        return this.string.charAt(this.index++);
    }
    
    @Override
    char readHex() {
        if (this.index + 3 >= this.length) {
            throw new IllegalArgumentException();
        }
        try {
            final String string = this.string;
            final int index = this.index;
            final int n = this.index + 4;
            this.index = n;
            return (char)Integer.parseInt(string.substring(index, n), 16);
        }
        catch (final NumberFormatException ex) {
            throw new IllegalArgumentException();
        }
    }
    
    @Override
    public String toString() {
        return StringUtils.addAsterisk(this.string, this.index);
    }
}
