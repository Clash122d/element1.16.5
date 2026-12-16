// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.cookie;

import java.util.function.Predicate;
import java.util.List;
import io.netty.handler.codec.http.cookie.Cookie;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Counted;

public interface CookieStore extends Counted
{
    void add(final Uri p0, final Cookie p1);
    
    List<Cookie> get(final Uri p0);
    
    List<Cookie> getAll();
    
    boolean remove(final Predicate<Cookie> p0);
    
    boolean clear();
    
    void evictExpired();
}
