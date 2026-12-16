// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import java.text.AttributedCharacterIterator;

public class PdfBoxGraphics2DFontTextForcedDrawer extends PdfBoxGraphics2DFontTextDrawerDefaultFonts
{
    @Override
    public boolean canDrawText(final AttributedCharacterIterator iterator, final IPdfBoxGraphics2DFontTextDrawer.IFontTextDrawerEnv env) {
        return true;
    }
}
