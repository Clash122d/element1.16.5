// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http.content;

import de.Keyle.MyPet.util.nanohttpd.protocols.http.response.Response;
import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;

public class CookieHandler implements Iterable<String>
{
    private final HashMap<String, String> cookies;
    private final ArrayList<Cookie> queue;
    
    public CookieHandler(final Map<String, String> httpHeaders) {
        this.cookies = new HashMap<String, String>();
        this.queue = new ArrayList<Cookie>();
        final String raw = httpHeaders.get("cookie");
        if (raw != null) {
            final String[] arr$;
            final String[] tokens = arr$ = raw.split(";");
            for (final String token : arr$) {
                final String[] data = token.trim().split("=");
                if (data.length == 2) {
                    this.cookies.put(data[0], data[1]);
                }
            }
        }
    }
    
    public void delete(final String name) {
        this.set(name, "-delete-", -30);
    }
    
    @Override
    public Iterator<String> iterator() {
        return this.cookies.keySet().iterator();
    }
    
    public String read(final String name) {
        return this.cookies.get(name);
    }
    
    public void set(final Cookie cookie) {
        this.queue.add(cookie);
    }
    
    public void set(final String name, final String value, final int expires) {
        this.queue.add(new Cookie(name, value, Cookie.getHTTPTime(expires)));
    }
    
    public void unloadQueue(final Response response) {
        for (final Cookie cookie : this.queue) {
            response.addCookieHeader(cookie.getHTTPHeader());
        }
    }
}
