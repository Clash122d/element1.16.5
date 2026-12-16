// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.marshaller;

import java.io.IOException;
import java.io.Writer;

public class NoEscapeHandler implements CharacterEscapeHandler
{
    public static final NoEscapeHandler theInstance;
    
    @Override
    public void escape(final char[] ch, final int start, final int length, final boolean isAttVal, final Writer out) throws IOException {
        out.write(ch, start, length);
    }
    
    static {
        theInstance = new NoEscapeHandler();
    }
}
