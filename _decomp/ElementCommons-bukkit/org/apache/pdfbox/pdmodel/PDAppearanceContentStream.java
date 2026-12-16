// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.graphics.image.PDInlineImage;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.util.Matrix;
import java.awt.Color;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.state.RenderingMode;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import java.io.Closeable;

public final class PDAppearanceContentStream extends PDAbstractContentStream implements Closeable
{
    public PDAppearanceContentStream(final PDAppearanceStream appearance) throws IOException {
        this(appearance, appearance.getStream().createOutputStream());
    }
    
    public PDAppearanceContentStream(final PDAppearanceStream appearance, final boolean compress) throws IOException {
        this(appearance, appearance.getStream().createOutputStream(compress ? COSName.FLATE_DECODE : null));
    }
    
    public PDAppearanceContentStream(final PDAppearanceStream appearance, final OutputStream outputStream) {
        super(null, outputStream, appearance.getResources());
    }
    
    public boolean setStrokingColorOnDemand(final PDColor color) throws IOException {
        if (color != null) {
            final float[] components = color.getComponents();
            if (components.length > 0) {
                this.setStrokingColor(components);
                return true;
            }
        }
        return false;
    }
    
    public void setStrokingColor(final float[] components) throws IOException {
        for (final float value : components) {
            this.writeOperand(value);
        }
        final int numComponents = components.length;
        switch (numComponents) {
            case 1: {
                this.writeOperator("G");
                break;
            }
            case 3: {
                this.writeOperator("RG");
                break;
            }
            case 4: {
                this.writeOperator("K");
                break;
            }
        }
    }
    
    public boolean setNonStrokingColorOnDemand(final PDColor color) throws IOException {
        if (color != null) {
            final float[] components = color.getComponents();
            if (components.length > 0) {
                this.setNonStrokingColor(components);
                return true;
            }
        }
        return false;
    }
    
    public void setNonStrokingColor(final float[] components) throws IOException {
        for (final float value : components) {
            this.writeOperand(value);
        }
        final int numComponents = components.length;
        switch (numComponents) {
            case 1: {
                this.writeOperator("g");
                break;
            }
            case 3: {
                this.writeOperator("rg");
                break;
            }
            case 4: {
                this.writeOperator("k");
                break;
            }
        }
    }
    
    public void setBorderLine(final float lineWidth, final PDBorderStyleDictionary bs, final COSArray border) throws IOException {
        if (bs != null && bs.getCOSObject().containsKey(COSName.D) && bs.getStyle().equals("D")) {
            this.setLineDashPattern(bs.getDashStyle().getDashArray(), 0.0f);
        }
        else if (bs == null && border.size() > 3 && border.getObject(3) instanceof COSArray) {
            this.setLineDashPattern(((COSArray)border.getObject(3)).toFloatArray(), 0.0f);
        }
        this.setLineWidthOnDemand(lineWidth);
    }
    
    public void setLineWidthOnDemand(final float lineWidth) throws IOException {
        if (Math.abs(lineWidth - 1.0f) >= 1.0E-6) {
            this.setLineWidth(lineWidth);
        }
    }
    
    public void drawShape(final float lineWidth, final boolean hasStroke, final boolean hasFill) throws IOException {
        boolean resolvedHasStroke = hasStroke;
        if (lineWidth < 1.0E-6) {
            resolvedHasStroke = false;
        }
        if (hasFill && resolvedHasStroke) {
            this.fillAndStroke();
        }
        else if (resolvedHasStroke) {
            this.stroke();
        }
        else if (hasFill) {
            this.fill();
        }
        else {
            this.writeOperator("n");
        }
    }
}
