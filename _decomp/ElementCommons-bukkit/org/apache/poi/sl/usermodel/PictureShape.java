// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.usermodel;

import java.awt.Insets;

public interface PictureShape<S extends Shape<S, P>, P extends TextParagraph<S, P, ? extends TextRun>> extends SimpleShape<S, P>
{
    PictureData getPictureData();
    
    default PictureData getAlternativePictureData() {
        return null;
    }
    
    Insets getClipping();
}
