// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import java.awt.Color;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.awt.color.ICC_Profile;
import org.apache.pdfbox.pdmodel.graphics.color.PDICCBased;
import java.awt.color.ICC_ColorSpace;

public class RGBtoCMYKColorMapper extends PdfBoxGraphics2DColorMapper
{
    ICC_ColorSpace icc_colorspace;
    PDICCBased pdProfile;
    
    public RGBtoCMYKColorMapper(final ICC_Profile icc_profile, final PDDocument document) throws IOException {
        this.icc_colorspace = new ICC_ColorSpace(icc_profile);
        this.pdProfile = new PDICCBased(document);
        final OutputStream outputStream = this.pdProfile.getPDStream().createOutputStream(COSName.FLATE_DECODE);
        outputStream.write(icc_profile.getData());
        outputStream.close();
        this.pdProfile.getPDStream().getCOSObject().setInt(COSName.N, 4);
        this.pdProfile.getPDStream().getCOSObject().setItem(COSName.ALTERNATE, COSName.DEVICECMYK);
    }
    
    @Override
    public PDColor mapColor(final PDPageContentStream contentStream, final Color rgbColor) {
        final int r = rgbColor.getRed();
        final int g = rgbColor.getGreen();
        final int b = rgbColor.getBlue();
        final int[] rgbInts = { r, g, b };
        final float[] rgbFoats = rgbIntToFloat(rgbInts);
        final float[] cmykFloats = this.icc_colorspace.fromRGB(rgbFoats);
        final PDColor cmykColor = new PDColor(cmykFloats, this.pdProfile);
        return cmykColor;
    }
    
    public static float[] rgbIntToFloat(final int[] rgbInts) {
        final float red = rgbInts[0] / 255.0f;
        final float green = rgbInts[1] / 255.0f;
        final float blue = rgbInts[2] / 255.0f;
        final float[] rgbFloats = { red, green, blue };
        return rgbFloats;
    }
}
