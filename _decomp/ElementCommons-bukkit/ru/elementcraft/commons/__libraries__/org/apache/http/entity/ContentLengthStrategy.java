// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.entity;

import ru.elementcraft.commons.__libraries__.org.apache.http.HttpException;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpMessage;

public interface ContentLengthStrategy
{
    public static final int IDENTITY = -1;
    public static final int CHUNKED = -2;
    
    long determineLength(final HttpMessage p0) throws HttpException;
}
