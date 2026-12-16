// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.output;

import java.io.IOException;

public abstract class Pcdata implements CharSequence
{
    protected Pcdata() {
    }
    
    public abstract void writeTo(final UTF8XmlOutput p0) throws IOException;
    
    public void writeTo(final char[] buf, final int start) {
        this.toString().getChars(0, this.length(), buf, start);
    }
    
    @Override
    public abstract String toString();
}
