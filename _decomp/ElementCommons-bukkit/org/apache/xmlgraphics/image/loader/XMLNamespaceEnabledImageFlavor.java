// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader;

public class XMLNamespaceEnabledImageFlavor extends RefinedImageFlavor
{
    public static final ImageFlavor SVG_DOM;
    private String namespace;
    
    public XMLNamespaceEnabledImageFlavor(final ImageFlavor parentFlavor, final String namespace) {
        super(parentFlavor.getName() + ";namespace=" + namespace, parentFlavor);
        this.namespace = namespace;
    }
    
    @Override
    public String getNamespace() {
        return this.namespace;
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
        final XMLNamespaceEnabledImageFlavor that = (XMLNamespaceEnabledImageFlavor)o;
        if (this.namespace != null) {
            if (this.namespace.equals(that.namespace)) {
                return true;
            }
        }
        else if (that.namespace == null) {
            return true;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + ((this.namespace != null) ? this.namespace.hashCode() : 0);
        return result;
    }
    
    static {
        SVG_DOM = new XMLNamespaceEnabledImageFlavor(ImageFlavor.XML_DOM, "http://www.w3.org/2000/svg");
    }
}
