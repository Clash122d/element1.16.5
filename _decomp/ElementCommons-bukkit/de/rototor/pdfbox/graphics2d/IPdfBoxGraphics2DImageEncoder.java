// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import java.awt.Image;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDDocument;

public interface IPdfBoxGraphics2DImageEncoder
{
    PDImageXObject encodeImage(final PDDocument p0, final PDPageContentStream p1, final Image p2);
}
