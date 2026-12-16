// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import java.awt.Color;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PdfBoxGraphics2DColorMapper implements IPdfBoxGraphics2DColorMapper
{
    @Override
    public PDColor mapColor(final PDPageContentStream contentStream, final Color color) {
        if (color == null) {
            return new PDColor(new float[] { 1.0f, 1.0f, 1.0f }, PDDeviceRGB.INSTANCE);
        }
        if (color.getClass().getSimpleName().equals("CMYKColor")) {
            final float c = PdfBoxGraphics2DPaintApplier.getPropertyValue(color, "getCyan");
            final float m = PdfBoxGraphics2DPaintApplier.getPropertyValue(color, "getMagenta");
            final float y = PdfBoxGraphics2DPaintApplier.getPropertyValue(color, "getYellow");
            final float k = PdfBoxGraphics2DPaintApplier.getPropertyValue(color, "getBlack");
            return new PDColor(new float[] { c, m, y, k }, PDDeviceCMYK.INSTANCE);
        }
        if (color instanceof PdfBoxGraphics2DCMYKColor) {
            return ((PdfBoxGraphics2DCMYKColor)color).toPDColor();
        }
        final float[] components = { color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f };
        return new PDColor(components, PDDeviceRGB.INSTANCE);
    }
}
