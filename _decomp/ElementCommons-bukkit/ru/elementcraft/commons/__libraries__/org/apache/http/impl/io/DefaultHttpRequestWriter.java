// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.io;

import ru.elementcraft.commons.__libraries__.org.apache.http.HttpMessage;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.message.LineFormatter;
import ru.elementcraft.commons.__libraries__.org.apache.http.io.SessionOutputBuffer;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpRequest;

public class DefaultHttpRequestWriter extends AbstractMessageWriter<HttpRequest>
{
    public DefaultHttpRequestWriter(final SessionOutputBuffer buffer, final LineFormatter formatter) {
        super(buffer, formatter);
    }
    
    public DefaultHttpRequestWriter(final SessionOutputBuffer buffer) {
        this(buffer, null);
    }
    
    @Override
    protected void writeHeadLine(final HttpRequest message) throws IOException {
        this.lineFormatter.formatRequestLine(this.lineBuf, message.getRequestLine());
        this.sessionBuffer.writeLine(this.lineBuf);
    }
}
