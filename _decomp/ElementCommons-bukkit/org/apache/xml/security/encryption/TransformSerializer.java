// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.encryption;

import org.w3c.dom.DocumentFragment;
import javax.xml.transform.Transformer;
import javax.xml.transform.Result;
import javax.xml.transform.dom.DOMResult;
import org.w3c.dom.Document;
import java.io.IOException;
import java.io.InputStream;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import java.io.ByteArrayInputStream;
import org.w3c.dom.Node;
import javax.xml.transform.TransformerConfigurationException;
import org.apache.xml.security.c14n.InvalidCanonicalizerException;
import javax.xml.transform.TransformerFactory;

public class TransformSerializer extends AbstractSerializer
{
    private final TransformerFactory transformerFactory;
    
    public TransformSerializer(final boolean secureValidation) throws InvalidCanonicalizerException, TransformerConfigurationException {
        this("http://santuario.apache.org/c14n/physical", secureValidation);
    }
    
    public TransformSerializer(final String canonAlg, final boolean secureValidation) throws TransformerConfigurationException, InvalidCanonicalizerException {
        super(canonAlg, secureValidation);
        (this.transformerFactory = TransformerFactory.newInstance()).setFeature("http://javax.xml.XMLConstants/feature/secure-processing", Boolean.TRUE);
        if (secureValidation) {
            try {
                this.transformerFactory.setAttribute("http://javax.xml.XMLConstants/property/accessExternalDTD", "");
                this.transformerFactory.setAttribute("http://javax.xml.XMLConstants/property/accessExternalStylesheet", "");
            }
            catch (final IllegalArgumentException ex) {}
        }
    }
    
    @Override
    public Node deserialize(final byte[] source, final Node ctx) throws XMLEncryptionException, IOException {
        final byte[] fragment = AbstractSerializer.createContext(source, ctx);
        final InputStream is = new ByteArrayInputStream(fragment);
        Throwable t = null;
        try {
            return this.deserialize(ctx, new StreamSource(is));
        }
        catch (final Throwable t2) {
            t = t2;
            throw t2;
        }
        finally {
            if (t != null) {
                try {
                    is.close();
                }
                catch (final Throwable exception) {
                    t.addSuppressed(exception);
                }
            }
            else {
                is.close();
            }
        }
    }
    
    private Node deserialize(final Node ctx, final Source source) throws XMLEncryptionException {
        try {
            Document contextDocument = null;
            if (9 == ctx.getNodeType()) {
                contextDocument = (Document)ctx;
            }
            else {
                contextDocument = ctx.getOwnerDocument();
            }
            final Transformer transformer = this.transformerFactory.newTransformer();
            final DOMResult res = new DOMResult();
            final Node placeholder = contextDocument.createDocumentFragment();
            res.setNode(placeholder);
            transformer.transform(source, res);
            final Node dummyChild = placeholder.getFirstChild();
            Node child = dummyChild.getFirstChild();
            if (child != null && child.getNextSibling() == null) {
                return child;
            }
            final DocumentFragment docfrag = contextDocument.createDocumentFragment();
            while (child != null) {
                dummyChild.removeChild(child);
                docfrag.appendChild(child);
                child = dummyChild.getFirstChild();
            }
            return docfrag;
        }
        catch (final Exception e) {
            throw new XMLEncryptionException(e);
        }
    }
}
