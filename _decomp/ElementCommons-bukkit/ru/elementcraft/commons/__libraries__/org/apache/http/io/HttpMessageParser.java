// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.io;

import ru.elementcraft.commons.__libraries__.org.apache.http.HttpException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpMessage;

public interface HttpMessageParser<T extends HttpMessage>
{
    T parse() throws IOException, HttpException;
}
