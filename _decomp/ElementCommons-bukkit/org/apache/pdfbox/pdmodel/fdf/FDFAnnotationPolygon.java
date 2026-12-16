// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import java.io.IOException;
import java.awt.Color;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class FDFAnnotationPolygon extends FDFAnnotation
{
    private static final Log LOG;
    public static final String SUBTYPE = "Polygon";
    
    public FDFAnnotationPolygon() {
        this.annot.setName(COSName.SUBTYPE, "Polygon");
    }
    
    public FDFAnnotationPolygon(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationPolygon(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "Polygon");
        this.initVertices(element);
        final String color = element.getAttribute("interior-color");
        if (color != null && color.length() == 7 && color.charAt(0) == '#') {
            final int colorValue = Integer.parseInt(color.substring(1, 7), 16);
            this.setInteriorColor(new Color(colorValue));
        }
    }
    
    private void initVertices(final Element element) throws IOException {
        final XPath xpath = XPathFactory.newInstance().newXPath();
        try {
            final String vertices = xpath.evaluate("vertices", element);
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
            FDFAnnotationPolygon.LOG.debug("Error while evaluating XPath expression for polygon vertices");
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
    
    public final void setInteriorColor(final Color color) {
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
        LOG = LogFactory.getLog(FDFAnnotationPolygon.class);
    }
}
