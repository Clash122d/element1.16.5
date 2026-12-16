// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms.implementations;

import org.w3c.dom.Node;
import org.apache.xml.security.c14n.implementations.Canonicalizer20010315ExclOmitComments;
import org.apache.xml.security.c14n.implementations.Canonicalizer20010315Excl;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.io.IOException;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.io.ByteArrayOutputStream;
import org.apache.xml.security.transforms.params.InclusiveNamespaces;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Element;
import java.io.OutputStream;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.transforms.TransformSpi;

public class TransformC14NExclusive extends TransformSpi
{
    @Override
    protected String engineGetURI() {
        return "http://www.w3.org/2001/10/xml-exc-c14n#";
    }
    
    @Override
    protected XMLSignatureInput enginePerformTransform(final XMLSignatureInput input, final OutputStream os, final Element transformElement, final String baseURI, final boolean secureValidation) throws CanonicalizationException {
        try {
            String inclusiveNamespaces = null;
            if (this.length(transformElement, "http://www.w3.org/2001/10/xml-exc-c14n#", "InclusiveNamespaces") == 1) {
                final Element inclusiveElement = XMLUtils.selectNode(transformElement.getFirstChild(), "http://www.w3.org/2001/10/xml-exc-c14n#", "InclusiveNamespaces", 0);
                inclusiveNamespaces = new InclusiveNamespaces(inclusiveElement, baseURI).getInclusiveNamespaces();
            }
            final Canonicalizer20010315Excl c14n = this.getCanonicalizer();
            if (os == null) {
                try {
                    final ByteArrayOutputStream writer = new ByteArrayOutputStream();
                    Throwable t = null;
                    try {
                        c14n.engineCanonicalize(input, inclusiveNamespaces, writer, secureValidation);
                        writer.flush();
                        final XMLSignatureInput output = new XMLSignatureInput(writer.toByteArray());
                        output.setSecureValidation(secureValidation);
                        return output;
                    }
                    catch (final Throwable t2) {
                        t = t2;
                        throw t2;
                    }
                    finally {
                        if (t != null) {
                            try {
                                writer.close();
                            }
                            catch (final Throwable exception) {
                                t.addSuppressed(exception);
                            }
                        }
                        else {
                            writer.close();
                        }
                    }
                }
                catch (final IOException ex) {
                    throw new CanonicalizationException("empty", new Object[] { ex.getMessage() });
                }
            }
            c14n.engineCanonicalize(input, inclusiveNamespaces, os, secureValidation);
            final XMLSignatureInput output2 = new XMLSignatureInput((byte[])null);
            output2.setSecureValidation(secureValidation);
            output2.setOutputStream(os);
            return output2;
        }
        catch (final XMLSecurityException ex2) {
            throw new CanonicalizationException(ex2);
        }
    }
    
    protected Canonicalizer20010315Excl getCanonicalizer() {
        return new Canonicalizer20010315ExclOmitComments();
    }
    
    private int length(final Element element, final String namespace, final String localname) {
        int number = 0;
        for (Node sibling = element.getFirstChild(); sibling != null; sibling = sibling.getNextSibling()) {
            if (localname.equals(sibling.getLocalName()) && namespace.equals(sibling.getNamespaceURI())) {
                ++number;
            }
        }
        return number;
    }
}
