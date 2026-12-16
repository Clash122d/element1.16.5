// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.io;

import ru.elementcraft.commons.__libraries__.org.apache.http.HttpMessage;

public interface HttpMessageWriterFactory<T extends HttpMessage>
{
    HttpMessageWriter<T> create(final SessionOutputBuffer p0);
}
