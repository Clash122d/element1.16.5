// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.util;

import java.awt.image.SampleModel;
import java.awt.image.ColorModel;
import java.awt.image.PixelInterleavedSampleModel;
import com.twelvemonkeys.imageio.color.Int16ComponentColorModel;
import java.awt.color.ColorSpace;
import javax.imageio.ImageTypeSpecifier;

final class Int16ImageTypeSpecifier extends ImageTypeSpecifier
{
    Int16ImageTypeSpecifier(final ColorSpace colorSpace, final int[] bandOffsets, final boolean b, final boolean b2) {
        super(new Int16ComponentColorModel(colorSpace, b, b2), new PixelInterleavedSampleModel(2, 1, 1, colorSpace.getNumComponents() + (b ? 1 : 0), colorSpace.getNumComponents() + (b ? 1 : 0), bandOffsets));
    }
}
