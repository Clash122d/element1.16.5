// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.w3c.dom.Node;
import java.util.List;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathExpressionException;
import java.util.ArrayList;
import java.io.IOException;
import javax.xml.xpath.XPathConstants;
import org.w3c.dom.NodeList;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class FDFAnnotationInk extends FDFAnnotation
{
    private static final Log LOG;
    public static final String SUBTYPE = "Ink";
    
    public FDFAnnotationInk() {
        this.annot.setName(COSName.SUBTYPE, "Ink");
    }
    
    public FDFAnnotationInk(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationInk(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "Ink");
        final XPath xpath = XPathFactory.newInstance().newXPath();
        try {
            final NodeList gestures = (NodeList)xpath.evaluate("inklist/gesture", element, XPathConstants.NODESET);
            if (gestures.getLength() == 0) {
                throw new IOException("Error: missing element 'gesture'");
            }
            final List<float[]> inklist = new ArrayList<float[]>();
            for (int i = 0; i < gestures.getLength(); ++i) {
                final Node node = gestures.item(i);
                if (node instanceof Element) {
                    final String gesture = node.getFirstChild().getNodeValue();
                    final String[] gestureValues = gesture.split(",|;");
                    final float[] values = new float[gestureValues.length];
                    for (int j = 0; j < gestureValues.length; ++j) {
                        values[j] = Float.parseFloat(gestureValues[j]);
                    }
                    inklist.add(values);
                }
            }
            this.setInkList(inklist);
        }
        catch (final XPathExpressionException e) {
            FDFAnnotationInk.LOG.debug("Error while evaluating XPath expression for inklist gestures");
        }
    }
    
    public final void setInkList(final List<float[]> inklist) {
        final COSArray newInklist = new COSArray();
        for (final float[] array : inklist) {
            final COSArray newArray = new COSArray();
            newArray.setFloatArray(array);
            newInklist.add(newArray);
        }
        this.annot.setItem(COSName.INKLIST, newInklist);
    }
    
    public List<float[]> getInkList() {
        final COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.INKLIST);
        if (array != null) {
            final List<float[]> retval = new ArrayList<float[]>();
            for (final COSBase entry : array) {
                retval.add(((COSArray)entry).toFloatArray());
            }
            return retval;
        }
        return null;
    }
    
    static {
        LOG = LogFactory.getLog(FDFAnnotationInk.class);
    }
}
