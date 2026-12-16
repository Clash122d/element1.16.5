// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import java.io.File;
import java.util.Map;
import java.io.IOException;

public interface TransportClient
{
    ClientResponse post(final String p0, final String p1) throws IOException;
    
    ClientResponse post(final String p0, final Map<String, File> p1) throws IOException;
    
    ClientResponse post(final String p0, final String p1, final String p2) throws IOException;
    
    ClientResponse post(final String p0) throws IOException;
    
    ClientResponse post(final String p0, final String p1, final Header[] p2) throws IOException;
    
    ClientResponse get(final String p0) throws IOException;
    
    ClientResponse get(final String p0, final String p1) throws IOException;
    
    ClientResponse get(final String p0, final Header[] p1) throws IOException;
    
    ClientResponse delete(final String p0) throws IOException;
    
    ClientResponse delete(final String p0, final String p1) throws IOException;
    
    ClientResponse delete(final String p0, final String p1, final String p2) throws IOException;
    
    ClientResponse delete(final String p0, final String p1, final Header[] p2) throws IOException;
}
