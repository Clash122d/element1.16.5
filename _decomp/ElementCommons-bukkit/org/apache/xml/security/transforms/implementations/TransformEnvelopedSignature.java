// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms.implementations;

import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.transforms.TransformationException;
import org.apache.xml.security.signature.NodeFilter;
import org.w3c.dom.Node;
import org.w3c.dom.Element;
import java.io.OutputStream;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.transforms.TransformSpi;

public class TransformEnvelopedSignature extends TransformSpi
{
    @Override
    protected String engineGetURI() {
        return "http://www.w3.org/2000/09/xmldsig#enveloped-signature";
    }
    
    @Override
    protected XMLSignatureInput enginePerformTransform(final XMLSignatureInput input, final OutputStream os, final Element transformElement, final String baseURI, final boolean secureValidation) throws TransformationException {
        final Node signatureElement = searchSignatureElement(transformElement);
        input.setExcludeNode(signatureElement);
        input.addNodeFilter(new EnvelopedNodeFilter(signatureElement));
        return input;
    }
    
    private static Node searchSignatureElement(Node signatureElement) throws TransformationException {
        boolean found = false;
        while (signatureElement != null) {
            if (signatureElement.getNodeType() == 9) {
                break;
            }
            final Element el = (Element)signatureElement;
            if (el.getNamespaceURI().equals("http://www.w3.org/2000/09/xmldsig#") && el.getLocalName().equals("Signature")) {
                found = true;
                break;
            }
            signatureElement = signatureElement.getParentNode();
        }
        if (!found) {
            throw new TransformationException("transform.envelopedSignatureTransformNotInSignatureElement");
        }
        return signatureElement;
    }
    
    static class EnvelopedNodeFilter implements NodeFilter
    {
        private final Node exclude;
        
        EnvelopedNodeFilter(final Node n) {
            this.exclude = n;
        }
        
        @Override
        public int isNodeIncludeDO(final Node n, final int level) {
            if (n == this.exclude) {
                return -1;
            }
            return 1;
        }
        
        @Override
        public int isNodeInclude(final Node n) {
            if (n == this.exclude || XMLUtils.isDescendantOrSelf(this.exclude, n)) {
                return -1;
            }
            return 1;
        }
    }
}
