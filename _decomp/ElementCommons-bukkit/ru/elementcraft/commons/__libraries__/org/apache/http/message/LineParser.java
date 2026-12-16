// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.message;

import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import ru.elementcraft.commons.__libraries__.org.apache.http.StatusLine;
import ru.elementcraft.commons.__libraries__.org.apache.http.RequestLine;
import ru.elementcraft.commons.__libraries__.org.apache.http.ParseException;
import ru.elementcraft.commons.__libraries__.org.apache.http.ProtocolVersion;
import ru.elementcraft.commons.__libraries__.org.apache.http.util.CharArrayBuffer;

public interface LineParser
{
    ProtocolVersion parseProtocolVersion(final CharArrayBuffer p0, final ParserCursor p1) throws ParseException;
    
    boolean hasProtocolVersion(final CharArrayBuffer p0, final ParserCursor p1);
    
    RequestLine parseRequestLine(final CharArrayBuffer p0, final ParserCursor p1) throws ParseException;
    
    StatusLine parseStatusLine(final CharArrayBuffer p0, final ParserCursor p1) throws ParseException;
    
    Header parseHeader(final CharArrayBuffer p0) throws ParseException;
}
