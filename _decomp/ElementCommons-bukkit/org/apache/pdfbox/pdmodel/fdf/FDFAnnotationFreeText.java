// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.io.IOException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class FDFAnnotationFreeText extends FDFAnnotation
{
    private static final Log LOG;
    public static final String SUBTYPE = "FreeText";
    
    public FDFAnnotationFreeText() {
        this.annot.setName(COSName.SUBTYPE, "FreeText");
    }
    
    public FDFAnnotationFreeText(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationFreeText(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "FreeText");
        this.setJustification(element.getAttribute("justification"));
        final XPath xpath = XPathFactory.newInstance().newXPath();
        try {
            this.setDefaultAppearance(xpath.evaluate("defaultappearance", element));
            this.setDefaultStyle(xpath.evaluate("defaultstyle", element));
        }
        catch (final XPathExpressionException ex) {
            FDFAnnotationFreeText.LOG.debug("Error while evaluating XPath expression");
        }
        this.initCallout(element);
        final String rotation = element.getAttribute("rotation");
        if (rotation != null && !rotation.isEmpty()) {
            this.setRotation(Integer.parseInt(rotation));
        }
        this.initFringe(element);
        final String lineEndingStyle = element.getAttribute("head");
        if (lineEndingStyle != null && !lineEndingStyle.isEmpty()) {
            this.setLineEndingStyle(lineEndingStyle);
        }
    }
    
    private void initFringe(final Element element) throws IOException {
        final String fringe = element.getAttribute("fringe");
        if (fringe != null && !fringe.isEmpty()) {
            final String[] fringeValues = fringe.split(",");
            if (fringeValues.length != 4) {
                throw new IOException("Error: wrong amount of numbers in attribute 'fringe'");
            }
            final PDRectangle rect = new PDRectangle();
            rect.setLowerLeftX(Float.parseFloat(fringeValues[0]));
            rect.setLowerLeftY(Float.parseFloat(fringeValues[1]));
            rect.setUpperRightX(Float.parseFloat(fringeValues[2]));
            rect.setUpperRightY(Float.parseFloat(fringeValues[3]));
            this.setFringe(rect);
        }
    }
    
    private void initCallout(final Element element) {
        final String callout = element.getAttribute("callout");
        if (callout != null && !callout.isEmpty()) {
            final String[] calloutValues = callout.split(",");
            final float[] values = new float[calloutValues.length];
            for (int i = 0; i < calloutValues.length; ++i) {
                values[i] = Float.parseFloat(calloutValues[i]);
            }
            this.setCallout(values);
        }
    }
    
    public void setCallout(final float[] callout) {
        final COSArray newCallout = new COSArray();
        newCallout.setFloatArray(callout);
        this.annot.setItem(COSName.CL, newCallout);
    }
    
    public float[] getCallout() {
        final COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.CL);
        if (array != null) {
            return array.toFloatArray();
        }
        return null;
    }
    
    public final void setJustification(final String justification) {
        int quadding = 0;
        if ("centered".equals(justification)) {
            quadding = 1;
        }
        else if ("right".equals(justification)) {
            quadding = 2;
        }
        this.annot.setInt(COSName.Q, quadding);
    }
    
    public String getJustification() {
        return "" + this.annot.getInt(COSName.Q, 0);
    }
    
    public final void setRotation(final int rotation) {
        this.annot.setInt(COSName.ROTATE, rotation);
    }
    
    public String getRotation() {
        return this.annot.getString(COSName.ROTATE);
    }
    
    public final void setDefaultAppearance(final String appearance) {
        this.annot.setString(COSName.DA, appearance);
    }
    
    public String getDefaultAppearance() {
        return this.annot.getString(COSName.DA);
    }
    
    public final void setDefaultStyle(final String style) {
        this.annot.setString(COSName.DS, style);
    }
    
    public String getDefaultStyle() {
        return this.annot.getString(COSName.DS);
    }
    
    public final void setFringe(final PDRectangle fringe) {
        this.annot.setItem(COSName.RD, fringe);
    }
    
    public PDRectangle getFringe() {
        final COSArray rd = (COSArray)this.annot.getDictionaryObject(COSName.RD);
        if (rd != null) {
            return new PDRectangle(rd);
        }
        return null;
    }
    
    public final void setLineEndingStyle(final String style) {
        this.annot.setName(COSName.LE, style);
    }
    
    public String getLineEndingStyle() {
        return this.annot.getNameAsString(COSName.LE);
    }
    
    static {
        LOG = LogFactory.getLog(FDFAnnotationFreeText.class);
    }
}
