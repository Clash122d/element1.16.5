// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.text.translate;

import java.io.Writer;

@Deprecated
public abstract class CodePointTranslator extends CharSequenceTranslator
{
    @Override
    public final int translate(final CharSequence seq, final int index, final Writer writer) {
        return this.translate(Character.codePointAt(seq, index), writer) ? 1 : 0;
    }
    
    public abstract boolean translate(final int p0, final Writer p1);
}
