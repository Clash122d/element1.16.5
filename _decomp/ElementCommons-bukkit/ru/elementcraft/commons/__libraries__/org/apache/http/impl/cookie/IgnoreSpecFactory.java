// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.cookie;

import ru.elementcraft.commons.__libraries__.org.apache.http.protocol.HttpContext;
import ru.elementcraft.commons.__libraries__.org.apache.http.cookie.CookieSpec;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpParams;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.ThreadingBehavior;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.Contract;
import ru.elementcraft.commons.__libraries__.org.apache.http.cookie.CookieSpecProvider;
import ru.elementcraft.commons.__libraries__.org.apache.http.cookie.CookieSpecFactory;

@Deprecated
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class IgnoreSpecFactory implements CookieSpecFactory, CookieSpecProvider
{
    @Override
    public CookieSpec newInstance(final HttpParams params) {
        return new IgnoreSpec();
    }
    
    @Override
    public CookieSpec create(final HttpContext context) {
        return new IgnoreSpec();
    }
}
