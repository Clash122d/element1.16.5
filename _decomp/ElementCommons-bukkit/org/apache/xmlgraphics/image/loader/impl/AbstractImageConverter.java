// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.image.loader.Image;
import org.apache.xmlgraphics.image.loader.spi.ImageConverter;

public abstract class AbstractImageConverter implements ImageConverter
{
    protected void checkSourceFlavor(final Image img) {
        if (!this.getSourceFlavor().equals(img.getFlavor())) {
            throw new IllegalArgumentException("Incompatible image: " + img);
        }
    }
    
    @Override
    public int getConversionPenalty() {
        return 10;
    }
}
