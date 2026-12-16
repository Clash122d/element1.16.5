// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.conn;

import ru.elementcraft.commons.__libraries__.org.apache.http.io.HttpMessageParser;
import ru.elementcraft.commons.__libraries__.org.apache.http.config.MessageConstraints;
import ru.elementcraft.commons.__libraries__.org.apache.http.io.SessionInputBuffer;
import ru.elementcraft.commons.__libraries__.org.apache.http.impl.DefaultHttpResponseFactory;
import ru.elementcraft.commons.__libraries__.org.apache.http.message.BasicLineParser;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponseFactory;
import ru.elementcraft.commons.__libraries__.org.apache.http.message.LineParser;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.ThreadingBehavior;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.Contract;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.apache.http.io.HttpMessageParserFactory;

@Contract(threading = ThreadingBehavior.IMMUTABLE_CONDITIONAL)
public class DefaultHttpResponseParserFactory implements HttpMessageParserFactory<HttpResponse>
{
    public static final DefaultHttpResponseParserFactory INSTANCE;
    private final LineParser lineParser;
    private final HttpResponseFactory responseFactory;
    
    public DefaultHttpResponseParserFactory(final LineParser lineParser, final HttpResponseFactory responseFactory) {
        this.lineParser = ((lineParser != null) ? lineParser : BasicLineParser.INSTANCE);
        this.responseFactory = ((responseFactory != null) ? responseFactory : DefaultHttpResponseFactory.INSTANCE);
    }
    
    public DefaultHttpResponseParserFactory(final HttpResponseFactory responseFactory) {
        this(null, responseFactory);
    }
    
    public DefaultHttpResponseParserFactory() {
        this(null, null);
    }
    
    @Override
    public HttpMessageParser<HttpResponse> create(final SessionInputBuffer buffer, final MessageConstraints constraints) {
        return new DefaultHttpResponseParser(buffer, this.lineParser, this.responseFactory, constraints);
    }
    
    static {
        INSTANCE = new DefaultHttpResponseParserFactory();
    }
}
