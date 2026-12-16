// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms.implementations;

import org.apache.xml.security.utils.XPathAPI;
import org.w3c.dom.Document;
import java.util.List;
import java.io.IOException;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.DOMException;
import javax.xml.transform.TransformerException;
import org.apache.xml.security.signature.NodeFilter;
import org.w3c.dom.Node;
import org.apache.xml.security.transforms.params.XPath2FilterContainer;
import org.apache.xml.security.utils.XPathFactory;
import org.apache.xml.security.transforms.TransformationException;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.NodeList;
import java.util.ArrayList;
import org.w3c.dom.Element;
import java.io.OutputStream;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.transforms.TransformSpi;

public class TransformXPath2Filter extends TransformSpi
{
    @Override
    protected String engineGetURI() {
        return "http://www.w3.org/2002/06/xmldsig-filter2";
    }
    
    @Override
    protected XMLSignatureInput enginePerformTransform(final XMLSignatureInput input, final OutputStream os, final Element transformElement, final String baseURI, final boolean secureValidation) throws TransformationException {
        try {
            final List<NodeList> unionNodes = new ArrayList<NodeList>();
            final List<NodeList> subtractNodes = new ArrayList<NodeList>();
            final List<NodeList> intersectNodes = new ArrayList<NodeList>();
            final Element[] xpathElements = XMLUtils.selectNodes(transformElement.getFirstChild(), "http://www.w3.org/2002/06/xmldsig-filter2", "XPath");
            if (xpathElements.length == 0) {
                final Object[] exArgs = { "http://www.w3.org/2002/06/xmldsig-filter2", "XPath" };
                throw new TransformationException("xml.WrongContent", exArgs);
            }
            Document inputDoc = null;
            if (input.getSubNode() != null) {
                inputDoc = XMLUtils.getOwnerDocument(input.getSubNode());
            }
            else {
                inputDoc = XMLUtils.getOwnerDocument(input.getNodeSet());
            }
            final XPathFactory xpathFactory = XPathFactory.newInstance();
            for (int i = 0; i < xpathElements.length; ++i) {
                final Element xpathElement = xpathElements[i];
                final XPath2FilterContainer xpathContainer = XPath2FilterContainer.newInstance(xpathElement, input.getSourceURI());
                final String str = XMLUtils.getStrFromNode(xpathContainer.getXPathFilterTextNode());
                final XPathAPI xpathAPIInstance = xpathFactory.newXPathAPI();
                final NodeList subtreeRoots = xpathAPIInstance.selectNodeList(inputDoc, xpathContainer.getXPathFilterTextNode(), str, xpathContainer.getElement());
                if (xpathContainer.isIntersect()) {
                    intersectNodes.add(subtreeRoots);
                }
                else if (xpathContainer.isSubtract()) {
                    subtractNodes.add(subtreeRoots);
                }
                else if (xpathContainer.isUnion()) {
                    unionNodes.add(subtreeRoots);
                }
            }
            input.addNodeFilter(new XPath2NodeFilter(unionNodes, subtractNodes, intersectNodes));
            input.setNodeSet(true);
            return input;
        }
        catch (final TransformerException | DOMException | XMLSecurityException | IOException ex) {
            throw new TransformationException(ex);
        }
    }
}
