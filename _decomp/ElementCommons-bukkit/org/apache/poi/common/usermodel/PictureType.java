// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.common.usermodel;

import org.apache.poi.poifs.filesystem.FileMagic;

public enum PictureType
{
    EMF("image/x-emf", ".emf"), 
    WMF("image/x-wmf", ".wmf"), 
    PICT("image/pict", ".pict"), 
    JPEG("image/jpeg", ".jpg"), 
    PNG("image/png", ".png"), 
    DIB("image/dib", ".dib"), 
    GIF("image/gif", ".gif"), 
    TIFF("image/tiff", ".tif"), 
    EPS("image/x-eps", ".eps"), 
    BMP("image/x-ms-bmp", ".bmp"), 
    WPG("image/x-wpg", ".wpg"), 
    WDP("image/vnd.ms-photo", ".wdp"), 
    SVG("image/svg+xml", ".svg"), 
    UNKNOWN("", ".dat"), 
    ERROR("", ".dat"), 
    CMYKJPEG("image/jpeg", ".jpg"), 
    CLIENT("", ".dat");
    
    public final String contentType;
    public final String extension;
    
    private PictureType(final String contentType, final String extension) {
        this.contentType = contentType;
        this.extension = extension;
    }
    
    public String getContentType() {
        return this.contentType;
    }
    
    public String getExtension() {
        return this.extension;
    }
    
    public static PictureType valueOf(final FileMagic fm) {
        switch (fm) {
            case BMP: {
                return PictureType.BMP;
            }
            case GIF: {
                return PictureType.GIF;
            }
            case JPEG: {
                return PictureType.JPEG;
            }
            case PNG: {
                return PictureType.PNG;
            }
            case XML: {
                return PictureType.SVG;
            }
            case WMF: {
                return PictureType.WMF;
            }
            case EMF: {
                return PictureType.EMF;
            }
            case TIFF: {
                return PictureType.TIFF;
            }
            default: {
                return PictureType.UNKNOWN;
            }
        }
    }
}
