// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.io;

import ru.elementcraft.commons.__libraries__.org.apache.http.HttpException;
import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import ru.elementcraft.commons.__libraries__.org.apache.http.HeaderIterator;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.message.BasicLineFormatter;
import ru.elementcraft.commons.__libraries__.org.apache.http.util.Args;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpParams;
import ru.elementcraft.commons.__libraries__.org.apache.http.message.LineFormatter;
import ru.elementcraft.commons.__libraries__.org.apache.http.util.CharArrayBuffer;
import ru.elementcraft.commons.__libraries__.org.apache.http.io.SessionOutputBuffer;
import ru.elementcraft.commons.__libraries__.org.apache.http.io.HttpMessageWriter;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpMessage;

public abstract class AbstractMessageWriter<T extends HttpMessage> implements HttpMessageWriter<T>
{
    protected final SessionOutputBuffer sessionBuffer;
    protected final CharArrayBuffer lineBuf;
    protected final LineFormatter lineFormatter;
    
    @Deprecated
    public AbstractMessageWriter(final SessionOutputBuffer buffer, final LineFormatter formatter, final HttpParams params) {
        Args.notNull(buffer, "Session input buffer");
        this.sessionBuffer = buffer;
        this.lineBuf = new CharArrayBuffer(128);
        this.lineFormatter = ((formatter != null) ? formatter : BasicLineFormatter.INSTANCE);
    }
    
    public AbstractMessageWriter(final SessionOutputBuffer buffer, final LineFormatter formatter) {
        this.sessionBuffer = Args.notNull(buffer, "Session input buffer");
        this.lineFormatter = ((formatter != null) ? formatter : BasicLineFormatter.INSTANCE);
        this.lineBuf = new CharArrayBuffer(128);
    }
    
    protected abstract void writeHeadLine(final T p0) throws IOException;
    
    @Override
    public void write(final T message) throws IOException, HttpException {
        Args.notNull(message, "HTTP message");
        this.writeHeadLine(message);
        final HeaderIterator it = message.headerIterator();
        while (it.hasNext()) {
            final Header header = it.nextHeader();
            this.sessionBuffer.writeLine(this.lineFormatter.formatHeader(this.lineBuf, header));
        }
        this.lineBuf.clear();
        this.sessionBuffer.writeLine(this.lineBuf);
    }
}
