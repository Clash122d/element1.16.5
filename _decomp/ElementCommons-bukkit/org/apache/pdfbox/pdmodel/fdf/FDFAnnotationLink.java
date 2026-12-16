// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import org.w3c.dom.Node;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathExpressionException;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionURI;
import javax.xml.xpath.XPathConstants;
import org.w3c.dom.NodeList;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class FDFAnnotationLink extends FDFAnnotation
{
    private static final Log LOG;
    public static final String SUBTYPE = "Link";
    
    public FDFAnnotationLink() {
        this.annot.setName(COSName.SUBTYPE, "Link");
    }
    
    public FDFAnnotationLink(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationLink(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "Link");
        final XPath xpath = XPathFactory.newInstance().newXPath();
        try {
            final NodeList uri = (NodeList)xpath.evaluate("OnActivation/Action/URI", element, XPathConstants.NODESET);
            if (uri.getLength() > 0) {
                final Node namedItem = uri.item(0).getAttributes().getNamedItem("Name");
                if (namedItem != null && namedItem.getNodeValue() != null) {
                    final PDActionURI actionURI = new PDActionURI();
                    actionURI.setURI(namedItem.getNodeValue());
                    this.annot.setItem(COSName.A, actionURI);
                }
            }
        }
        catch (final XPathExpressionException e) {
            FDFAnnotationLink.LOG.debug("Error while evaluating XPath expression", e);
        }
    }
    
    static {
        LOG = LogFactory.getLog(FDFAnnotationLink.class);
    }
}
