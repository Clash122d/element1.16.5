// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Param;
import java.util.List;
import java.nio.charset.Charset;

public interface Part
{
    String getName();
    
    String getContentType();
    
    Charset getCharset();
    
    String getTransferEncoding();
    
    String getContentId();
    
    String getDispositionType();
    
    List<Param> getCustomHeaders();
}
