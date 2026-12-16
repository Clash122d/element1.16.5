// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.translate;

import java.io.IOException;
import java.io.Writer;

public class UnicodeEscaper extends CodePointTranslator
{
    private final int below;
    private final int above;
    private final boolean between;
    
    public static UnicodeEscaper above(final int codePoint) {
        return outsideOf(0, codePoint);
    }
    
    public static UnicodeEscaper below(final int codePoint) {
        return outsideOf(codePoint, Integer.MAX_VALUE);
    }
    
    public static UnicodeEscaper between(final int codePointLow, final int codePointHigh) {
        return new UnicodeEscaper(codePointLow, codePointHigh, true);
    }
    
    public static UnicodeEscaper outsideOf(final int codePointLow, final int codePointHigh) {
        return new UnicodeEscaper(codePointLow, codePointHigh, false);
    }
    
    public UnicodeEscaper() {
        this(0, Integer.MAX_VALUE, true);
    }
    
    protected UnicodeEscaper(final int below, final int above, final boolean between) {
        this.below = below;
        this.above = above;
        this.between = between;
    }
    
    protected String toUtf16Escape(final int codePoint) {
        return "\\u" + CharSequenceTranslator.hex(codePoint);
    }
    
    @Override
    public boolean translate(final int codePoint, final Writer writer) throws IOException {
        if (this.between) {
            if (codePoint < this.below || codePoint > this.above) {
                return false;
            }
        }
        else if (codePoint >= this.below && codePoint <= this.above) {
            return false;
        }
        if (codePoint > 65535) {
            writer.write(this.toUtf16Escape(codePoint));
        }
        else {
            writer.write("\\u");
            writer.write(UnicodeEscaper.HEX_DIGITS[codePoint >> 12 & 0xF]);
            writer.write(UnicodeEscaper.HEX_DIGITS[codePoint >> 8 & 0xF]);
            writer.write(UnicodeEscaper.HEX_DIGITS[codePoint >> 4 & 0xF]);
            writer.write(UnicodeEscaper.HEX_DIGITS[codePoint & 0xF]);
        }
        return true;
    }
}
