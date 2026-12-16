// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import java.awt.Color;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import java.io.IOException;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class FDFAnnotationPolyline extends FDFAnnotation
{
    private static final Log LOG;
    public static final String SUBTYPE = "Polyline";
    
    public FDFAnnotationPolyline() {
        this.annot.setName(COSName.SUBTYPE, "Polyline");
    }
    
    public FDFAnnotationPolyline(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationPolyline(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "Polyline");
        this.initVertices(element);
        this.initStyles(element);
    }
    
    private void initVertices(final Element element) throws IOException {
        final XPath xpath = XPathFactory.newInstance().newXPath();
        try {
            final String vertices = xpath.evaluate("vertices[1]", element);
            if (vertices == null || vertices.isEmpty()) {
                throw new IOException("Error: missing element 'vertices'");
            }
            final String[] verticesValues = vertices.split(",|;");
            final float[] values = new float[verticesValues.length];
            for (int i = 0; i < verticesValues.length; ++i) {
                values[i] = Float.parseFloat(verticesValues[i]);
            }
            this.setVertices(values);
        }
        catch (final XPathExpressionException e) {
            FDFAnnotationPolyline.LOG.debug("Error while evaluating XPath expression for polyline vertices");
        }
    }
    
    private void initStyles(final Element element) {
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
    }
    
    public void setVertices(final float[] vertices) {
        final COSArray newVertices = new COSArray();
        newVertices.setFloatArray(vertices);
        this.annot.setItem(COSName.VERTICES, newVertices);
    }
    
    public float[] getVertices() {
        final COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.VERTICES);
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
    
    static {
        LOG = LogFactory.getLog(FDFAnnotationPolyline.class);
    }
}
