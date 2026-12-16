// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils.webpaste;

import java.net.URL;
import java.util.Map;

public interface PasteService
{
    String encodeData(final String p0);
    
    String encodeData(final Map<String, String> p0);
    
    URL getPostURL();
    
    String postData(final String p0, final URL p1) throws PasteFailedException;
    
    boolean supportsMultiFile();
}
