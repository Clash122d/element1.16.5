// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.awt.FontFormatException;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.font.PDFont;
import java.awt.Font;

public class PdfBoxGraphics2DFontTextDrawerDefaultFonts extends PdfBoxGraphics2DFontTextDrawer
{
    @Override
    protected PDFont mapFont(final Font font, final IPdfBoxGraphics2DFontTextDrawer.IFontTextDrawerEnv env) throws IOException, FontFormatException {
        PDFont pdFont = mapDefaultFonts(font);
        if (pdFont != null) {
            return pdFont;
        }
        pdFont = super.mapFont(font, env);
        if (pdFont != null) {
            return pdFont;
        }
        return chooseMatchingHelvetica(font);
    }
    
    public static PDFont mapDefaultFonts(final Font font) {
        if (fontNameEqualsAnyOf(font, "SansSerif", "Dialog", "DialogInput", "Arial", "Helvetica")) {
            return chooseMatchingHelvetica(font);
        }
        if (fontNameEqualsAnyOf(font, "Monospaced", "courier", "courier new")) {
            return chooseMatchingCourier(font);
        }
        if (fontNameEqualsAnyOf(font, "Serif", "Times", "Times New Roman", "Times Roman")) {
            return chooseMatchingTimes(font);
        }
        if (fontNameEqualsAnyOf(font, "Symbol")) {
            return PDType1Font.SYMBOL;
        }
        if (fontNameEqualsAnyOf(font, "ZapfDingbats", "Dingbats")) {
            return PDType1Font.ZAPF_DINGBATS;
        }
        return null;
    }
    
    private static boolean fontNameEqualsAnyOf(final Font font, final String... names) {
        final String name = font.getName();
        for (final String fontName : names) {
            if (fontName.equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }
    
    public static PDFont chooseMatchingTimes(final Font font) {
        if ((font.getStyle() & 0x3) == 0x3) {
            return PDType1Font.TIMES_BOLD_ITALIC;
        }
        if ((font.getStyle() & 0x2) == 0x2) {
            return PDType1Font.TIMES_ITALIC;
        }
        if ((font.getStyle() & 0x1) == 0x1) {
            return PDType1Font.TIMES_BOLD;
        }
        return PDType1Font.TIMES_ROMAN;
    }
    
    public static PDFont chooseMatchingCourier(final Font font) {
        if ((font.getStyle() & 0x3) == 0x3) {
            return PDType1Font.COURIER_BOLD_OBLIQUE;
        }
        if ((font.getStyle() & 0x2) == 0x2) {
            return PDType1Font.COURIER_OBLIQUE;
        }
        if ((font.getStyle() & 0x1) == 0x1) {
            return PDType1Font.COURIER_BOLD;
        }
        return PDType1Font.COURIER;
    }
    
    public static PDFont chooseMatchingHelvetica(final Font font) {
        if ((font.getStyle() & 0x3) == 0x3) {
            return PDType1Font.HELVETICA_BOLD_OBLIQUE;
        }
        if ((font.getStyle() & 0x2) == 0x2) {
            return PDType1Font.HELVETICA_OBLIQUE;
        }
        if ((font.getStyle() & 0x1) == 0x1) {
            return PDType1Font.HELVETICA_BOLD;
        }
        return PDType1Font.HELVETICA;
    }
}
