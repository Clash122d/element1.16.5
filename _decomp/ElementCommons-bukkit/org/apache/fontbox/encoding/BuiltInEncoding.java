// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.encoding;

import java.util.Iterator;
import java.util.Map;

public class BuiltInEncoding extends Encoding
{
    public BuiltInEncoding(final Map<Integer, String> codeToName) {
        for (final Map.Entry<Integer, String> entry : codeToName.entrySet()) {
            this.addCharacterEncoding(entry.getKey(), entry.getValue());
        }
    }
}
