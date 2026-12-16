// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font.encoding;

import org.apache.pdfbox.cos.COSBase;
import org.apache.fontbox.afm.CharMetric;
import org.apache.fontbox.afm.FontMetrics;
import java.util.Iterator;
import java.util.Map;

public class Type1Encoding extends Encoding
{
    public static Type1Encoding fromFontBox(final org.apache.fontbox.encoding.Encoding encoding) {
        final Map<Integer, String> codeToName = encoding.getCodeToNameMap();
        final Type1Encoding enc = new Type1Encoding();
        for (final Map.Entry<Integer, String> entry : codeToName.entrySet()) {
            enc.add(entry.getKey(), entry.getValue());
        }
        return enc;
    }
    
    public Type1Encoding() {
    }
    
    public Type1Encoding(final FontMetrics fontMetrics) {
        for (final CharMetric nextMetric : fontMetrics.getCharMetrics()) {
            this.add(nextMetric.getCharacterCode(), nextMetric.getName());
        }
    }
    
    @Override
    public COSBase getCOSObject() {
        return null;
    }
    
    @Override
    public String getEncodingName() {
        return "built-in (Type 1)";
    }
}
