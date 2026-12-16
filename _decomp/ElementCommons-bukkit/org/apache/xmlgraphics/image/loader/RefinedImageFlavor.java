// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader;

public abstract class RefinedImageFlavor extends ImageFlavor
{
    private ImageFlavor parentFlavor;
    
    protected RefinedImageFlavor(final ImageFlavor parentFlavor) {
        this(parentFlavor.getName(), parentFlavor);
    }
    
    protected RefinedImageFlavor(final String name, final ImageFlavor parentFlavor) {
        super(name);
        this.parentFlavor = parentFlavor;
    }
    
    public ImageFlavor getParentFlavor() {
        return this.parentFlavor;
    }
    
    @Override
    public String getMimeType() {
        return this.parentFlavor.getMimeType();
    }
    
    @Override
    public String getNamespace() {
        return this.parentFlavor.getNamespace();
    }
    
    @Override
    public boolean isCompatible(final ImageFlavor flavor) {
        return this.getParentFlavor().isCompatible(flavor) || super.isCompatible(flavor);
    }
}
