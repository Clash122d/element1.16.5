// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.entity.mime.content;

public interface ContentDescriptor
{
    String getMimeType();
    
    String getMediaType();
    
    String getSubType();
    
    String getCharset();
    
    String getTransferEncoding();
    
    long getContentLength();
}
