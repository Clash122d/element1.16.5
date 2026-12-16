// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.tiff;

import java.awt.image.ColorModel;

enum ExtraSamplesType
{
    UNSPECIFIED(0), 
    ASSOCIATED_ALPHA(1), 
    UNASSOCIATED_ALPHA(2);
    
    private final int typeValue;
    
    private ExtraSamplesType(final int value) {
        this.typeValue = value;
    }
    
    static ExtraSamplesType getValue(final ColorModel colorModel, final int numExtraSamples) {
        if (numExtraSamples == 1 && colorModel.hasAlpha()) {
            return colorModel.isAlphaPremultiplied() ? ExtraSamplesType.ASSOCIATED_ALPHA : ExtraSamplesType.UNASSOCIATED_ALPHA;
        }
        return ExtraSamplesType.UNSPECIFIED;
    }
    
    int getValue() {
        return this.typeValue;
    }
}
