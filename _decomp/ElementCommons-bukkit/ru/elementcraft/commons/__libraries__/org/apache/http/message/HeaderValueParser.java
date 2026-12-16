// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.message;

import ru.elementcraft.commons.__libraries__.org.apache.http.NameValuePair;
import ru.elementcraft.commons.__libraries__.org.apache.http.ParseException;
import ru.elementcraft.commons.__libraries__.org.apache.http.HeaderElement;
import ru.elementcraft.commons.__libraries__.org.apache.http.util.CharArrayBuffer;

public interface HeaderValueParser
{
    HeaderElement[] parseElements(final CharArrayBuffer p0, final ParserCursor p1) throws ParseException;
    
    HeaderElement parseHeaderElement(final CharArrayBuffer p0, final ParserCursor p1) throws ParseException;
    
    NameValuePair[] parseParameters(final CharArrayBuffer p0, final ParserCursor p1) throws ParseException;
    
    NameValuePair parseNameValuePair(final CharArrayBuffer p0, final ParserCursor p1) throws ParseException;
}
