// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.io;

import ru.elementcraft.commons.__libraries__.org.apache.http.ParseException;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.RequestLine;
import ru.elementcraft.commons.__libraries__.org.apache.http.message.ParserCursor;
import ru.elementcraft.commons.__libraries__.org.apache.http.ConnectionClosedException;
import ru.elementcraft.commons.__libraries__.org.apache.http.util.Args;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpParams;
import ru.elementcraft.commons.__libraries__.org.apache.http.message.LineParser;
import ru.elementcraft.commons.__libraries__.org.apache.http.io.SessionInputBuffer;
import ru.elementcraft.commons.__libraries__.org.apache.http.util.CharArrayBuffer;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpRequestFactory;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpMessage;

@Deprecated
public class HttpRequestParser extends AbstractMessageParser<HttpMessage>
{
    private final HttpRequestFactory requestFactory;
    private final CharArrayBuffer lineBuf;
    
    public HttpRequestParser(final SessionInputBuffer buffer, final LineParser parser, final HttpRequestFactory requestFactory, final HttpParams params) {
        super(buffer, parser, params);
        this.requestFactory = Args.notNull(requestFactory, "Request factory");
        this.lineBuf = new CharArrayBuffer(128);
    }
    
    @Override
    protected HttpMessage parseHead(final SessionInputBuffer sessionBuffer) throws IOException, HttpException, ParseException {
        this.lineBuf.clear();
        final int readLen = sessionBuffer.readLine(this.lineBuf);
        if (readLen == -1) {
            throw new ConnectionClosedException("Client closed connection");
        }
        final ParserCursor cursor = new ParserCursor(0, this.lineBuf.length());
        final RequestLine requestline = this.lineParser.parseRequestLine(this.lineBuf, cursor);
        return this.requestFactory.newHttpRequest(requestline);
    }
}
