// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.auth;

import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.auth.AuthScheme;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpParams;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.ThreadingBehavior;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.Contract;
import ru.elementcraft.commons.__libraries__.org.apache.http.auth.AuthSchemeProvider;
import ru.elementcraft.commons.__libraries__.org.apache.http.auth.AuthSchemeFactory;

@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class NTLMSchemeFactory implements AuthSchemeFactory, AuthSchemeProvider
{
    @Override
    public AuthScheme newInstance(final HttpParams params) {
        return new NTLMScheme();
    }
    
    @Override
    public AuthScheme create(final HttpContext context) {
        return new NTLMScheme();
    }
}
