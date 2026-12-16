// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.Writer;

@Deprecated
public class NumericEntityEscaper extends CodePointTranslator
{
    private final int below;
    private final int above;
    private final boolean between;
    
    public static NumericEntityEscaper above(final int codePoint) {
        return outsideOf(0, codePoint);
    }
    
    public static NumericEntityEscaper below(final int codePoint) {
        return outsideOf(codePoint, Integer.MAX_VALUE);
    }
    
    public static NumericEntityEscaper between(final int codePointLow, final int codePointHigh) {
        return new NumericEntityEscaper(codePointLow, codePointHigh, true);
    }
    
    public static NumericEntityEscaper outsideOf(final int codePointLow, final int codePointHigh) {
        return new NumericEntityEscaper(codePointLow, codePointHigh, false);
    }
    
    public NumericEntityEscaper() {
        this(0, Integer.MAX_VALUE, true);
    }
    
    private NumericEntityEscaper(final int below, final int above, final boolean between) {
        this.below = below;
        this.above = above;
        this.between = between;
    }
    
    @Override
    public boolean translate(final int codePoint, final Writer out) throws IOException {
        if (this.between) {
            if (codePoint < this.below || codePoint > this.above) {
                return false;
            }
        }
        else if (codePoint >= this.below && codePoint <= this.above) {
            return false;
        }
        out.write("&#");
        out.write(Integer.toString(codePoint, 10));
        out.write(59);
        return true;
    }
}
