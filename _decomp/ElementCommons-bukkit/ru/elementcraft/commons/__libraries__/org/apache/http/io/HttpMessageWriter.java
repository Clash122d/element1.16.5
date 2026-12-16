// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.io;

import ru.elementcraft.commons.__libraries__.org.apache.http.HttpException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpMessage;

public interface HttpMessageWriter<T extends HttpMessage>
{
    void write(final T p0) throws IOException, HttpException;
}
