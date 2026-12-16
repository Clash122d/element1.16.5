// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client.methods;

import ru.elementcraft.commons.__libraries__.org.apache.http.HeaderElement;
import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import ru.elementcraft.commons.__libraries__.org.apache.http.HeaderIterator;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.apache.http.util.Args;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;
import java.net.URI;

public class HttpOptions extends HttpRequestBase
{
    public static final String METHOD_NAME = "OPTIONS";
    
    public HttpOptions() {
    }
    
    public HttpOptions(final URI uri) {
        this.setURI(uri);
    }
    
    public HttpOptions(final String uri) {
        this.setURI(URI.create(uri));
    }
    
    @Override
    public String getMethod() {
        return "OPTIONS";
    }
    
    public Set<String> getAllowedMethods(final HttpResponse response) {
        Args.notNull(response, "HTTP response");
        final HeaderIterator it = response.headerIterator("Allow");
        final Set<String> methods = new HashSet<String>();
        while (it.hasNext()) {
            final Header header = it.nextHeader();
            final HeaderElement[] arr$;
            final HeaderElement[] elements = arr$ = header.getElements();
            for (final HeaderElement element : arr$) {
                methods.add(element.getName());
            }
        }
        return methods;
    }
}
