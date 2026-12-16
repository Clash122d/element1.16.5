// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.cookie;

import ru.elementcraft.commons.__libraries__.org.apache.http.cookie.MalformedCookieException;
import ru.elementcraft.commons.__libraries__.org.apache.http.cookie.CookieOrigin;
import ru.elementcraft.commons.__libraries__.org.apache.http.cookie.Cookie;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.ThreadingBehavior;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.Contract;
import ru.elementcraft.commons.__libraries__.org.apache.http.cookie.CookieAttributeHandler;

@Contract(threading = ThreadingBehavior.IMMUTABLE)
public abstract class AbstractCookieAttributeHandler implements CookieAttributeHandler
{
    @Override
    public void validate(final Cookie cookie, final CookieOrigin origin) throws MalformedCookieException {
    }
    
    @Override
    public boolean match(final Cookie cookie, final CookieOrigin origin) {
        return true;
    }
}
