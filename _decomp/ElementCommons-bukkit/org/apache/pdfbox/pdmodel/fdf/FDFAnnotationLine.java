// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import java.awt.Color;
import java.io.IOException;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationLine extends FDFAnnotation
{
    public static final String SUBTYPE = "Line";
    
    public FDFAnnotationLine() {
        this.annot.setName(COSName.SUBTYPE, "Line");
    }
    
    public FDFAnnotationLine(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationLine(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "Line");
        final String startCoords = element.getAttribute("start");
        if (startCoords == null || startCoords.isEmpty()) {
            throw new IOException("Error: missing attribute 'start'");
        }
        final String endCoords = element.getAttribute("end");
        if (endCoords == null || endCoords.isEmpty()) {
            throw new IOException("Error: missing attribute 'end'");
        }
        final String line = startCoords + "," + endCoords;
        final String[] lineValues = line.split(",");
        if (lineValues.length != 4) {
            throw new IOException("Error: wrong amount of line coordinates");
        }
        final float[] values = new float[4];
        for (int i = 0; i < 4; ++i) {
            values[i] = Float.parseFloat(lineValues[i]);
        }
        this.setLine(values);
        final String leaderLine = element.getAttribute("leaderLength");
        if (leaderLine != null && !leaderLine.isEmpty()) {
            this.setLeaderLength(Float.parseFloat(leaderLine));
        }
        final String leaderLineExtension = element.getAttribute("leaderExtend");
        if (leaderLineExtension != null && !leaderLineExtension.isEmpty()) {
            this.setLeaderExtend(Float.parseFloat(leaderLineExtension));
        }
        final String leaderLineOffset = element.getAttribute("leaderOffset");
        if (leaderLineOffset != null && !leaderLineOffset.isEmpty()) {
            this.setLeaderOffset(Float.parseFloat(leaderLineOffset));
        }
        final String startStyle = element.getAttribute("head");
        if (startStyle != null && !startStyle.isEmpty()) {
            this.setStartPointEndingStyle(startStyle);
        }
        final String endStyle = element.getAttribute("tail");
        if (endStyle != null && !endStyle.isEmpty()) {
            this.setEndPointEndingStyle(endStyle);
        }
        final String color = element.getAttribute("interior-color");
        if (color != null && color.length() == 7 && color.charAt(0) == '#') {
            final int colorValue = Integer.parseInt(color.substring(1, 7), 16);
            this.setInteriorColor(new Color(colorValue));
        }
        final String caption = element.getAttribute("caption");
        if (caption != null && !caption.isEmpty()) {
            this.setCaption("yes".equals(caption));
        }
        final String captionH = element.getAttribute("caption-offset-h");
        if (captionH != null && !captionH.isEmpty()) {
            this.setCaptionHorizontalOffset(Float.parseFloat(captionH));
        }
        final String captionV = element.getAttribute("caption-offset-v");
        if (captionV != null && !captionV.isEmpty()) {
            this.setCaptionVerticalOffset(Float.parseFloat(captionV));
        }
        final String captionStyle = element.getAttribute("caption-style");
        if (captionStyle != null && !captionStyle.isEmpty()) {
            this.setCaptionStyle(captionStyle);
        }
    }
    
    public void setLine(final float[] line) {
        final COSArray newLine = new COSArray();
        newLine.setFloatArray(line);
        this.annot.setItem(COSName.L, newLine);
    }
    
    public float[] getLine() {
        final COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.L);
        if (array != null) {
            return array.toFloatArray();
        }
        return null;
    }
    
    public void setStartPointEndingStyle(String style) {
        if (style == null) {
            style = "None";
        }
        COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.LE);
        if (array == null) {
            array = new COSArray();
            array.add(COSName.getPDFName(style));
            array.add(COSName.getPDFName("None"));
            this.annot.setItem(COSName.LE, array);
        }
        else {
            array.setName(0, style);
        }
    }
    
    public String getStartPointEndingStyle() {
        String retval = "None";
        final COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.LE);
        if (array != null) {
            retval = array.getName(0);
        }
        return retval;
    }
    
    public void setEndPointEndingStyle(String style) {
        if (style == null) {
            style = "None";
        }
        COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.LE);
        if (array == null) {
            array = new COSArray();
            array.add(COSName.getPDFName("None"));
            array.add(COSName.getPDFName(style));
            this.annot.setItem(COSName.LE, array);
        }
        else {
            array.setName(1, style);
        }
    }
    
    public String getEndPointEndingStyle() {
        String retval = "None";
        final COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.LE);
        if (array != null) {
            retval = array.getName(1);
        }
        return retval;
    }
    
    public void setInteriorColor(final Color color) {
        COSArray array = null;
        if (color != null) {
            final float[] colors = color.getRGBColorComponents(null);
            array = new COSArray();
            array.setFloatArray(colors);
        }
        this.annot.setItem(COSName.IC, array);
    }
    
    public Color getInteriorColor() {
        Color retval = null;
        final COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.IC);
        if (array != null) {
            final float[] rgb = array.toFloatArray();
            if (rgb.length >= 3) {
                retval = new Color(rgb[0], rgb[1], rgb[2]);
            }
        }
        return retval;
    }
    
    public void setCaption(final boolean cap) {
        this.annot.setBoolean(COSName.CAP, cap);
    }
    
    public boolean getCaption() {
        return this.annot.getBoolean(COSName.CAP, false);
    }
    
    public float getLeaderLength() {
        return this.annot.getFloat(COSName.LL);
    }
    
    public void setLeaderLength(final float leaderLength) {
        this.annot.setFloat(COSName.LL, leaderLength);
    }
    
    public float getLeaderExtend() {
        return this.annot.getFloat(COSName.LLE);
    }
    
    public void setLeaderExtend(final float leaderExtend) {
        this.annot.setFloat(COSName.LLE, leaderExtend);
    }
    
    public float getLeaderOffset() {
        return this.annot.getFloat(COSName.LLO);
    }
    
    public void setLeaderOffset(final float leaderOffset) {
        this.annot.setFloat(COSName.LLO, leaderOffset);
    }
    
    public String getCaptionStyle() {
        return this.annot.getString(COSName.CP);
    }
    
    public void setCaptionStyle(final String captionStyle) {
        this.annot.setString(COSName.CP, captionStyle);
    }
    
    public void setCaptionHorizontalOffset(final float offset) {
        COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.CO);
        if (array == null) {
            array = new COSArray();
            array.setFloatArray(new float[] { offset, 0.0f });
            this.annot.setItem(COSName.CO, array);
        }
        else {
            array.set(0, new COSFloat(offset));
        }
    }
    
    public float getCaptionHorizontalOffset() {
        float retval = 0.0f;
        final COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.CO);
        if (array != null) {
            retval = array.toFloatArray()[0];
        }
        return retval;
    }
    
    public void setCaptionVerticalOffset(final float offset) {
        COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.CO);
        if (array == null) {
            array = new COSArray();
            array.setFloatArray(new float[] { 0.0f, offset });
            this.annot.setItem(COSName.CO, array);
        }
        else {
            array.set(1, new COSFloat(offset));
        }
    }
    
    public float getCaptionVerticalOffset() {
        float retval = 0.0f;
        final COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.CO);
        if (array != null) {
            retval = array.toFloatArray()[1];
        }
        return retval;
    }
}
