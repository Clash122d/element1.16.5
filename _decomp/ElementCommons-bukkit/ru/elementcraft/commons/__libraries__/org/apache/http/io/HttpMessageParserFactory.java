// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.io;

import ru.elementcraft.commons.__libraries__.org.apache.http.config.MessageConstraints;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpMessage;

public interface HttpMessageParserFactory<T extends HttpMessage>
{
    HttpMessageParser<T> create(final SessionInputBuffer p0, final MessageConstraints p1);
}
