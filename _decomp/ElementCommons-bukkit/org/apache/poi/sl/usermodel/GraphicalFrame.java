// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.usermodel;

public interface GraphicalFrame<S extends Shape<S, P>, P extends TextParagraph<S, P, ? extends TextRun>> extends Shape<S, P>, PlaceableShape<S, P>
{
    PictureShape<S, P> getFallbackPicture();
}
