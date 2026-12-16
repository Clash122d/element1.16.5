// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader;

public class MimeEnabledImageFlavor extends RefinedImageFlavor
{
    private String mime;
    
    public MimeEnabledImageFlavor(final ImageFlavor parentFlavor, final String mime) {
        super(mime + ";" + parentFlavor.getName(), parentFlavor);
        this.mime = mime;
    }
    
    @Override
    public String getMimeType() {
        return this.mime;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final MimeEnabledImageFlavor that = (MimeEnabledImageFlavor)o;
        if (this.mime != null) {
            if (this.mime.equals(that.mime)) {
                return true;
            }
        }
        else if (that.mime == null) {
            return true;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + ((this.mime != null) ? this.mime.hashCode() : 0);
        return result;
    }
}
