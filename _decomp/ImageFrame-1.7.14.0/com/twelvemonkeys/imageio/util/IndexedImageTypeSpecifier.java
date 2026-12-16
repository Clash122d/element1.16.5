// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.util;

import java.util.Hashtable;
import java.awt.image.BufferedImage;
import com.twelvemonkeys.lang.Validate;
import java.awt.image.ColorModel;
import javax.imageio.ImageTypeSpecifier;

final class IndexedImageTypeSpecifier extends ImageTypeSpecifier
{
    IndexedImageTypeSpecifier(final ColorModel colorModel) {
        super(Validate.notNull(colorModel, "colorModel"), colorModel.createCompatibleSampleModel(1, 1));
    }
    
    @Override
    public BufferedImage createBufferedImage(final int w, final int h) {
        try {
            return new BufferedImage(this.colorModel, this.colorModel.createCompatibleWritableRaster(w, h), this.colorModel.isAlphaPremultiplied(), null);
        }
        catch (final NegativeArraySizeException ex) {
            throw new IllegalArgumentException("Array size > Integer.MAX_VALUE!");
        }
    }
}
