// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader;

import java.util.HashMap;
import java.util.Map;

public class ImageInfo
{
    public static final Object ORIGINAL_IMAGE;
    public static final Object HAS_MORE_IMAGES;
    private String originalURI;
    private String mimeType;
    private ImageSize size;
    private Map customObjects;
    
    public ImageInfo(final String originalURI, final String mimeType) {
        this.customObjects = new HashMap();
        this.originalURI = originalURI;
        this.mimeType = mimeType;
    }
    
    public String getOriginalURI() {
        return this.originalURI;
    }
    
    public String getMimeType() {
        return this.mimeType;
    }
    
    public ImageSize getSize() {
        return this.size;
    }
    
    public void setSize(final ImageSize size) {
        this.size = size;
    }
    
    public Map getCustomObjects() {
        return this.customObjects;
    }
    
    public Image getOriginalImage() {
        return this.customObjects.get(ImageInfo.ORIGINAL_IMAGE);
    }
    
    @Override
    public String toString() {
        return this.getOriginalURI() + " (" + this.getMimeType() + ")";
    }
    
    static {
        ORIGINAL_IMAGE = Image.class;
        HAS_MORE_IMAGES = "HAS_MORE_IMAGES";
    }
}
