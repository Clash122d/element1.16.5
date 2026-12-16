// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.util;

import java.awt.image.BandedSampleModel;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.ColorModel;
import com.twelvemonkeys.imageio.color.UInt32ColorModel;
import java.awt.image.SampleModel;
import java.awt.color.ColorSpace;
import javax.imageio.ImageTypeSpecifier;

final class UInt32ImageTypeSpecifier extends ImageTypeSpecifier
{
    private UInt32ImageTypeSpecifier(final ColorSpace colorSpace, final boolean b, final boolean b2, final SampleModel sampleModel) {
        super(new UInt32ColorModel(colorSpace, b, b2), sampleModel);
    }
    
    static ImageTypeSpecifier createInterleaved(final ColorSpace colorSpace, final int[] bandOffsets, final boolean b, final boolean b2) {
        return new UInt32ImageTypeSpecifier(colorSpace, b, b2, new PixelInterleavedSampleModel(3, 1, 1, colorSpace.getNumComponents() + (b ? 1 : 0), colorSpace.getNumComponents() + (b ? 1 : 0), bandOffsets));
    }
    
    static ImageTypeSpecifier createBanded(final ColorSpace colorSpace, final int[] bankIndices, final int[] bandOffsets, final boolean b, final boolean b2) {
        return new UInt32ImageTypeSpecifier(colorSpace, b, b2, new BandedSampleModel(3, 1, 1, 1, bankIndices, bandOffsets));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof UInt32ImageTypeSpecifier)) {
            return false;
        }
        final UInt32ImageTypeSpecifier uInt32ImageTypeSpecifier = (UInt32ImageTypeSpecifier)o;
        return this.colorModel.equals(uInt32ImageTypeSpecifier.colorModel) && this.sampleModel.equals(uInt32ImageTypeSpecifier.sampleModel);
    }
}
