// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client.methods;

import java.net.URI;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpRequest;

public interface HttpUriRequest extends HttpRequest
{
    String getMethod();
    
    URI getURI();
    
    void abort() throws UnsupportedOperationException;
    
    boolean isAborted();
}
