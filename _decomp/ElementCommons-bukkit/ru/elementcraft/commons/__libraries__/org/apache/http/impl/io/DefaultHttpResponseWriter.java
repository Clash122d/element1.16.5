// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.io;

import ru.elementcraft.commons.__libraries__.org.apache.http.HttpMessage;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.message.LineFormatter;
import ru.elementcraft.commons.__libraries__.org.apache.http.io.SessionOutputBuffer;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;

public class DefaultHttpResponseWriter extends AbstractMessageWriter<HttpResponse>
{
    public DefaultHttpResponseWriter(final SessionOutputBuffer buffer, final LineFormatter formatter) {
        super(buffer, formatter);
    }
    
    public DefaultHttpResponseWriter(final SessionOutputBuffer buffer) {
        super(buffer, null);
    }
    
    @Override
    protected void writeHeadLine(final HttpResponse message) throws IOException {
        this.lineFormatter.formatStatusLine(this.lineBuf, message.getStatusLine());
        this.sessionBuffer.writeLine(this.lineBuf);
    }
}
