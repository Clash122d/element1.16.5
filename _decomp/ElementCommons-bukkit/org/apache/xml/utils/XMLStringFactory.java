// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.utils;

public abstract class XMLStringFactory
{
    public abstract XMLString newstr(final String p0);
    
    public abstract XMLString newstr(final FastStringBuffer p0, final int p1, final int p2);
    
    public abstract XMLString newstr(final char[] p0, final int p1, final int p2);
    
    public abstract XMLString emptystr();
}
