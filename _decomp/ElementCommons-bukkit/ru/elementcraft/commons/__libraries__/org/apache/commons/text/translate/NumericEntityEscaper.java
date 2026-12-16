// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.translate;

import java.io.IOException;
import java.io.Writer;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.Range;

public class NumericEntityEscaper extends CodePointTranslator
{
    private final boolean between;
    private final Range<Integer> range;
    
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
        this.range = Range.of(below, above);
        this.between = between;
    }
    
    @Override
    public boolean translate(final int codePoint, final Writer writer) throws IOException {
        if (this.between != this.range.contains(codePoint)) {
            return false;
        }
        writer.write("&#");
        writer.write(Integer.toString(codePoint, 10));
        writer.write(59);
        return true;
    }
}
