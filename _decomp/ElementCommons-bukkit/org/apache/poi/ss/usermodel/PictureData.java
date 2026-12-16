// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.usermodel;

public interface PictureData
{
    byte[] getData();
    
    String suggestFileExtension();
    
    String getMimeType();
    
    int getPictureType();
}
