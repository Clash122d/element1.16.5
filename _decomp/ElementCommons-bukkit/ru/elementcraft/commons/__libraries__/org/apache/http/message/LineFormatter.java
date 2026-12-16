// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.message;

import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import ru.elementcraft.commons.__libraries__.org.apache.http.StatusLine;
import ru.elementcraft.commons.__libraries__.org.apache.http.RequestLine;
import ru.elementcraft.commons.__libraries__.org.apache.http.ProtocolVersion;
import ru.elementcraft.commons.__libraries__.org.apache.http.util.CharArrayBuffer;

public interface LineFormatter
{
    CharArrayBuffer appendProtocolVersion(final CharArrayBuffer p0, final ProtocolVersion p1);
    
    CharArrayBuffer formatRequestLine(final CharArrayBuffer p0, final RequestLine p1);
    
    CharArrayBuffer formatStatusLine(final CharArrayBuffer p0, final StatusLine p1);
    
    CharArrayBuffer formatHeader(final CharArrayBuffer p0, final Header p1);
}
