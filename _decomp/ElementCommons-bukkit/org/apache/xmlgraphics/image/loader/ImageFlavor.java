// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader;

public class ImageFlavor
{
    public static final ImageFlavor RENDERED_IMAGE;
    public static final ImageFlavor BUFFERED_IMAGE;
    private static final ImageFlavor DOM;
    public static final ImageFlavor XML_DOM;
    public static final ImageFlavor RAW;
    public static final ImageFlavor RAW_PNG;
    public static final ImageFlavor RAW_JPEG;
    public static final ImageFlavor RAW_TIFF;
    public static final ImageFlavor RAW_EMF;
    public static final ImageFlavor RAW_EPS;
    public static final ImageFlavor RAW_LZW;
    public static final ImageFlavor RAW_CCITTFAX;
    public static final ImageFlavor GRAPHICS2D;
    private String name;
    
    public ImageFlavor(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getMimeType() {
        return null;
    }
    
    public String getNamespace() {
        return null;
    }
    
    public boolean isCompatible(final ImageFlavor flavor) {
        return this.equals(flavor);
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = 31 * result + ((this.name == null) ? 0 : this.name.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final ImageFlavor other = (ImageFlavor)obj;
        if (this.name == null) {
            if (other.name != null) {
                return false;
            }
        }
        else if (!this.name.equals(other.name)) {
            return false;
        }
        return true;
    }
    
    @Override
    public String toString() {
        return this.getName();
    }
    
    static {
        RENDERED_IMAGE = new ImageFlavor("RenderedImage");
        BUFFERED_IMAGE = new SimpleRefinedImageFlavor(ImageFlavor.RENDERED_IMAGE, "BufferedImage");
        DOM = new ImageFlavor("DOM");
        XML_DOM = new MimeEnabledImageFlavor(ImageFlavor.DOM, "text/xml");
        RAW = new ImageFlavor("Raw");
        RAW_PNG = new MimeEnabledImageFlavor(ImageFlavor.RAW, "image/png");
        RAW_JPEG = new MimeEnabledImageFlavor(ImageFlavor.RAW, "image/jpeg");
        RAW_TIFF = new MimeEnabledImageFlavor(ImageFlavor.RAW, "image/tiff");
        RAW_EMF = new MimeEnabledImageFlavor(ImageFlavor.RAW, "image/x-emf");
        RAW_EPS = new MimeEnabledImageFlavor(ImageFlavor.RAW, "application/postscript");
        RAW_LZW = new ImageFlavor("RawLZW");
        RAW_CCITTFAX = new ImageFlavor("RawCCITTFax");
        GRAPHICS2D = new ImageFlavor("Graphics2DImage");
    }
}
