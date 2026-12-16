// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms.implementations;

import org.apache.xml.security.c14n.implementations.Canonicalizer20010315OmitComments;
import org.apache.xml.security.c14n.implementations.Canonicalizer20010315;
import java.io.IOException;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.io.ByteArrayOutputStream;
import org.w3c.dom.Element;
import java.io.OutputStream;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.transforms.TransformSpi;

public class TransformC14N extends TransformSpi
{
    @Override
    protected String engineGetURI() {
        return "http://www.w3.org/TR/2001/REC-xml-c14n-20010315";
    }
    
    @Override
    protected XMLSignatureInput enginePerformTransform(final XMLSignatureInput input, final OutputStream os, final Element transformElement, final String baseURI, final boolean secureValidation) throws CanonicalizationException {
        final Canonicalizer20010315 c14n = this.getCanonicalizer();
        if (os == null) {
            try {
                final ByteArrayOutputStream writer = new ByteArrayOutputStream();
                Throwable t = null;
                try {
                    c14n.engineCanonicalize(input, writer, secureValidation);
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
        c14n.engineCanonicalize(input, os, secureValidation);
        final XMLSignatureInput output2 = new XMLSignatureInput((byte[])null);
        output2.setSecureValidation(secureValidation);
        output2.setOutputStream(os);
        return output2;
    }
    
    protected Canonicalizer20010315 getCanonicalizer() {
        return new Canonicalizer20010315OmitComments();
    }
}
