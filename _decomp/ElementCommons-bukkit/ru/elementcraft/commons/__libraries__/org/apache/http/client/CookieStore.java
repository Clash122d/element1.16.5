// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client;

import java.util.Date;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.http.cookie.Cookie;

public interface CookieStore
{
    void addCookie(final Cookie p0);
    
    List<Cookie> getCookies();
    
    boolean clearExpired(final Date p0);
    
    void clear();
}
