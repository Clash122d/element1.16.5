// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import java.awt.Color;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public interface IPdfBoxGraphics2DColorMapper
{
    PDColor mapColor(final PDPageContentStream p0, final Color p1);
}
