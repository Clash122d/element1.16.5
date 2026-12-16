// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.encryption;

import org.w3c.dom.DocumentFragment;
import org.apache.xml.security.parser.XMLParserException;
import org.w3c.dom.Element;
import org.w3c.dom.Document;
import org.apache.xml.security.utils.XMLUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import org.w3c.dom.Node;
import org.apache.xml.security.c14n.InvalidCanonicalizerException;

public class DocumentSerializer extends AbstractSerializer
{
    public DocumentSerializer(final boolean secureValidation) throws InvalidCanonicalizerException {
        this("http://santuario.apache.org/c14n/physical", secureValidation);
    }
    
    public DocumentSerializer(final String canonAlg, final boolean secureValidation) throws InvalidCanonicalizerException {
        super(canonAlg, secureValidation);
    }
    
    @Override
    public Node deserialize(final byte[] source, final Node ctx) throws XMLEncryptionException, IOException {
        final byte[] fragment = AbstractSerializer.createContext(source, ctx);
        final InputStream is = new ByteArrayInputStream(fragment);
        Throwable t = null;
        try {
            return this.deserialize(ctx, is);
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
    
    private Node deserialize(final Node ctx, final InputStream inputStream) throws XMLEncryptionException {
        try {
            final Document d = XMLUtils.read(inputStream, this.secureValidation);
            Document contextDocument = null;
            if (9 == ctx.getNodeType()) {
                contextDocument = (Document)ctx;
            }
            else {
                contextDocument = ctx.getOwnerDocument();
            }
            final Element fragElt = (Element)contextDocument.importNode(d.getDocumentElement(), true);
            final DocumentFragment result = contextDocument.createDocumentFragment();
            for (Node child = fragElt.getFirstChild(); child != null; child = fragElt.getFirstChild()) {
                fragElt.removeChild(child);
                result.appendChild(child);
            }
            return result;
        }
        catch (final XMLParserException pce) {
            throw new XMLEncryptionException(pce);
        }
    }
}
