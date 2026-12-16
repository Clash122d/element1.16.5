// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.message;

import ru.elementcraft.commons.__libraries__.org.apache.http.NameValuePair;
import ru.elementcraft.commons.__libraries__.org.apache.http.HeaderElement;
import ru.elementcraft.commons.__libraries__.org.apache.http.util.CharArrayBuffer;

public interface HeaderValueFormatter
{
    CharArrayBuffer formatElements(final CharArrayBuffer p0, final HeaderElement[] p1, final boolean p2);
    
    CharArrayBuffer formatHeaderElement(final CharArrayBuffer p0, final HeaderElement p1, final boolean p2);
    
    CharArrayBuffer formatParameters(final CharArrayBuffer p0, final NameValuePair[] p1, final boolean p2);
    
    CharArrayBuffer formatNameValuePair(final CharArrayBuffer p0, final NameValuePair p1, final boolean p2);
}
