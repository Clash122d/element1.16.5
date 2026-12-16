// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font.encoding;

import org.apache.pdfbox.cos.COSBase;
import java.util.Iterator;
import java.util.Map;

public class BuiltInEncoding extends Encoding
{
    public BuiltInEncoding(final Map<Integer, String> codeToName) {
        for (final Map.Entry<Integer, String> entry : codeToName.entrySet()) {
            this.add(entry.getKey(), entry.getValue());
        }
    }
    
    @Override
    public COSBase getCOSObject() {
        throw new UnsupportedOperationException("Built-in encodings cannot be serialized");
    }
    
    @Override
    public String getEncodingName() {
        return "built-in (TTF)";
    }
}
