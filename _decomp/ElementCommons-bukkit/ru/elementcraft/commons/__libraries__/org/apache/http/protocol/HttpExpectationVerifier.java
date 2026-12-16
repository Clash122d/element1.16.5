// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.protocol;

import ru.elementcraft.commons.__libraries__.org.apache.http.HttpException;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpRequest;

public interface HttpExpectationVerifier
{
    void verify(final HttpRequest p0, final HttpResponse p1, final HttpContext p2) throws HttpException;
}
