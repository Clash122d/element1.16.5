// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms.implementations;

import org.w3c.dom.Text;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.io.IOException;
import org.w3c.dom.Node;
import org.apache.xml.security.utils.JavaUtils;
import org.apache.xml.security.transforms.TransformationException;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Element;
import java.io.OutputStream;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.transforms.TransformSpi;

public class TransformBase64Decode extends TransformSpi
{
    @Override
    protected String engineGetURI() {
        return "http://www.w3.org/2000/09/xmldsig#base64";
    }
    
    @Override
    protected XMLSignatureInput enginePerformTransform(final XMLSignatureInput input, final OutputStream os, final Element transformElement, final String baseURI, final boolean secureValidation) throws IOException, CanonicalizationException, TransformationException {
        if (input.isElement()) {
            Node el = input.getSubNode();
            if (input.getSubNode().getNodeType() == 3) {
                el = el.getParentNode();
            }
            final StringBuilder sb = new StringBuilder();
            this.traverseElement((Element)el, sb);
            if (os == null) {
                final byte[] decodedBytes = XMLUtils.decode(sb.toString());
                final XMLSignatureInput output = new XMLSignatureInput(decodedBytes);
                output.setSecureValidation(secureValidation);
                return output;
            }
            final byte[] bytes = XMLUtils.decode(sb.toString());
            os.write(bytes);
            final XMLSignatureInput output = new XMLSignatureInput((byte[])null);
            output.setSecureValidation(secureValidation);
            output.setOutputStream(os);
            return output;
        }
        else {
            if (!input.isOctetStream() && !input.isNodeSet()) {
                throw new TransformationException("empty", new Object[] { "Unrecognized XMLSignatureInput state" });
            }
            if (os == null) {
                final byte[] base64Bytes = input.getBytes();
                final byte[] decodedBytes2 = XMLUtils.decode(base64Bytes);
                final XMLSignatureInput output2 = new XMLSignatureInput(decodedBytes2);
                output2.setSecureValidation(secureValidation);
                return output2;
            }
            if (input.isByteArray() || input.isNodeSet()) {
                final byte[] bytes2 = XMLUtils.decode(input.getBytes());
                os.write(bytes2);
            }
            else {
                final byte[] inputBytes = JavaUtils.getBytesFromStream(input.getOctetStreamReal());
                final byte[] bytes3 = XMLUtils.decode(inputBytes);
                os.write(bytes3);
            }
            final XMLSignatureInput output3 = new XMLSignatureInput((byte[])null);
            output3.setSecureValidation(secureValidation);
            output3.setOutputStream(os);
            return output3;
        }
    }
    
    private void traverseElement(final Element node, final StringBuilder sb) {
        for (Node sibling = node.getFirstChild(); sibling != null; sibling = sibling.getNextSibling()) {
            if (1 == sibling.getNodeType()) {
                this.traverseElement((Element)sibling, sb);
            }
            else if (3 == sibling.getNodeType()) {
                sb.append(((Text)sibling).getData());
            }
        }
    }
}
