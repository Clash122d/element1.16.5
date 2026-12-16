// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.translate;

import java.io.IOException;
import java.io.Writer;

abstract class SinglePassTranslator extends CharSequenceTranslator
{
    private String getClassName() {
        final Class<? extends SinglePassTranslator> clazz = this.getClass();
        return clazz.isAnonymousClass() ? clazz.getName() : clazz.getSimpleName();
    }
    
    @Override
    public int translate(final CharSequence input, final int index, final Writer writer) throws IOException {
        if (index != 0) {
            throw new IllegalArgumentException(this.getClassName() + ".translate(final CharSequence input, final int index, final Writer out) cannot handle a non-zero index.");
        }
        this.translateWhole(input, writer);
        return Character.codePointCount(input, index, input.length());
    }
    
    abstract void translateWhole(final CharSequence p0, final Writer p1) throws IOException;
}
