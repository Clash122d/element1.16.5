// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.auth;

import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;

public interface AuthSchemeProvider
{
    AuthScheme create(final HttpContext p0);
}
