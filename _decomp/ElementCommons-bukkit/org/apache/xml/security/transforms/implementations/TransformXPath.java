// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms.implementations;

import javax.xml.transform.TransformerException;
import org.apache.xml.security.exceptions.XMLSecurityRuntimeException;
import org.apache.xml.security.utils.XPathAPI;
import org.apache.xml.security.utils.XPathFactory;
import org.w3c.dom.Node;
import org.apache.xml.security.signature.NodeFilter;
import org.w3c.dom.DOMException;
import org.apache.xml.security.transforms.TransformationException;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Element;
import java.io.OutputStream;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.transforms.TransformSpi;

public class TransformXPath extends TransformSpi
{
    @Override
    protected String engineGetURI() {
        return "http://www.w3.org/TR/1999/REC-xpath-19991116";
    }
    
    @Override
    protected XMLSignatureInput enginePerformTransform(final XMLSignatureInput input, final OutputStream os, final Element transformElement, final String baseURI, final boolean secureValidation) throws TransformationException {
        try {
            final Element xpathElement = XMLUtils.selectDsNode(transformElement.getFirstChild(), "XPath", 0);
            if (xpathElement == null) {
                final Object[] exArgs = { "ds:XPath", "Transform" };
                throw new TransformationException("xml.WrongContent", exArgs);
            }
            final Node xpathnode = xpathElement.getFirstChild();
            if (xpathnode == null) {
                throw new DOMException((short)3, "Text must be in ds:Xpath");
            }
            final String str = XMLUtils.getStrFromNode(xpathnode);
            input.setNeedsToBeExpanded(this.needsCircumvent(str));
            final XPathFactory xpathFactory = this.getXPathFactory();
            final XPathAPI xpathAPIInstance = xpathFactory.newXPathAPI();
            input.addNodeFilter(new XPathNodeFilter(xpathElement, xpathnode, str, xpathAPIInstance));
            input.setNodeSet(true);
            return input;
        }
        catch (final DOMException ex) {
            throw new TransformationException(ex);
        }
    }
    
    protected XPathFactory getXPathFactory() {
        return XPathFactory.newInstance();
    }
    
    private boolean needsCircumvent(final String str) {
        return str.indexOf("namespace") != -1 || str.indexOf("name()") != -1;
    }
    
    private static class XPathNodeFilter implements NodeFilter
    {
        private final XPathAPI xPathAPI;
        private final Node xpathnode;
        private final Element xpathElement;
        private final String str;
        
        XPathNodeFilter(final Element xpathElement, final Node xpathnode, final String str, final XPathAPI xPathAPI) {
            this.xpathnode = xpathnode;
            this.str = str;
            this.xpathElement = xpathElement;
            this.xPathAPI = xPathAPI;
        }
        
        @Override
        public int isNodeInclude(final Node currentNode) {
            try {
                final boolean include = this.xPathAPI.evaluate(currentNode, this.xpathnode, this.str, this.xpathElement);
                if (include) {
                    return 1;
                }
                return 0;
            }
            catch (final TransformerException e) {
                final Object[] eArgs = { currentNode };
                throw new XMLSecurityRuntimeException("signature.Transform.node", eArgs, e);
            }
            catch (final Exception e2) {
                final Object[] eArgs = { currentNode, currentNode.getNodeType() };
                throw new XMLSecurityRuntimeException("signature.Transform.nodeAndType", eArgs, e2);
            }
        }
        
        @Override
        public int isNodeIncludeDO(final Node n, final int level) {
            return this.isNodeInclude(n);
        }
    }
}
